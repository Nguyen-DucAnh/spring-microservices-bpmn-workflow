package org.springframework.samples.petclinic.workflow.delegate;

import org.apache.camel.CamelExecutionException;
import org.apache.camel.Exchange;
import org.apache.camel.ProducerTemplate;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.Expression;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import static org.springframework.samples.petclinic.workflow.camel.FlowsetHttpCallRoute.ROUTE_URI;

@Component("camelHttpCallDelegate")
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class CamelHttpCallDelegate implements JavaDelegate {

    private static final Logger log = LoggerFactory.getLogger(CamelHttpCallDelegate.class);

    private final ProducerTemplate producerTemplate;

    private Expression method;
    private Expression url;
    private Expression body;
    private Expression contentType;
    private Expression resultVariable;

    public CamelHttpCallDelegate(ProducerTemplate producerTemplate) {
        this.producerTemplate = producerTemplate;
    }

    @Override
    public void execute(DelegateExecution execution) {
        String resolvedMethod = readExpression(execution, method, "GET").toUpperCase();
        String resolvedUrl = readExpression(execution, url, null);
        String resolvedBody = readExpression(execution, body, null);
        String resolvedContentType = readExpression(execution, contentType, "application/json");
        String resolvedResultVariable = readExpression(execution, resultVariable, "camelHttpResponse");

        if (resolvedUrl == null || resolvedUrl.isBlank()) {
            throw new IllegalArgumentException("Field 'url' is required for camelHttpCallDelegate");
        }

        try {
            Exchange result = producerTemplate.request(ROUTE_URI, exchange -> {
                exchange.setProperty("targetUrl", resolvedUrl);
                exchange.setProperty("httpMethod", resolvedMethod);
                exchange.setProperty("contentType", resolvedContentType);
                exchange.getMessage().setBody(resolvedBody);
            });

            Integer statusCode = result.getMessage().getHeader(Exchange.HTTP_RESPONSE_CODE, Integer.class);
            String responseBody = result.getMessage().getBody(String.class);

            execution.setVariable(resolvedResultVariable, responseBody);
            execution.setVariable(resolvedResultVariable + "StatusCode", statusCode);

            log.info("Camel HTTP call completed for processInstanceId={}, method={}, url={}, statusCode={}, resultVariable={}",
                    execution.getProcessInstanceId(), resolvedMethod, resolvedUrl, statusCode, resolvedResultVariable);
        } catch (CamelExecutionException e) {
            log.error("Camel HTTP call failed for method={}, url={}", resolvedMethod, resolvedUrl, e);
            throw e;
        }
    }

    private String readExpression(DelegateExecution execution, Expression expression, String defaultValue) {
        if (expression == null) {
            return defaultValue;
        }

        Object value = expression.getValue(execution);
        if (value == null) {
            return defaultValue;
        }

        String stringValue = value.toString();
        return stringValue.isBlank() ? defaultValue : stringValue;
    }

    public void setMethod(Expression method) {
        this.method = method;
    }

    public void setUrl(Expression url) {
        this.url = url;
    }

    public void setBody(Expression body) {
        this.body = body;
    }

    public void setContentType(Expression contentType) {
        this.contentType = contentType;
    }

    public void setResultVariable(Expression resultVariable) {
        this.resultVariable = resultVariable;
    }
}
