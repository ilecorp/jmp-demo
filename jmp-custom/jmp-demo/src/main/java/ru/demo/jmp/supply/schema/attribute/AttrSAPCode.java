package ru.demo.jmp.supply.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;

@JModelPart
public class AttrSAPCode extends JAttribute {
  public final static AttrSAPCode INSTANCE = new AttrSAPCode();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JString();
  }
}
