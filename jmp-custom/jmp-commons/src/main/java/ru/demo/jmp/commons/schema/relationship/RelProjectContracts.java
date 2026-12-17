package ru.demo.jmp.commons.schema.relationship;

import java.util.Set;

import ru.demo.jmp.commons.schema.type.TypeContract;
import ru.demo.jmp.commons.schema.type.TypeProject;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;

@JModelPart
public class RelProjectContracts extends JRelationship {
  public final static RelProjectContracts INSTANCE = new RelProjectContracts();

  @Override
  public JResolution defineResolution() {
    return JResolution.TYPE_TYPE;
  }

  @Override
  protected Set<JDataType> defineFromDataTypes() {
    return Set.of(TypeProject.INSTANCE);
  }

  @Override
  protected Set<JDataType> defineToDataTypes() {
    return Set.of(TypeContract.INSTANCE);
  }

  @Override
  public Cardinality defineFromCardinality() {
    return Cardinality.MANY;
  }

  @Override
  public Cardinality defineToCardinality() {
    return Cardinality.ONE;
  }

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  @Override
  public boolean definePreventDuplicates() {
    return true;
  }
}
