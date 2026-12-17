package ru.demo.jmp.commons.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JTimeStamp;

@JModelPart
public class AttrBirthday extends JAttribute {
  public final static AttrBirthday INSTANCE = new AttrBirthday();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JTimeStamp();
  }
}
