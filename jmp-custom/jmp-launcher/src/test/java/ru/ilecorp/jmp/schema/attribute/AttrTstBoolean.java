package ru.ilecorp.jmp.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JBoolean;

@JModelPart
public class AttrTstBoolean extends JAttribute {
  public final static AttrTstBoolean INSTANCE = new AttrTstBoolean();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JBoolean(true);
  }
}
