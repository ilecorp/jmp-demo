package ru.ilecorp.jmp.schema.type;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeTstReference extends JType {
  public final static TypeTstReference INSTANCE = new TypeTstReference();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

}
