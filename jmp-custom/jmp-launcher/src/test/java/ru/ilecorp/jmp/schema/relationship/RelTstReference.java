package ru.ilecorp.jmp.schema.relationship;

import java.util.Set;

import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.demo.jmp.commons.schema.type.TypeProject;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;
import ru.ilecorp.jmp.schema.type.TypeTstReference;

@JModelPart
public class RelTstReference extends JRelationship {
  public final static RelTstReference INSTANCE = new RelTstReference();

  @Override
  public JResolution defineResolution() {
    return JResolution.TYPE_TYPE;
  }

  @Override
  protected Set<JDataType> defineFromDataTypes() {
    return Set.of(TypePerson.INSTANCE, TypeProject.INSTANCE, TypeCompany.INSTANCE);
  }

  @Override
  protected Set<JDataType> defineToDataTypes() {
    return Set.of(TypeTstReference.INSTANCE);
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
  public boolean definePreventDuplicates() {
    return true;
  }

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

}
