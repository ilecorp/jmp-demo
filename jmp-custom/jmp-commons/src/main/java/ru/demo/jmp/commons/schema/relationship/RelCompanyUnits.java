package ru.demo.jmp.commons.schema.relationship;

import java.util.Collections;
import java.util.Set;

import ru.demo.jmp.commons.schema.type.TypeBusinessUnit;
import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;

@JModelPart
public class RelCompanyUnits extends JRelationship {
  public final static RelCompanyUnits INSTANCE = new RelCompanyUnits();

  @Override
  public JResolution defineResolution() {
    return JResolution.TYPE_TYPE;
  }

  @Override
  protected Set<JDataType> defineFromDataTypes() {
    return Set.of(TypeCompany.INSTANCE, TypeBusinessUnit.INSTANCE);
  }

  @Override
  protected Set<JDataType> defineToDataTypes() {
    return Set.of(TypeBusinessUnit.INSTANCE);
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
    return Collections.emptySet();
  }

  @Override
  public boolean definePreventDuplicates() {
    return true;
  }
}
