package com.spring.accounts.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.net.URI;


@Service
@RequiredArgsConstructor
public class RestClientService {
    private final RestClient restClient;

    private static final Logger log = LoggerFactory.getLogger(RestClientService.class);

    public <T> T invockeGet(String url, Class<T> responseType, T defaultObject) {

        try {
            return restClient
                    .get()
                    .uri(URI.create(url))
                    .retrieve()
                    .body(responseType);
        } catch (Exception ex) {
            log.error("Exception: ", ex);
        }
        return defaultObject;

    }

    public <T> T invokeGetParameterize(String url,
                                       ParameterizedTypeReference<T> type, T defaultObject) {
        try {
            return restClient
                    .get()
                    .uri(URI.create(url))
                    .retrieve()
                    .body(type);
        } catch (Exception ex) {
            log.error("Exception: ", ex);
        }
        return defaultObject;


    }

}
