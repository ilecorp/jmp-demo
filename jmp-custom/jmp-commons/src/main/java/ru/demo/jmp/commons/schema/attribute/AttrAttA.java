package ru.demo.jmp.commons.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JRealRange;

@JModelPart
public class AttrAttA extends JAttribute {
  public final static AttrAttA INSTANCE = new AttrAttA();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JRealRange();
  }
}
