package ru.ilecorp.jmp.schema.attribute;

import java.time.Instant;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JTimeStamp;

@JModelPart
public class AttrTstTimestamp extends JAttribute {
  public final static AttrTstTimestamp INSTANCE = new AttrTstTimestamp();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JTimeStamp(Instant.parse("2026-06-17T09:15:30.123Z"));
  }
}
