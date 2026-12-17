package ru.ilecorp.jmp.schema.type;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstIntegerRange;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstRealRange;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstStringMulti;
import ru.ilecorp.jmp.schema.attribute.AttrTstStringMultiEmpty;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestampRange;

@JModelPart
public class TypeTstFull extends JType {
  public final static TypeTstFull INSTANCE = new TypeTstFull();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(
        AttrTstString.INSTANCE,
        AttrTstInteger.INSTANCE,
        AttrTstReal.INSTANCE,
        AttrTstBoolean.INSTANCE,
        AttrTstTimestamp.INSTANCE,

        AttrTstStringMulti.INSTANCE,
        AttrTstStringMultiEmpty.INSTANCE,

        AttrTstIntegerRange.INSTANCE,

        AttrTstRealRange.INSTANCE,

        AttrTstTimestampRange.INSTANCE);
  }
}
