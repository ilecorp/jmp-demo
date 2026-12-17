package ru.demo.jmp.td.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;

@JModelPart
public class AttrNumberOfSheets extends JAttribute {
  public final static AttrNumberOfSheets INSTANCE = new AttrNumberOfSheets();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JDataTypeValue.JInteger(0);
  }
}
