package ru.demo.jmp.commons.schema.type;

import java.util.Set;

import ru.demo.jmp.commons.schema.attribute.AttrContractCost;
import ru.demo.jmp.commons.schema.attribute.AttrContractEndDate;
import ru.demo.jmp.commons.schema.attribute.AttrContractSigningDate;
import ru.demo.jmp.commons.schema.ui.navigator.NaviContract;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeContract extends JType {
  public final static TypeContract INSTANCE = new TypeContract();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(
        AttrContractCost.INSTANCE,
        AttrContractSigningDate.INSTANCE,
        AttrContractEndDate.INSTANCE);
  }

  @Override
  public JMenu getNavigator() {
    return NaviContract.INSTANCE;
  }
}
