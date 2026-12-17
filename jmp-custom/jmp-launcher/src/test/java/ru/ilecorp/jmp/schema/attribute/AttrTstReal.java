package ru.ilecorp.jmp.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JReal;

@JModelPart
public class AttrTstReal extends JAttribute {
  public final static AttrTstReal INSTANCE = new AttrTstReal();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JReal(9999.9999);
  }
}
