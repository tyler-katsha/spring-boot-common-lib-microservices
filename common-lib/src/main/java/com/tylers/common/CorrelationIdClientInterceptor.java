package com.tylers.common;

import org.slf4j.MDC;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import java.io.IOException;

public class CorrelationIdClientInterceptor implements ClientHttpRequestInterceptor {

    @Override
    public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {

        String correlationId = MDC.get(CorrelationIdInterceptor.CORRELATION_ID_MDC_KEY);
        if(correlationId != null && !correlationId.isBlank()) {
            request.getHeaders().set(CorrelationIdInterceptor.CORRELATION_ID_HEADER,correlationId);
        }
        return execution.execute(request,body);
    }
}
