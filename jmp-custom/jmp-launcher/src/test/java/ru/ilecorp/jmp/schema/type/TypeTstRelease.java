package ru.ilecorp.jmp.schema.type;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.SelectUniqueByTCR;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.relationship.RelTstReleaseFloat;
import ru.ilecorp.jmp.schema.relationship.RelTstReleaseReplicate;

@JModelPart
public class TypeTstRelease extends JType {
  public final static TypeTstRelease INSTANCE = new TypeTstRelease();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(
        AttrTstString.INSTANCE,
        AttrTstInteger.INSTANCE,
        AttrTstReal.INSTANCE,
        AttrTstBoolean.INSTANCE,
        AttrTstTimestamp.INSTANCE);
  }

  @Override
  protected Set<JRelationship> defineFloatFromOnClone() {
    return Set.of(RelTstReleaseFloat.INSTANCE);
  }

  @Override
  protected Set<JRelationship> defineFloatFromOnRelease() {
    return Set.of(RelTstReleaseFloat.INSTANCE);
  }

  @Override
  protected Set<JRelationship> defineFloatToOnClone() {
    return Set.of(RelTstReleaseFloat.INSTANCE);
  }

  @Override
  protected Set<JRelationship> defineFloatToOnRelease() {
    return Set.of(RelTstReleaseFloat.INSTANCE);
  }

  @Override
  protected Set<JRelationship> defineReplicateFromOnClone() {
    return Set.of(RelTstReleaseReplicate.INSTANCE);
  }

  @Override
  protected Set<JRelationship> defineReplicateFromOnRelease() {
    return Set.of(RelTstReleaseReplicate.INSTANCE);
  }

  @Override
  protected Set<JRelationship> defineReplicateToOnClone() {
    return Set.of(RelTstReleaseReplicate.INSTANCE);
  }

  @Override
  protected Set<JRelationship> defineReplicateToOnRelease() {
    return Set.of(RelTstReleaseReplicate.INSTANCE);
  }

  @Override
  protected Set<JAttribute> defineResetOnClone() {
    return Set.of(AttrTstString.INSTANCE,
        AttrTstInteger.INSTANCE);
  }

  @Override
  protected Set<JAttribute> defineResetOnRelease() {
    return Set.of(AttrTstString.INSTANCE,
        AttrTstInteger.INSTANCE);
  }

  @Override
  protected Class<? extends JSelectObject> defineUniqueRule() {
    return SelectUniqueByTCR.class;
  }

}
