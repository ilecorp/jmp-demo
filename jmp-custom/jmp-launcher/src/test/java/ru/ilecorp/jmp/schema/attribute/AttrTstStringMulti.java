package ru.ilecorp.jmp.schema.attribute;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JStringMulti;

@JModelPart
public class AttrTstStringMulti extends JAttribute {
  public final static AttrTstStringMulti INSTANCE = new AttrTstStringMulti();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JStringMulti(List.of("Is Default Value 1", "Is Default Value 2"));
  }
}
