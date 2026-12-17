package ru.ilecorp.jmp.handle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

import ru.demo.jmp.JMatrixExamplesApp;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JMigrationContextService;
import ru.ilecorp.jmp.schema.select.SelectProject;

@SpringBootTest
@ContextConfiguration(classes = { JMatrixExamplesApp.class })
public class TstSelectWithRelated {
  @Autowired
  private JMigrationContextService testContextService;

  @Test
  public void test() {
    JContext ctx = testContextService.createMigrationContext();
    JDomainObject object = new JDomainObject(UUID.fromString("76a854a9-cf8a-440a-9e74-d727a9a123eb"));
    SelectProject result = object.select(ctx, SelectProject.class);

    assertEquals(4, result.getSets().size());
  }
}
