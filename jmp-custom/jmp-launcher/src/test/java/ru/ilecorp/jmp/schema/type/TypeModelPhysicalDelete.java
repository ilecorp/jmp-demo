package ru.ilecorp.jmp.schema.type;

import java.util.List;
import java.util.Set;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JResolution;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;

public final class TypeModelPhysicalDelete {

  private TypeModelPhysicalDelete() {
  }

  @JModelPart("tst.PhysicalDeleteType")
  @Deprecated(forRemoval = true, since = "1767225600")
  public static final class TypeRemoved extends JType {
    public static final TypeRemoved INSTANCE = new TypeRemoved();

    @Override
    protected Set<JAttribute> defineAttributes() {
      return Set.of(AttrTstString.INSTANCE, AttrTstInteger.INSTANCE);
    }
  }

  @JModelPart("tst.PhysicalDeleteKeptType")
  public static final class TypeKept extends JType {
    public static final TypeKept INSTANCE = new TypeKept();

    @Override
    protected Set<JAttribute> defineAttributes() {
      return Set.of(AttrTstString.INSTANCE, AttrTstInteger.INSTANCE);
    }
  }

  @JModelPart("tst.PhysicalDeleteAttributeType")
  public static final class TypeAttrHolder extends JType {
    public static final TypeAttrHolder INSTANCE = new TypeAttrHolder();

    @Override
    protected Set<JAttribute> defineAttributes() {
      return Set.of(
          AttrTstString.INSTANCE,
          AttrTstInteger.INSTANCE,
          AttrRemovedString.INSTANCE,
          AttrRemovedInteger.INSTANCE);
    }
  }

  @JModelPart("tst.PhysicalDeleteRelationship")
  public static final class RelPhysicalDelete extends JRelationship {
    public static final RelPhysicalDelete INSTANCE = new RelPhysicalDelete();

    @Override
    public JResolution defineResolution() {
      return JResolution.TYPE_TYPE;
    }

    @Override
    protected Set<JDataType> defineFromDataTypes() {
      return Set.of(TypeRemoved.INSTANCE);
    }

    @Override
    protected Set<JDataType> defineToDataTypes() {
      return Set.of(TypeKept.INSTANCE);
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
    public boolean definePreventDuplicates() {
      return false;
    }

    @Override
    protected Set<JAttribute> defineAttributes() {
      return Set.of(AttrTstString.INSTANCE, AttrTstInteger.INSTANCE);
    }
  }

  @JModelPart("tst.PhysicalDeleteRelationshipRemoved")
  @Deprecated(forRemoval = true, since = "1767225600")
  public static final class RelRemoved extends JRelationship {
    public static final RelRemoved INSTANCE = new RelRemoved();

    @Override
    public JResolution defineResolution() {
      return JResolution.TYPE_TYPE;
    }

    @Override
    protected Set<JDataType> defineFromDataTypes() {
      return Set.of(TypeKept.INSTANCE);
    }

    @Override
    protected Set<JDataType> defineToDataTypes() {
      return Set.of(TypeKept.INSTANCE);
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
    public boolean definePreventDuplicates() {
      return false;
    }

    @Override
    protected Set<JAttribute> defineAttributes() {
      return Set.of(AttrTstString.INSTANCE, AttrTstInteger.INSTANCE);
    }
  }

  @JModelPart("tst.PhysicalDeleteRelationshipKept")
  public static final class RelKept extends JRelationship {
    public static final RelKept INSTANCE = new RelKept();

    @Override
    public JResolution defineResolution() {
      return JResolution.TYPE_TYPE;
    }

    @Override
    protected Set<JDataType> defineFromDataTypes() {
      return Set.of(TypeKept.INSTANCE);
    }

    @Override
    protected Set<JDataType> defineToDataTypes() {
      return Set.of(TypeKept.INSTANCE);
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
    public boolean definePreventDuplicates() {
      return false;
    }

    @Override
    protected Set<JAttribute> defineAttributes() {
      return Set.of(AttrTstString.INSTANCE, AttrTstInteger.INSTANCE);
    }
  }

  @JModelPart("tst.PhysicalDeleteAttributeRelationship")
  public static final class RelAttrHolder extends JRelationship {
    public static final RelAttrHolder INSTANCE = new RelAttrHolder();

    @Override
    public JResolution defineResolution() {
      return JResolution.TYPE_TYPE;
    }

    @Override
    protected Set<JDataType> defineFromDataTypes() {
      return Set.of(TypeAttrHolder.INSTANCE);
    }

    @Override
    protected Set<JDataType> defineToDataTypes() {
      return Set.of(TypeAttrHolder.INSTANCE);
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
    public boolean definePreventDuplicates() {
      return false;
    }

    @Override
    protected Set<JAttribute> defineAttributes() {
      return Set.of(
          AttrTstString.INSTANCE,
          AttrTstInteger.INSTANCE,
          AttrRemovedString.INSTANCE,
          AttrRemovedInteger.INSTANCE);
    }
  }

  private abstract static class BaseDependentRelationship extends JRelationship {

    @Override
    public Cardinality defineFromCardinality() {
      return Cardinality.MANY;
    }

    @Override
    public Cardinality defineToCardinality() {
      return Cardinality.MANY;
    }

    @Override
    public boolean definePreventDuplicates() {
      return false;
    }

    @Override
    protected Set<JAttribute> defineAttributes() {
      return Set.of(AttrTstString.INSTANCE, AttrTstInteger.INSTANCE);
    }
  }

  @JModelPart("tst.PhysicalDeleteTypeToConnection")
  public static final class RelTypeToConnection extends BaseDependentRelationship {
    public static final RelTypeToConnection INSTANCE = new RelTypeToConnection();

    @Override
    public JResolution defineResolution() {
      return JResolution.TYPE_REL;
    }

    @Override
    protected Set<JDataType> defineFromDataTypes() {
      return Set.of(TypeKept.INSTANCE);
    }

    @Override
    protected Set<JDataType> defineToDataTypes() {
      return Set.of(RelRemoved.INSTANCE, RelKept.INSTANCE);
    }
  }

  @JModelPart("tst.PhysicalDeleteConnectionToType")
  public static final class RelConnectionToType extends BaseDependentRelationship {
    public static final RelConnectionToType INSTANCE = new RelConnectionToType();

    @Override
    public JResolution defineResolution() {
      return JResolution.REL_TYPE;
    }

    @Override
    protected Set<JDataType> defineFromDataTypes() {
      return Set.of(RelTypeToConnection.INSTANCE);
    }

    @Override
    protected Set<JDataType> defineToDataTypes() {
      return Set.of(TypeKept.INSTANCE);
    }
  }

  @JModelPart("tst.PhysicalDeleteConnectionToConnection")
  public static final class RelConnectionToConnection extends BaseDependentRelationship {
    public static final RelConnectionToConnection INSTANCE = new RelConnectionToConnection();

    @Override
    public JResolution defineResolution() {
      return JResolution.REL_REL;
    }

    @Override
    protected Set<JDataType> defineFromDataTypes() {
      return Set.of(RelConnectionToType.INSTANCE);
    }

    @Override
    protected Set<JDataType> defineToDataTypes() {
      return Set.of(RelTypeToConnection.INSTANCE);
    }
  }

  @JModelPart("tst.PhysicalDeleteStringAttribute")
  @Deprecated(forRemoval = true, since = "1767225600")
  public static final class AttrRemovedString extends JAttribute {
    public static final AttrRemovedString INSTANCE = new AttrRemovedString();

    @Override
    protected JString defineDataTypeValue() {
      return new JString("default");
    }
  }

  @JModelPart("tst.PhysicalDeleteIntegerAttribute")
  @Deprecated(forRemoval = true, since = "1767225600")
  public static final class AttrRemovedInteger extends JAttribute {
    public static final AttrRemovedInteger INSTANCE = new AttrRemovedInteger();

    @Override
    protected JInteger defineDataTypeValue() {
      return new JInteger(0);
    }
  }

  @JModelPart("tst.PhysicalDeletePolicy")
  public static final class RemovalPolicy extends JPolicy {
    public static final RemovalPolicy INSTANCE = new RemovalPolicy();

    @Override
    protected Set<JType> defineTypes() {
      return Set.of(TypeRemoved.INSTANCE, TypeKept.INSTANCE, TypeAttrHolder.INSTANCE);
    }

    @Override
    protected List<JState> defineStates() {
      return List.of(StateNew.INSTANCE);
    }

    @Override
    protected List<String> defineReleaseSequence() {
      return JPolicy.RELEASE_SEQ_123;
    }

    @Override
    protected Set<JFileType> defineFileTypes() {
      return Set.of(FileTypeGeneric.INSTANCE);
    }

    @JModelPart("tst.PhysicalDeletePolicy$StateNew")
    public static final class StateNew extends JPolicy.JState {
      public static final StateNew INSTANCE = new StateNew();

      @Override
      protected Set<JRoleAccess> defineAccess() {
        return JPolicy.PUBLIC_READ_ACCESS;
      }
    }

    @JModelPart("tst.PhysicalDeletePolicy$StateRemoved")
    @Deprecated(forRemoval = true, since = "1767225600")
    public static final class StateRemoved extends JPolicy.JState {
      public static final StateRemoved INSTANCE = new StateRemoved();

      @Override
      protected Set<JRoleAccess> defineAccess() {
        return JPolicy.PUBLIC_READ_ACCESS;
      }
    }
  }
}
