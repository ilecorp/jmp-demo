package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ru.demo.jmp.commons.schema.policy.PolicyPerson;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JAttributeValues;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.SelectObjectShort;
import ru.ilecorp.jmp.core.exception.JBusinessError;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

public class TestObjectChanges extends TstBaseApp {

  @Test
  @DisplayName("Проверяем JDomainObject.applyChanges")
  public void updateType() {
    JContext ctx = testContextService.createMigrationContext();

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject object = new JDomainObject();
        object.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);

        SelectObjectShort objectShort = object.selectShort(ctx);

        assertEquals(TypeTstAllNew.INSTANCE, objectShort.getType());

        object.changes()
            .setType(TypePerson.INSTANCE);

        object.applyChanges(ctx);
      });
    } catch (JBusinessError ex) {
      assertEquals("ru.ilecorp.jmp.core.error.policy.type-not-supported", ex.getMessageKey());
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject object = new JDomainObject();
        object.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);

        SelectObjectShort objectShort = object.selectShort(ctx);

        assertEquals(TypeTstAllNew.INSTANCE, objectShort.getType());

        object.changes().setPolicy(PolicyPerson.INSTANCE);

        object.applyChanges(ctx);
      });
    } catch (JBusinessError ex) {
      assertEquals("ru.ilecorp.jmp.core.error.policy.type-not-supported", ex.getMessageKey());
    }

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject object = new JDomainObject();
      object.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);

      SelectObjectShort objectShort = object.selectShort(ctx);

      assertEquals(TypeTstAllNew.INSTANCE, objectShort.getType());

      object.changes()
          .setType(TypePerson.INSTANCE)
          .setPolicy(PolicyPerson.INSTANCE)
          .setAttributeValue(AttrEmail.INSTANCE, new JString("www"));

      object.applyChanges(ctx);

      JAttributeValues attr = object.selectAttributeValues(ctx);

      objectShort = object.selectShort(ctx);

      assertEquals(TypePerson.INSTANCE, objectShort.getType());
      assertEquals(PolicyPerson.INSTANCE, objectShort.getPolicy());
      assertEquals(PolicyPerson.StateNew.INSTANCE, objectShort.getState());
      assertEquals(TypePerson.INSTANCE.getAllAttributes().size(), attr.size());
      assertEquals("www", ((JString) attr.get(AttrEmail.INSTANCE)).getValue());
    });
  }
}
