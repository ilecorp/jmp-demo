package ru.ilecorp.jmp.schema.attribute;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JTimeStampRange;

@JModelPart
public class AttrTstTimestampRange extends JAttribute {
  public final static AttrTstTimestampRange INSTANCE = new AttrTstTimestampRange();

  @Override
  protected JDataTypeValue defineDataTypeValue() {
    return new JTimeStampRange(Instant.now().minus(3, ChronoUnit.DAYS), Instant.now());
  }
}
