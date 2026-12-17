package ru.demo.jmp.zif.schema.type;

import java.util.Set;

import ru.demo.jmp.zif.schema.ui.form.FormExcavatorCreate;
import ru.demo.jmp.zif.schema.ui.navigator.NaviExcavator;
import ru.ilecorp.jmp.core.admin.IJTypeFormCreate;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeExcavator extends TypeVehicle implements IJTypeFormCreate {
  public final static TypeExcavator INSTANCE = new TypeExcavator();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  @Override
  public String getDescription() {
    return "Экскаватор";
  }

  @Override
  public JMenu getNavigator() {
    return NaviExcavator.INSTANCE;
  }

  @Override
  public JForm getFormCreate() {
    return FormExcavatorCreate.INSTANCE;
  }
}
