package ru.demo.jmp.zif.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;

@JModelPart
public class AttrTireReplacementPlan extends JAttribute {
  public final static AttrTireReplacementPlan INSTANCE = new AttrTireReplacementPlan();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JDataTypeValue.JTimeStamp();
  }

  @Override
  public String getDescription() {
    return "Плановая дата замены";
  }
}
