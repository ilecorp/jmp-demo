package ru.ilecorp.jmp.schema.type;

import java.util.Set;

import ru.demo.jmp.commons.schema.attribute.AttrAttA;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeTypeA extends JType {
  public final static TypeTypeA INSTANCE = new TypeTypeA();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrAttA.INSTANCE);
  }
}
