package ru.ilecorp.jmp.schema.attribute;

import org.springframework.util.Assert;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;

@JModelPart
public class AttrTstIntegerChoices extends JAttribute {
  public final static AttrTstIntegerChoices INSTANCE = new AttrTstIntegerChoices();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JInteger(44);
  }

  @Override
  public void simpleCheck(JDataTypeValue newValue) {
    long val = ((JInteger) newValue).getValue();

    Assert.isTrue(val <= 100, "Значение должно быть меньше или равно 100");
    Assert.isTrue(val >= 0, "Значение должно быть больше или равно 0");
    Assert.isTrue(val != 55, "Значение не должно быть равно 55");
  }

}
