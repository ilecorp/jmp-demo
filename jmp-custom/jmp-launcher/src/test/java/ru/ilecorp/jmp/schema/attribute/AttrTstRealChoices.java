package ru.ilecorp.jmp.schema.attribute;

import org.springframework.util.Assert;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JReal;

@JModelPart
public class AttrTstRealChoices extends JAttribute {
  public final static AttrTstRealChoices INSTANCE = new AttrTstRealChoices();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JReal(44.44);
  }

  @Override
  public void simpleCheck(JDataTypeValue newValue) {
    double val = ((JReal) newValue).getValue();

    Assert.isTrue(val <= 100.0, "Значение должно быть меньше или равно 100.0");
    Assert.isTrue(val >= 0.0, "Значение должно быть больше или равно 0.0");
    Assert.isTrue(val != 55.55, "Значение не должно быть равно 55.55");
  }

}
