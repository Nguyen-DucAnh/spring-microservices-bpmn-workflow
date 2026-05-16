package org.springframework.samples.petclinic.workflow.delegate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component("callVetsServiceDelegate")
public class CallVetsServiceDelegate implements JavaDelegate {

    private static final Logger log = LoggerFactory.getLogger(CallVetsServiceDelegate.class);

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final String vetsServiceUrl;

    public CallVetsServiceDelegate(RestClient.Builder restClientBuilder,
                                   ObjectMapper objectMapper,
                                   @Value("${petclinic.services.vets-url:http://vets-service:8083/vets}") String vetsServiceUrl) {
        this.restClient = restClientBuilder.build();
        this.objectMapper = objectMapper;
        this.vetsServiceUrl = vetsServiceUrl;
    }

    @Override
    public void execute(DelegateExecution execution) {
        try {
            String responseBody = restClient.get()
                    .uri(vetsServiceUrl)
                    .retrieve()
                    .body(String.class);

            JsonNode vets = objectMapper.readTree(responseBody);
            int vetCount = vets.isArray() ? vets.size() : 0;
            String firstVetName = vetCount > 0
                    ? vets.get(0).path("firstName").asText("") + " " + vets.get(0).path("lastName").asText("")
                    : "";

            execution.setVariable("vetsServiceStatus", "OK");
            execution.setVariable("vetCount", vetCount);
            execution.setVariable("firstVetName", firstVetName.trim());

            log.info("Called vets-service successfully for processInstanceId={}, vetCount={}, firstVetName='{}'",
                    execution.getProcessInstanceId(), vetCount, firstVetName.trim());
        } catch (RestClientException | JsonProcessingException e) {
            execution.setVariable("vetsServiceStatus", "FAILED");
            log.error("Failed to call vets-service at {}", vetsServiceUrl, e);
            throw new IllegalStateException("Failed to call vets-service at " + vetsServiceUrl, e);
        }
    }
}
