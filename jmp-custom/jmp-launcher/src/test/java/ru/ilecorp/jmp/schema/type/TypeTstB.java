package ru.ilecorp.jmp.schema.type;

import java.util.Set;

import ru.demo.jmp.commons.schema.attribute.AttrAttB;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeTstB extends TypeTypeA {
  public final static TypeTstB INSTANCE = new TypeTstB();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrAttB.INSTANCE);
  }
}
