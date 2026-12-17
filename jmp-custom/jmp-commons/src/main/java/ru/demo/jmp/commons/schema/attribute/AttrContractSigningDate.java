package ru.demo.jmp.commons.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JTimeStamp;

@JModelPart
public class AttrContractSigningDate extends JAttribute {
  public final static AttrContractSigningDate INSTANCE = new AttrContractSigningDate();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JTimeStamp();
  }
}
