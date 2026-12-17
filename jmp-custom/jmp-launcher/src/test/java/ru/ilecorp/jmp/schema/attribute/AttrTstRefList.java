package ru.ilecorp.jmp.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JRefMulti;

@JModelPart
public class AttrTstRefList extends JAttribute {
  public final static AttrTstRefList INSTANCE = new AttrTstRefList();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JRefMulti();
  }
}
