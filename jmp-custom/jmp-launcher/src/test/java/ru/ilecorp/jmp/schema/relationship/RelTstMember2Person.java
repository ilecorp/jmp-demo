package ru.ilecorp.jmp.schema.relationship;

import java.util.Set;

import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;

@JModelPart
public class RelTstMember2Person extends JRelationship {
  public final static RelTstMember2Person INSTANCE = new RelTstMember2Person();

  public JResolution defineResolution() {
    return JResolution.REL_TYPE;
  }

  protected Set<JDataType> defineFromDataTypes() {
    return JRelationship.of(RelMember.INSTANCE);
  }

  protected Set<JDataType> defineToDataTypes() {
    return JType.of(TypePerson.INSTANCE);
  }

  public Cardinality defineFromCardinality() {
    return Cardinality.MANY;
  }

  public Cardinality defineToCardinality() {
    return Cardinality.MANY;
  }

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  public boolean definePreventDuplicates() {
    return false;
  }
}
