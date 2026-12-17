package ru.demo.jmp.zif.schema.relationship;

import java.util.Set;

import ru.demo.jmp.zif.schema.attribute.AttrTireLocation;
import ru.demo.jmp.zif.schema.type.TypeTire;
import ru.demo.jmp.zif.schema.type.TypeVehicle;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;

@JModelPart
public class RelVehicleTire extends JRelationship {
  public final static RelVehicleTire INSTANCE = new RelVehicleTire();

  @Override
  public JResolution defineResolution() {
    return JResolution.TYPE_TYPE;
  }

  @Override
  protected Set<JDataType> defineFromDataTypes() {
    return Set.of(TypeVehicle.INSTANCE);
  }

  @Override
  protected Set<JDataType> defineToDataTypes() {
    return Set.of(TypeTire.INSTANCE);
  }

  @Override
  public Cardinality defineFromCardinality() {
    return Cardinality.ONE;
  }

  @Override
  public Cardinality defineToCardinality() {
    return Cardinality.MANY;
  }

  @Override
  public boolean definePreventDuplicates() {
    return true;
  }

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrTireLocation.INSTANCE);
  }

  @Override
  public String getDescription() {
    return "Авто-Шина";
  }
}
