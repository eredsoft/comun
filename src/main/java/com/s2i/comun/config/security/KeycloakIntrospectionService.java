package com.s2i.comun.config.security;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
public class KeycloakIntrospectionService {

    @Value("${keycloak.client-id}")
    private String keycloakClientId;

    @Value("${keycloak.client-secret}")
    private String keycloakClientSecret;

    @Value("${keycloak.introspection-uri}")
    private String introspectionUri;

    public boolean introspectToken(String token) {

        RestTemplate restTemplate = new RestTemplate();
        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("client_id", keycloakClientId);
        form.add("client_secret", keycloakClientSecret);
        form.add("token", token);

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(form, httpHeaders);

        try {

            ResponseEntity<String> response = restTemplate.postForEntity(introspectionUri, entity, String.class);
            if (response.getStatusCode() == HttpStatus.OK) {
                log.info("Response: {}", response.getBody());
                return getActiveFromResponse(response);
            } else {
                log.error("Error: {}", response.getStatusCode());
            }

        } catch (Exception e) {
            log.error("Error: {}", e.getMessage());
        }
        return false;
    }

    private boolean getActiveFromResponse(ResponseEntity<String> response) throws JsonProcessingException {
        if (response.getBody() == null) return false;
        ObjectMapper mapper = new ObjectMapper();
        JsonNode jsonNode = mapper.readTree(response.getBody());
        return jsonNode.get("active").asBoolean();
    }

}
