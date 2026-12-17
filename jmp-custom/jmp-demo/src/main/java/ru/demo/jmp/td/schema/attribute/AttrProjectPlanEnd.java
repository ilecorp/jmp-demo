package ru.demo.jmp.td.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JTimeStamp;

@JModelPart
public class AttrProjectPlanEnd extends JAttribute {
  public final static AttrProjectPlanEnd INSTANCE = new AttrProjectPlanEnd();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JTimeStamp();
  }
}
