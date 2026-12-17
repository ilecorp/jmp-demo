package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.Map;

import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.admin.JPolicy.JState;
import ru.ilecorp.jmp.core.admin.JPromoteInfo;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.SelectObjectBasics;
import ru.ilecorp.jmp.core.exception.JStateTransitionNotFoundError;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll.StateArchive;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll.StateNew;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll.StatePublished;
import ru.ilecorp.jmp.schema.policy.PolicyTstExternal;
import ru.ilecorp.jmp.schema.select.SelectObjectStates;
import ru.ilecorp.jmp.schema.select.SelectStates;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

public class TestObjectStates extends TstBaseApp {

  @Test
  void test() {
    JContext ctx = testContextService.createMigrationContext();

    JDomainObject domainObject = new JDomainObject();
    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      domainObject.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);
    });

    promote(ctx, domainObject);
    demote(ctx, domainObject);

    domainObject.setExternalState(ctx, PolicyTstExternal.StateNew.INSTANCE);

    SelectObjectBasics basics = domainObject.selectBasics(ctx);
    SelectObjectStates jslStates = domainObject.select(ctx, SelectObjectStates.class);

    for (Map.Entry<JState, JPromoteInfo> entry : jslStates.getStates().entrySet()) {
      assertNull(entry.getValue().end());
    }

    assertEquals(PolicyTstExternal.StateNew.INSTANCE.getName(), basics.getExternalState());

    SelectStates jsl = domainObject.select(ctx, SelectStates.class);
    assertEquals(PolicyTstExternal.StateNew.INSTANCE.getName(), jsl.getExternalState());
    assertEquals(PolicyTstExternal.StateNew.INSTANCE.getName(), jsl.getStates().get(StateNew.INSTANCE).externalState());

    domainObject.promote(ctx);

    basics = domainObject.selectBasics(ctx);
    assertEquals(null, basics.getExternalState());
  }

  static void promote(JContext ctx, JDomainObject domainObject) {
    JSelectObject jslObject = domainObject.select(ctx, JSelectObject.class);
    assertSame(StateNew.INSTANCE, jslObject.getState());

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      domainObject.promote(ctx);
    });

    jslObject = domainObject.select(ctx, JSelectObject.class);
    assertSame(StatePublished.INSTANCE, jslObject.getState());

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      domainObject.promote(ctx);
    });

    jslObject = domainObject.select(ctx, JSelectObject.class);
    assertSame(StateArchive.INSTANCE, jslObject.getState());

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        domainObject.promote(ctx);
      });
    } catch (Exception ex) {
      assertSame(JStateTransitionNotFoundError.class, ex.getClass());
    }
  }

  static void demote(JContext ctx, JDomainObject domainObject) {
    JSelectObject jslObject = domainObject.select(ctx, JSelectObject.class);
    assertSame(StateArchive.INSTANCE, jslObject.getState());

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      domainObject.demote(ctx);
    });

    jslObject = domainObject.select(ctx, JSelectObject.class);
    assertSame(StatePublished.INSTANCE, jslObject.getState());

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      domainObject.demote(ctx);
    });

    jslObject = domainObject.select(ctx, JSelectObject.class);
    assertSame(StateNew.INSTANCE, jslObject.getState());

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        domainObject.demote(ctx);
      });
    } catch (Exception ex) {
      assertSame(JStateTransitionNotFoundError.class, ex.getClass());
    }
  }

}
