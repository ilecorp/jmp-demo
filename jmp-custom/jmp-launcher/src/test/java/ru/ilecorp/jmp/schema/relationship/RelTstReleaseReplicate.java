package ru.ilecorp.jmp.schema.relationship;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.type.TypeTstRelease;

@JModelPart
public class RelTstReleaseReplicate extends JRelationship {
  public final static RelTstReleaseReplicate INSTANCE = new RelTstReleaseReplicate();

  public JResolution defineResolution() {
    return JResolution.TYPE_TYPE;
  }

  protected Set<JDataType> defineFromDataTypes() {
    return JType.of(TypeTstRelease.INSTANCE);
  }

  protected Set<JDataType> defineToDataTypes() {
    return JType.of(TypeTstRelease.INSTANCE);
  }

  public Cardinality defineFromCardinality() {
    return Cardinality.MANY;
  }

  public Cardinality defineToCardinality() {
    return Cardinality.MANY;
  }

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrTstString.INSTANCE);
  }

  public boolean definePreventDuplicates() {
    return true;
  }
}
