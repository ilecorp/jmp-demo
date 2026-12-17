package ru.ilecorp.jmp.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JIntegerRange;

@JModelPart
public class AttrTstIntegerRange extends JAttribute {
  public final static AttrTstIntegerRange INSTANCE = new AttrTstIntegerRange();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JIntegerRange(111, 999);
  }
}
