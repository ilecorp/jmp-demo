package ru.demo.jmp.zif.schema.type;

import java.util.Set;

import ru.demo.jmp.zif.schema.attribute.AttrTireInstall;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementFact;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementPlan;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementReason;
import ru.demo.jmp.zif.schema.relationship.RelVehicleTire;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeTire extends JType {
  public final static TypeTire INSTANCE = new TypeTire();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(
        AttrTireInstall.INSTANCE,
        AttrTireReplacementPlan.INSTANCE,
        AttrTireReplacementFact.INSTANCE,
        AttrTireReplacementReason.INSTANCE);
  }

  @Override
  public String getDescription() {
    return "Шина";
  }

  @Override
  protected Set<JRelationship> defineReplicateFromOnRelease() {
    return Set.of(RelVehicleTire.INSTANCE);
  }

  @Override
  protected Set<JAttribute> defineResetOnRelease() {
    return Set.of(AttrTireReplacementFact.INSTANCE, AttrTireReplacementReason.INSTANCE);
  }

}
