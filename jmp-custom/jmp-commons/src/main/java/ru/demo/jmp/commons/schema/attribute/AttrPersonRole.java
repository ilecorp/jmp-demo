package ru.demo.jmp.commons.schema.attribute;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;

@JModelPart
public class AttrPersonRole extends JAttribute {
  public final static AttrPersonRole INSTANCE = new AttrPersonRole();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JString("DESIGNER");
  }

  @Override
  protected List<String> defineChoices() {
    return List.of("GIP", "PM", "ENGINEER", "DESIGNER", "TECHNOLOGIST");
  }
}
