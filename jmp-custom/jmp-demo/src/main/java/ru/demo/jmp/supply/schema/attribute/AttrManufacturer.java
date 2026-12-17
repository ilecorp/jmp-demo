package ru.demo.jmp.supply.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;

@JModelPart
public class AttrManufacturer extends JAttribute {
  public final static AttrManufacturer INSTANCE = new AttrManufacturer();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JString();
  }
}
