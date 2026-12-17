package ru.demo.jmp.commons.schema.relationship;

import java.util.Set;

import ru.demo.jmp.commons.schema.attribute.AttrPersonRole;
import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;

@JModelPart
public class RelOrganizationMember extends JRelationship {
  public final static RelOrganizationMember INSTANCE = new RelOrganizationMember();

  @Override
  public JResolution defineResolution() {
    return JResolution.TYPE_TYPE;
  }

  @Override
  protected Set<JDataType> defineFromDataTypes() {
    return Set.of(TypeCompany.INSTANCE);
  }

  @Override
  protected Set<JDataType> defineToDataTypes() {
    return Set.of(TypePerson.INSTANCE);
  }

  @Override
  public Cardinality defineFromCardinality() {
    return Cardinality.MANY;
  }

  @Override
  public Cardinality defineToCardinality() {
    return Cardinality.MANY;
  }

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrPersonRole.INSTANCE);
  }

  @Override
  public boolean definePreventDuplicates() {
    return true;
  }
}
