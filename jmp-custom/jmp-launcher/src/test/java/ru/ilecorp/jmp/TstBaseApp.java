package ru.ilecorp.jmp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MinIOContainer;
import org.testcontainers.lifecycle.Startables;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

import dasniko.testcontainers.keycloak.KeycloakContainer;
import ru.demo.jmp.JMatrixExamplesApp;
import ru.ilecorp.jmp.core.config.JAppProperties;
import ru.ilecorp.jmp.core.domain.JMigrationContextService;

@SpringBootTest(properties = {
    "spring.flyway.locations=classpath:migrations"
})
@ContextConfiguration(classes = { JMatrixExamplesApp.class })
public abstract class TstBaseApp {

  @Autowired
  protected JMigrationContextService testContextService;

  private static final PostgreSQLContainer postgres = new PostgreSQLContainer(
      DockerImageName.parse("postgres:15-alpine"))
      .withDatabaseName("jmp")
      .withUsername("jmp")
      .withPassword(JAppProperties.generateSecret());

  private static final String JMP_S3_BUCKET = "jmp";
  private static final String JMP_S3_ROOT_USER = JAppProperties.generateSecret();
  private static final String JMP_S3_ROOT_PASSWORD = JAppProperties.generateSecret();
  private static final String JMP_S3_KEY = JAppProperties.generateSecret();
  private static final String JMP_S3_SECRET = JAppProperties.generateSecret();

  private static MinIOContainer minio = new MinIOContainer(
      DockerImageName.parse("pgsty/minio:RELEASE.2026-08-04T00-00-00Z")
          .asCompatibleSubstituteFor("minio/minio"))
      .withUserName(JMP_S3_ROOT_USER)
      .withPassword(JMP_S3_ROOT_PASSWORD);

  private static final String JMP_KEYCLOAK_MASTER_USER = "admin";
  private static final String JMP_KEYCLOAK_MASTER_PASSWORD = JAppProperties.generateSecret();
  private static final String JMP_KEYCLOAK_REALM = "jmp";

  private static final KeycloakContainer keycloak = new KeycloakContainer("keycloak/keycloak:20.0.1")
      .withAdminUsername(JMP_KEYCLOAK_MASTER_USER)
      .withAdminPassword(JMP_KEYCLOAK_MASTER_PASSWORD)
      .withEnv("KEYCLOAK_ADMIN", JMP_KEYCLOAK_MASTER_USER)
      .withEnv("KEYCLOAK_ADMIN_PASSWORD", JMP_KEYCLOAK_MASTER_PASSWORD)
      .waitingFor(
          org.testcontainers.containers.wait.strategy.Wait
              .forHttp("/realms/master")
              .forPort(8080)
              .forStatusCode(200));

  static {
    Startables.deepStart(postgres, minio, keycloak).join();
  }

  @DynamicPropertySource
  static void configureProperties(DynamicPropertyRegistry registry) {
    registry.add("jmp.ds.url", postgres::getJdbcUrl);
    registry.add("jmp.ds.user", postgres::getUsername);
    registry.add("jmp.ds.password", postgres::getPassword);
    registry.add("jmp.ds.driver", () -> "org.postgresql.Driver");
    registry.add("jmp.ds.schema", () -> "platform");

    registry.add("jmp.s3.url", minio::getS3URL);
    registry.add("jmp.s3.key", () -> JMP_S3_KEY);
    registry.add("jmp.s3.secret", () -> JMP_S3_SECRET);
    registry.add("jmp.s3.root-user", () -> JMP_S3_ROOT_USER);
    registry.add("jmp.s3.root-password", () -> JMP_S3_ROOT_PASSWORD);
    registry.add("jmp.s3.bucket", () -> JMP_S3_BUCKET);
    registry.add("jmp.s3.mode", () -> "POST_CHECKIN");

    registry.add("jmp.keycloak.server", keycloak::getAuthServerUrl);
    registry.add("spring.security.oauth2.resourceserver.jwt.issuer-uri",
        () -> keycloak.getAuthServerUrl() + "/realms/" + JMP_KEYCLOAK_REALM);
    registry.add("jmp.keycloak.master-user", () -> JMP_KEYCLOAK_MASTER_USER);
    registry.add("jmp.keycloak.master-password", () -> JMP_KEYCLOAK_MASTER_PASSWORD);
    registry.add("jmp.keycloak.migration-client-id", () -> "jmp-migration");
    registry.add("jmp.keycloak.migration-client-secret", () -> JAppProperties.generateSecret());
    registry.add("jmp.keycloak.realm", () -> JMP_KEYCLOAK_REALM);
    registry.add("jmp.keycloak.new-persons-group-name", () -> "JMPNewPersons");
    registry.add("jmp.keycloak.jwt-server",
        () -> keycloak.getAuthServerUrl() + "/realms/" + JMP_KEYCLOAK_REALM);
    registry.add("jmp.keycloak.spa-client", () -> "jmp-spa");

    registry.add("jmp.common.root-url", () -> "http://localhost:4040");
    registry.add("jmp.common.stoken-secret", () -> JAppProperties.generateSecret());
  }
}
