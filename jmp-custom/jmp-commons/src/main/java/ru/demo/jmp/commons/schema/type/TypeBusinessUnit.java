package ru.demo.jmp.commons.schema.type;

import java.util.Set;

import ru.demo.jmp.commons.schema.ui.navigator.NaviBusinessUnit;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeBusinessUnit extends JType {
  public final static TypeBusinessUnit INSTANCE = new TypeBusinessUnit();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  @Override
  public JMenu getNavigator() {
    return NaviBusinessUnit.INSTANCE;
  }

}
