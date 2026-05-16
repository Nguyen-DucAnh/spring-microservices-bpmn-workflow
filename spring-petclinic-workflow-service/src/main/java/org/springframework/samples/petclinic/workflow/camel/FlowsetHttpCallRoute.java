package org.springframework.samples.petclinic.workflow.camel;

import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class FlowsetHttpCallRoute extends RouteBuilder {

    public static final String ROUTE_URI = "direct:flowset-http-call";

    @Override
    public void configure() {
        from(ROUTE_URI)
                .routeId("flowset-http-call")
                .removeHeaders("*")
                .setHeader(Exchange.HTTP_METHOD, exchangeProperty("httpMethod"))
                .setHeader(Exchange.CONTENT_TYPE, exchangeProperty("contentType"))
                .toD("${exchangeProperty.targetUrl}");
    }
}
