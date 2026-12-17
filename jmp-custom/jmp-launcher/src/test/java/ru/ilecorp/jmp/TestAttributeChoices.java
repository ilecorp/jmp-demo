package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JReal;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.exception.JAttributeValueError;
import ru.ilecorp.jmp.schema.attribute.AttrTstIntegerChoices;
import ru.ilecorp.jmp.schema.attribute.AttrTstIntegerChoices2;
import ru.ilecorp.jmp.schema.attribute.AttrTstRealChoices;
import ru.ilecorp.jmp.schema.attribute.AttrTstRealChoices2;
import ru.ilecorp.jmp.schema.attribute.AttrTstStringChoices;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

public class TestAttributeChoices extends TstBaseApp {
  @Test
  void test() {
    JContext ctx = testContextService.createMigrationContext();

    testString(ctx);
    testInteger(ctx);
    testReal(ctx);
  }

  static void testString(JContext ctx) {
    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      createObject(ctx, "qqq");
    });

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      createObject(ctx, "www");
    });

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, "rrr");
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }
  }

  static void testInteger(JContext ctx) {
    // 0 <= value1 <= 100
    // 0 < value2 < 100
    // value1 != 55 and value2 != 55

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      createObject(ctx, 0, 1);
    });
    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      createObject(ctx, 5, 5);
    });
    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      createObject(ctx, 100, 99);
    });

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, 101, 50);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }
    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, 50, 100);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, -1, 50);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, 50, 101);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, 55, 50);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, 50, 55);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }
  }

  static void testReal(JContext ctx) {
    // 0.0 <= value1 <= 100.0
    // 0.0 < value2 < 100.0
    // value1 != 55.55 and value2 != 55.55

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      createObject(ctx, 0.0, 0.1);
    });
    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      createObject(ctx, 5.5, 5.5);
    });
    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      createObject(ctx, 100.0, 99.99);
    });

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, -1.0, 50.0);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, 50.0, 0.0);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, 100.1, 50.0);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, 50.0, 100.0);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, 55.55, 50.0);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        createObject(ctx, 50.0, 55.55);
      });
    } catch (Exception ex) {
      assertSame(ex.getClass(), JAttributeValueError.class);
    }
  }

  static void createObject(JContext ctx, String value) {
    JDomainObject domainObject = new JDomainObject();
    domainObject.changes()
        .setAttributeValue(AttrTstStringChoices.INSTANCE, new JString(value));

    domainObject.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);
  }

  static void createObject(JContext ctx, long value1, long value2) {
    JDomainObject domainObject = new JDomainObject();
    domainObject.changes()
        .setAttributeValue(AttrTstIntegerChoices.INSTANCE, new JInteger(value1))
        .setAttributeValue(AttrTstIntegerChoices2.INSTANCE, new JInteger(value2));

    domainObject.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);
  }

  static void createObject(JContext ctx, double value1, double value2) {
    JDomainObject domainObject = new JDomainObject();
    domainObject.changes()
        .setAttributeValue(AttrTstRealChoices.INSTANCE, new JReal(value1))
        .setAttributeValue(AttrTstRealChoices2.INSTANCE, new JReal(value2));

    domainObject.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);
  }
}
