package ru.ilecorp.jmp.schema.type;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.select.SelectTstUnique;

@JModelPart
public class TypeTstUnique extends JType {
  public final static TypeTstUnique INSTANCE = new TypeTstUnique();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(
        AttrTstString.INSTANCE,
        AttrTstInteger.INSTANCE,
        AttrTstReal.INSTANCE,
        AttrTstBoolean.INSTANCE,
        AttrTstTimestamp.INSTANCE);
  }

  @Override
  protected Class<? extends JSelectObject> defineUniqueRule() {
    return SelectTstUnique.class;
  }
}
