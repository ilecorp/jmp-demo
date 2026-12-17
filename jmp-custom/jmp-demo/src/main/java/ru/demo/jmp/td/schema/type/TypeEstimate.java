package ru.demo.jmp.td.schema.type;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JSnapshotChanges;

@JModelPart
public class TypeEstimate extends TypeDocuments {
  public final static TypeEstimate INSTANCE = new TypeEstimate();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  @Override
  public void checkinAction(JContext ctx, JSnapshotChanges changeSet) {
    super.checkinAction(ctx, changeSet);
  }

  @Override
  protected Set<JAttribute> defineResetOnRelease() {
    return super.defineResetOnRelease();
  }
}
