package ru.demo.jmp.commons.schema.relationship;

import java.util.Set;

import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.demo.jmp.commons.schema.type.TypeContract;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;

@JModelPart
public class RelContractCustomer extends JRelationship {
  public final static RelContractCustomer INSTANCE = new RelContractCustomer();

  @Override
  public JResolution defineResolution() {
    return JResolution.TYPE_TYPE;
  }

  @Override
  protected Set<JDataType> defineFromDataTypes() {
    return Set.of(TypeContract.INSTANCE);
  }

  @Override
  protected Set<JDataType> defineToDataTypes() {
    return Set.of(TypeCompany.INSTANCE);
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
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  @Override
  public boolean definePreventDuplicates() {
    return true;
  }
}
