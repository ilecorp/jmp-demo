package ru.demo.jmp.zif.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;

@JModelPart
public class AttrTireAcceptablePressure extends JAttribute {
  public final static AttrTireAcceptablePressure INSTANCE = new AttrTireAcceptablePressure();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JDataTypeValue.JRealRange();
  }

  @Override
  public String getDescription() {
    return "Давление шины";
  }
}
