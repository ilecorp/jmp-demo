package ru.demo.jmp.supply.schema.type;

import java.util.Set;

import ru.demo.jmp.supply.schema.attribute.AttrAssertPosition;
import ru.demo.jmp.supply.schema.attribute.AttrManufacturer;
import ru.demo.jmp.supply.schema.attribute.AttrSAPCode;
import ru.demo.jmp.supply.schema.ui.navigator.NaviAssetNode;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeAssetNode extends JType {
  public final static TypeAssetNode INSTANCE = new TypeAssetNode();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(
        AttrSAPCode.INSTANCE,
        AttrAssertPosition.INSTANCE,
        AttrManufacturer.INSTANCE);
  }

  @Override
  public JMenu getNavigator() {
    return NaviAssetNode.INSTANCE;
  }

}
