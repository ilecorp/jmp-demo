package ru.ilecorp.jmp.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JRealRange;

@JModelPart
public class AttrTstRealRange extends JAttribute {
  public final static AttrTstRealRange INSTANCE = new AttrTstRealRange();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JRealRange(111.111, 9999.9999);
  }
}
