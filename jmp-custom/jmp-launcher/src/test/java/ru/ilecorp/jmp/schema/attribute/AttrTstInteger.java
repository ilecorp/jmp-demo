package ru.ilecorp.jmp.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;

@JModelPart
public class AttrTstInteger extends JAttribute {
  public final static AttrTstInteger INSTANCE = new AttrTstInteger();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JInteger(9999);
  }
}
