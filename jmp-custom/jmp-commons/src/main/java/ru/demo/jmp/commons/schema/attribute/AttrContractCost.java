package ru.demo.jmp.commons.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JReal;

@JModelPart
public class AttrContractCost extends JAttribute {
  public final static AttrContractCost INSTANCE = new AttrContractCost();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JReal(0.0);
  }
}
