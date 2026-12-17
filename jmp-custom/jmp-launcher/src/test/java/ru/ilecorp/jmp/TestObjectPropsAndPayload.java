package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.SelectObjectPayload;
import ru.ilecorp.jmp.core.domain.SelectObjectProperties;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.select.SelectObjectPayloadTest;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

public class TestObjectPropsAndPayload extends TstBaseApp {

  @Test
  @DisplayName("Проверяем JDomainObject.setProperties и setPayload")
  public void objectMetadataChanges() {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject object = new JDomainObject();
      object.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);

      String j = "[{\"id\": 2, \"product\": \"Phone\"}]";

      object.changes().setProperties(j);
      object.changes().setPayload(j);

      object.applyChanges(ctx);

      assertEquals(j, object.select(ctx, SelectObjectProperties.class).getProperties());
      assertEquals(j, object.select(ctx, SelectObjectPayload.class).getPayload());
      assertTrue(object.select(ctx, SelectObjectPayloadTest.class).isPayloadExists());

    });
  }
}
