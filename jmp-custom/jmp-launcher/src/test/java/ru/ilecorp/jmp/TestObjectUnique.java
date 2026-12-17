package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.exception.JUniqueConstraintViolationError;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.type.TypeTstUnique;

public class TestObjectUnique extends TstBaseApp {

  @Test
  void testUnique() {
    JContext ctx = testContextService.createMigrationContext();

    JDomainObject domainObject = new JDomainObject();
    String newCode = UUID.randomUUID().toString();
    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, domainObject, newCode, "title1", "test1");

        createObject(ctx, new JDomainObject(), newCode, "title2", "test1");

        domainObject.delete(ctx);

        throw new RuntimeException("Not valid unique test");
      });
    } catch (Exception ex) {
      assertSame(JUniqueConstraintViolationError.class, ex.getClass());
    }
  }

  static JDomainObject createObject(JContext ctx, JDomainObject domainObject, String code, String title,
      String attValue) {
    domainObject.changes()
        .setCode(code)
        .setTitle(title)
        .setRelease(UUID.randomUUID().toString())
        .setAttributeValue(AttrTstString.INSTANCE, new JString(attValue));

    domainObject.create(ctx, TypeTstUnique.INSTANCE, PolicyTstAll.INSTANCE);

    return domainObject;
  }
}
