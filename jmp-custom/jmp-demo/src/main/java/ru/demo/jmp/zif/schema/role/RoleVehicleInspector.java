package ru.demo.jmp.zif.schema.role;

import ru.ilecorp.jmp.core.admin.JRole;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class RoleVehicleInspector extends JRole {
  public final static RoleVehicleInspector INSTANCE = new RoleVehicleInspector();
}