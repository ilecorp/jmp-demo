package ru.demo.jmp.zif.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;

@JModelPart
public class AttrTireReplacementReason extends JAttribute {
  public final static AttrTireReplacementReason INSTANCE = new AttrTireReplacementReason();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JDataTypeValue.JString();
  }

  @Override
  public String getDescription() {
    return "Причины замены";
  }
}
