package ru.ilecorp.jmp.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;

@JModelPart
public class AttrTstString extends JAttribute {
  public final static AttrTstString INSTANCE = new AttrTstString();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JString("Is Default Value");
  }
}
