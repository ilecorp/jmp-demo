package ru.ilecorp.jmp.handle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import ru.demo.jmp.JMatrixExamplesApp;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JMigrationContextService;
import ru.ilecorp.jmp.schema.domain.DomainPerson;
import ru.ilecorp.jmp.schema.notification.MailTest;

@SpringBootTest
@ContextConfiguration(classes = { JMatrixExamplesApp.class })
class TstNotification {
  @Autowired
  private JMigrationContextService testContextService;

  static final GenericContainer<?> mailpit = new GenericContainer<>("axllent/mailpit:latest")
      .withExposedPorts(1025, 8025);

  static {
    mailpit.start();
  }

  @DynamicPropertySource
  static void configureProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.mail.host", mailpit::getHost);
    registry.add("spring.mail.port", () -> String.valueOf(mailpit.getMappedPort(1025)));
    registry.add("spring.mail.username", () -> "test");
    registry.add("spring.mail.password", () -> "test");
    registry.add("spring.mail.properties.mail.smtp.auth", () -> "true");
    registry.add("spring.mail.properties.mail.smtp.starttls.enable", () -> "true");
  }

  @Test
  void test() throws Exception {
    JContext ctx = testContextService.createMigrationContext();
    DomainPerson person = new DomainPerson();
    person.create(ctx, UUID.randomUUID().toString(), "www", "eee", "rrr");

    MailTest.INSTANCE.sendAsyncNotification(ctx, person);

    Thread.sleep(1000);

    String mailpitApiUrl = "http://" + mailpit.getHost() + ":" + mailpit.getMappedPort(8025) + "/api/v1/messages";

    HttpClient client = HttpClient.newHttpClient();
    HttpRequest request = HttpRequest.newBuilder().uri(URI.create(mailpitApiUrl)).GET().build();
    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    ObjectMapper mapper = new ObjectMapper();
    JsonNode root = mapper.readTree(response.body());
    JsonNode messages = root.get("messages");

    assertEquals(1, messages.size());

    JsonNode firstMessage = messages.get(0);
    assertEquals("demo@jmatrixplatrform.ru", firstMessage.get("To").get(0).get("Address").asText());
    assertTrue(firstMessage.get("Subject").asText().contains("Тестовое уведомление для "));

    String detailApiUrl = "http://" + mailpit.getHost() + ":" + mailpit.getMappedPort(8025) + "/api/v1/message/"
        + firstMessage.get("ID").asText();

    HttpRequest detailRequest = HttpRequest.newBuilder().uri(URI.create(detailApiUrl)).GET().build();
    HttpResponse<String> detailResponse = client.send(detailRequest, HttpResponse.BodyHandlers.ofString());

    JsonNode messageDetail = mapper.readTree(detailResponse.body());

    String htmlContent = messageDetail.get("HTML").asText();

    assertTrue(htmlContent.contains("<p>Это тестовое письмо, отправленное через <strong>JavaMailSender</strong>.</p>"));
  }
}