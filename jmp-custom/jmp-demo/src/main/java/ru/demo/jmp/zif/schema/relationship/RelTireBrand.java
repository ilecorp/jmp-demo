package ru.demo.jmp.zif.schema.relationship;

import java.util.Set;

import ru.demo.jmp.zif.schema.type.TypeTire;
import ru.demo.jmp.zif.schema.type.TypeTireBrand;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDataType;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JResolution;

@JModelPart
public class RelTireBrand extends JRelationship {
  public final static RelTireBrand INSTANCE = new RelTireBrand();

  @Override
  public JResolution defineResolution() {
    return JResolution.TYPE_TYPE;
  }

  @Override
  protected Set<JDataType> defineFromDataTypes() {
    return Set.of(TypeTire.INSTANCE);
  }

  @Override
  protected Set<JDataType> defineToDataTypes() {
    return Set.of(TypeTireBrand.INSTANCE);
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
  public boolean definePreventDuplicates() {
    return true;
  }

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  @Override
  public String getDescription() {
    return "Шина-Бренд";
  }
}
