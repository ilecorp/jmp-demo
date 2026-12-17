package ru.ilecorp.jmp.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JStringMulti;

@JModelPart
public class AttrTstStringMultiEmpty extends JAttribute {
  public final static AttrTstStringMultiEmpty INSTANCE = new AttrTstStringMultiEmpty();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JStringMulti();
  }
}
