package ru.demo.jmp.zif.schema.type;

import java.util.Set;

import ru.demo.jmp.zif.schema.attribute.AttrTireAcceptablePressure;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeTireBrand extends JType {
  public final static TypeTireBrand INSTANCE = new TypeTireBrand();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrTireAcceptablePressure.INSTANCE);
  }

  @Override
  public String getDescription() {
    return "Справочник марки шин";
  }

}
