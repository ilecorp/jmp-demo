package ru.demo.jmp.commons.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;

@JModelPart
public class AttrTIN extends JAttribute {
  public final static AttrTIN INSTANCE = new AttrTIN();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JString();
  }
}
