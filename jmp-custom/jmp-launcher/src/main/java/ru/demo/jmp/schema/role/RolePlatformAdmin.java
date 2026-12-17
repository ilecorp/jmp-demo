package ru.demo.jmp.schema.role;

import java.util.Set;

import ru.demo.jmp.commons.schema.role.RolePersonAdmin;
import ru.ilecorp.jmp.core.admin.JRole;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.support.schema.role.RoleAppSupportInspector;

@JModelPart
public class RolePlatformAdmin extends JRole {
  public final static RolePlatformAdmin INSTANCE = new RolePlatformAdmin();

  @Override
  protected Set<JRole> defineParents() {
    return Set.of(RolePersonAdmin.INSTANCE, RoleAppSupportInspector.INSTANCE);
  }
}
