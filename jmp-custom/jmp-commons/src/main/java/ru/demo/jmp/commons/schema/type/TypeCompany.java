package ru.demo.jmp.commons.schema.type;

import java.util.Set;

import ru.demo.jmp.commons.schema.attribute.AttrTIN;
import ru.demo.jmp.commons.schema.ui.navigator.NaviCompany;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;

@JModelPart
public class TypeCompany extends JType {
  public final static TypeCompany INSTANCE = new TypeCompany();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrEmail.INSTANCE, AttrTIN.INSTANCE);
  }

  @Override
  public JMenu getNavigator() {
    return NaviCompany.INSTANCE;
  }

}
