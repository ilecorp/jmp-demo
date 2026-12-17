package ru.demo.jmp.zif.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class ZifRestTemplateConfig {

  @Bean
  public RestTemplate keycloakRestTemplate() {
    return new RestTemplateBuilder()
        .setConnectTimeout(Duration.ofSeconds(10))
        .setReadTimeout(Duration.ofSeconds(30))
        .build();
  }

  @Bean
  public RestTemplate externalServiceRestTemplate(ZifKeycloakTokenService tokenService,
      ZifServiceProperties properties) {
    return new RestTemplateBuilder()
        .rootUri(properties.getBaseUrl())
        .setConnectTimeout(Duration.ofMillis(properties.getTimeout()))
        .setReadTimeout(Duration.ofMillis(properties.getTimeout()))
        .additionalInterceptors(
            new AuthTokenInterceptor(tokenService))
        // .errorHandler(new ExternalServiceErrorHandler())
        .messageConverters(
            new MappingJackson2HttpMessageConverter(),
            new StringHttpMessageConverter(StandardCharsets.UTF_8))
        .build();
  }

  @RequiredArgsConstructor
  private static class AuthTokenInterceptor implements ClientHttpRequestInterceptor {
    private final ZifKeycloakTokenService tokenService;

    @Override
    public ClientHttpResponse intercept(HttpRequest request, byte[] body,
        ClientHttpRequestExecution execution) throws IOException {
      String token = tokenService.getAccessToken();
      request.getHeaders().setBearerAuth(token);
      return execution.execute(request, body);
    }
  }

  @Configuration
  @ConfigurationProperties(prefix = "zifservice")
  @Getter
  @Setter
  public static class ZifServiceProperties {
    private String baseUrl = "http://127.0.0.1:1";
    private int timeout = 1000;
  }

}