package ru.demo.jmp.commons.schema.attribute;

import org.springframework.util.Assert;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;

@JModelPart
public class AttrAge extends JAttribute {
  public final static AttrAge INSTANCE = new AttrAge();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JInteger(0);
  }

  @Override
  public void simpleCheck(JDataTypeValue newValue) {
    Assert.isTrue(((JInteger) newValue).getValue() >= 0, "Разрешены только положительные значения");
  }
}
