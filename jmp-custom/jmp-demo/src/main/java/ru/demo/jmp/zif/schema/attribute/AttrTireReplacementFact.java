package ru.demo.jmp.zif.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;

@JModelPart
public class AttrTireReplacementFact extends JAttribute {
  public final static AttrTireReplacementFact INSTANCE = new AttrTireReplacementFact();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JDataTypeValue.JTimeStamp();
  }

  @Override
  public String getDescription() {
    return "Фактическая дата замены";
  }
}
