package ru.demo.jmp.supply.schema.relationship;

import java.util.Set;

import ru.demo.jmp.supply.schema.type.TypeAssetBranch;
import ru.demo.jmp.supply.schema.type.TypeAssetRoot;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;

@JModelPart
public class RelAssertBranch extends JRelationship {
  public final static RelAssertBranch INSTANCE = new RelAssertBranch();

  @Override
  public JResolution defineResolution() {
    return JResolution.TYPE_TYPE;
  }

  @Override
  protected Set<JDataType> defineFromDataTypes() {
    return Set.of(TypeAssetRoot.INSTANCE, TypeAssetBranch.INSTANCE);
  }

  @Override
  protected Set<JDataType> defineToDataTypes() {
    return Set.of(TypeAssetBranch.INSTANCE);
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
