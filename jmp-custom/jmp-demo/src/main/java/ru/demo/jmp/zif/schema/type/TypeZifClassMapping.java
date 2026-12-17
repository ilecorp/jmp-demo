package ru.demo.jmp.zif.schema.type;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeZifClassMapping extends JType {
  public final static TypeZifClassMapping INSTANCE = new TypeZifClassMapping();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  @Override
  public String getDescription() {
    return "Мэппинг";
  }

}
