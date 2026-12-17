package ru.demo.jmp.zif.utils;

import java.time.Instant;
import java.util.Collections;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class ZifKeycloakTokenService {

  private final ZifKeycloakProperties properties;
  private final RestTemplate keycloakRestTemplate;

  private String cachedToken;
  private Instant tokenExpiry;
  private final Object lock = new Object();

  public String getAccessToken() {
    synchronized (lock) {
      if (isTokenValid()) {
        log.debug("Using cached token, expires at: {}", tokenExpiry);
        return cachedToken;
      }

      log.info("Requesting new access token from Keycloak");
      TokenResponse response = requestNewToken();

      cachedToken = response.getAccessToken();
      tokenExpiry = Instant.now().plusSeconds(response.getExpiresIn() - 30);

      log.info("Token received, type: {}, expires in: {} seconds",
          response.getTokenType(), response.getExpiresIn());

      return cachedToken;
    }
  }

  private TokenResponse requestNewToken() {
    String tokenUrl = String.format("%s/realms/%s/protocol/openid-connect/token",
        properties.getAuthServerUrl(), properties.getRealm());

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
    headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

    MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
    body.add("grant_type", properties.getGrantType());
    body.add("client_id", properties.getClientId());
    body.add("client_secret", properties.getClientSecret());

    if (StringUtils.hasText(properties.getScope())) {
      body.add("scope", properties.getScope());
    }

    HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(body, headers);

    try {
      ResponseEntity<TokenResponse> response = keycloakRestTemplate.exchange(
          tokenUrl,
          HttpMethod.POST,
          requestEntity,
          TokenResponse.class);

      if (response.getStatusCode() != HttpStatus.OK || response.getBody() == null) {
        throw new KeycloakAuthException("Failed to get token: " + response.getStatusCode());
      }

      return response.getBody();

    } catch (RestClientException e) {
      log.error("Keycloak authentication failed", e);
      throw new KeycloakAuthException("Keycloak authentication failed: " + e.getMessage(), e);
    }
  }

  private boolean isTokenValid() {
    return cachedToken != null
        && tokenExpiry != null
        && Instant.now().isBefore(tokenExpiry);
  }

  public void refreshToken() {
    synchronized (lock) {
      cachedToken = null;
      tokenExpiry = null;
      getAccessToken();
    }
  }

  @Configuration
  @ConfigurationProperties(prefix = "zifkeycloak")
  @Getter
  @Setter
  public static class ZifKeycloakProperties {
    private String authServerUrl;
    private String realm;
    private String clientId;
    private String clientSecret;
    private String grantType;
    private String scope;
  }

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class TokenResponse {
    @JsonProperty("access_token")
    private String accessToken;

    @JsonProperty("expires_in")
    private Integer expiresIn;

    @JsonProperty("refresh_expires_in")
    private Integer refreshExpiresIn;

    @JsonProperty("refresh_token")
    private String refreshToken;

    @JsonProperty("token_type")
    private String tokenType;

    @JsonProperty("scope")
    private String scope;

    @JsonProperty("id_token")
    private String idToken;

    @JsonProperty("not-before-policy")
    private Integer notBeforePolicy;

    @JsonProperty("session_state")
    private String sessionState;
  }

  @ResponseStatus(HttpStatus.UNAUTHORIZED)
  public static class KeycloakAuthException extends RuntimeException {
    public KeycloakAuthException(String message) {
      super(message);
    }

    public KeycloakAuthException(String message, Throwable cause) {
      super(message, cause);
    }
  }
}