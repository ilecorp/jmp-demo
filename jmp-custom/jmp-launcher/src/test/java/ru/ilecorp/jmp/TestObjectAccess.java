package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.exception.JAccessDeniedError;
import ru.ilecorp.jmp.schema.policy.PolicyTstAccess;
import ru.ilecorp.jmp.schema.policy.PolicyTstAccess.State1;
import ru.ilecorp.jmp.schema.policy.PolicyTstAccess.State2;
import ru.ilecorp.jmp.schema.policy.PolicyTstAccess.State3;
import ru.ilecorp.jmp.schema.role.RoleAccess1;
import ru.ilecorp.jmp.schema.role.RoleAccess2;
import ru.ilecorp.jmp.schema.role.RoleAccess3;
import ru.ilecorp.jmp.schema.type.TypeTstAccess;

public class TestObjectAccess extends TstBaseApp {

  @Test
  void testAdmin() {
    JContext ctx = testContextService.createMigrationContext();

    JDomainObject domainObject = new JDomainObject();
    domainObject.create(ctx, TypeTstAccess.INSTANCE, PolicyTstAccess.INSTANCE);
    domainObject.promote(ctx);

    assertEquals(State2.INSTANCE, domainObject.selectShort(ctx).getState());

    domainObject.promote(ctx);
    assertEquals(State3.INSTANCE, domainObject.selectShort(ctx).getState());
  }

  @Test
  void testCreateWithoutRole() {
    JContext userCtx = testContextService.createUserContext(
        UUID.fromString("10000000-0000-0000-0000-000000000000"),
        "user1", Set.of());

    JDomainObject domainObject = new JDomainObject();
    try {
      domainObject.create(userCtx, TypeTstAccess.INSTANCE, PolicyTstAccess.INSTANCE);
    } catch (Exception ex) {
      assertEquals(JAccessDeniedError.class, ex.getClass());
    }
  }

  @Test
  void testCreateWithRole() {
    JContext ctx1 = testContextService.createUserContext(
        UUID.fromString("10000000-0000-0000-0000-000000000000"),
        "user1", Set.of(RoleAccess1.INSTANCE));

    JContext ctx2 = testContextService.createUserContext(
        UUID.fromString("20000000-0000-0000-0000-000000000001"),
        "user2", Set.of(RoleAccess1.INSTANCE));

    JDomainObject domainObject = new JDomainObject();
    domainObject.create(ctx1, TypeTstAccess.INSTANCE, PolicyTstAccess.INSTANCE);

    assertEquals(State1.INSTANCE, domainObject.selectShort(ctx1).getState());

    try {
      domainObject.selectShort(ctx2).getState();
    } catch (Exception ex) {
      assertEquals(JAccessDeniedError.class, ex.getClass());
    }

    domainObject.promote(ctx1);

    assertEquals(State2.INSTANCE, domainObject.selectShort(ctx1).getState());
    assertEquals(State2.INSTANCE, domainObject.selectShort(ctx2).getState());

    domainObject.changes().setTitle("test");
    domainObject.applyChanges(ctx2);

    assertEquals("test", domainObject.selectBasics(ctx2).getTitle());

  }

  @Test
  void testSearch() {
    JContext ctx = testContextService.createUserContext(
        UUID.fromString("30000000-0000-0000-0000-000000000000"),
        "user3", Set.of(RoleAccess2.INSTANCE));

    JQueryObjectResult queryResult = JDomainObject.query(ctx,
        JQueryObject.builder(Set.of(TypeTstAccess.INSTANCE)).build());

    assertEquals(1, queryResult.getTotal());

    JContext ctx2 = testContextService.createUserContext(
        UUID.fromString("40000000-0000-0000-0000-000000000000"),
        "user4", Set.of(RoleAccess3.INSTANCE));

    JQueryObjectResult queryResult2 = JDomainObject.query(ctx2,
        JQueryObject.builder(Set.of(TypeTstAccess.INSTANCE)).build());

    assertEquals(0, queryResult2.getFirstPage().size());

  }
}
