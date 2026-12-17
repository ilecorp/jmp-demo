package ru.ilecorp.jmp.schema.relationship;

import java.util.Set;

import ru.demo.jmp.commons.schema.attribute.AttrPersonRole;
import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;

@JModelPart
public class RelTstMemberOne2Many extends JRelationship {
  public final static RelTstMemberOne2Many INSTANCE = new RelTstMemberOne2Many();

  public JResolution defineResolution() {
    return JResolution.TYPE_TYPE;
  }

  protected Set<JDataType> defineFromDataTypes() {
    return JType.of(TypeCompany.INSTANCE);
  }

  protected Set<JDataType> defineToDataTypes() {
    return JType.of(TypePerson.INSTANCE);
  }

  public Cardinality defineFromCardinality() {
    return Cardinality.ONE;
  }

  public Cardinality defineToCardinality() {
    return Cardinality.ONE;
  }

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrPersonRole.INSTANCE);
  }

  public boolean definePreventDuplicates() {
    return true;
  }
}
