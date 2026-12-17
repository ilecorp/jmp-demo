package ru.demo.jmp.zif.schema.attribute;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;

@JModelPart
public class AttrTireLocation extends JAttribute {
  public final static AttrTireLocation INSTANCE = new AttrTireLocation();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JDataTypeValue.JString();
  }

  @Override
  public String getDescription() {
    return "Расположение шины";
  }

  @Override
  protected List<String> defineChoices() {
    return List.of("FL", "FR", "RL", "RR");
  }
}
