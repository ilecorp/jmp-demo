package ru.ilecorp.jmp.schema.type;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.schema.attribute.AttrTstRefList;

@JModelPart
public class TypeTstRefList extends JType {
  public final static TypeTstRefList INSTANCE = new TypeTstRefList();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrTstRefList.INSTANCE);
  }
}
