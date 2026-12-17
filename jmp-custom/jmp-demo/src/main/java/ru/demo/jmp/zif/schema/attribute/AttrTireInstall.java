package ru.demo.jmp.zif.schema.attribute;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;

@JModelPart
public class AttrTireInstall extends JAttribute {
  public final static AttrTireInstall INSTANCE = new AttrTireInstall();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JDataTypeValue.JTimeStamp();
  }

  @Override
  public String getDescription() {
    return "Timestamp установки";
  }
}
