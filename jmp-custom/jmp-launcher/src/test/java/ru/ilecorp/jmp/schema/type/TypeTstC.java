package ru.ilecorp.jmp.schema.type;

import java.util.Set;

import ru.demo.jmp.commons.schema.attribute.AttrAttC;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeTstC extends TypeTstB {
  public final static TypeTstC INSTANCE = new TypeTstC();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrAttC.INSTANCE);
  }
}
