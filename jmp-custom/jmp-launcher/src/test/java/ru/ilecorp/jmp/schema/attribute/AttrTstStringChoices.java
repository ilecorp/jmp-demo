package ru.ilecorp.jmp.schema.attribute;

import java.util.List;

import org.springframework.util.Assert;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;

@JModelPart
public class AttrTstStringChoices extends JAttribute {
  public final static AttrTstStringChoices INSTANCE = new AttrTstStringChoices();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JString("qqq");
  }

  @Override
  public void simpleCheck(JDataTypeValue newValue) {
    Assert.isTrue(!newValue.getDisplayValue().equalsIgnoreCase("rrr"), "Значение не должно быть равно rrr");
  }

  @Override
  protected List<String> defineChoices() {
    return List.of(
        "qqq",
        "www",
        "eee",
        "rrr");
  }
}
