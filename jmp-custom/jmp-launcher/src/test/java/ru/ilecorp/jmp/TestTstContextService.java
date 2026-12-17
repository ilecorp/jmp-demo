package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.role.RoleSystemAdmin;
import ru.ilecorp.jmp.schema.role.RoleAccess1;

class TestTstContextService extends TstBaseApp {

  @Test
  void migrationContextUsesRealTokenRoles() {
    JContext ctx = testContextService.createMigrationContext();

    assertTrue(ctx.isSystemAdmin());
  }

  @Test
  void migrationContextOverridesRoles() {
    JContext ctx = testContextService.createMigrationContext(Set.of(RoleAccess1.INSTANCE));

    assertFalse(ctx.isSystemAdmin());
    assertTrue(ctx.containsRole(RoleAccess1.INSTANCE));
    assertFalse(ctx.containsRole(RoleSystemAdmin.INSTANCE));
  }

  @Test
  void customContextOverridesIdentity() {
    UUID id = UUID.randomUUID();
    JContext ctx = testContextService.createUserContext(id, "test-user", Set.of(RoleAccess1.INSTANCE));

    assertEquals(id, ctx.getId());
    assertEquals("test-user", ctx.getLogin());
    assertFalse(ctx.isSystemAdmin());
    assertTrue(ctx.containsRole(RoleAccess1.INSTANCE));
  }
}
