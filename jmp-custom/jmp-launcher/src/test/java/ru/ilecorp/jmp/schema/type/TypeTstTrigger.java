package ru.ilecorp.jmp.schema.type;

import java.time.Instant;
import java.util.Set;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JDomainObject.Changes;
import ru.ilecorp.jmp.core.domain.JSnapshotChanges;
import ru.ilecorp.jmp.core.domain.JUtil;
import ru.ilecorp.jmp.core.domain.SelectObjectBasics;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.policy.PolicyTstTrigger.StateNew;

@JModelPart
public class TypeTstTrigger extends JType {
  public final static TypeTstTrigger INSTANCE = new TypeTstTrigger();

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
  public void createCheck(JContext ctx, JSnapshotChanges changeSet, Changes changes) {
    changes
        .setCode(
            JUtil.formatInstant(
                changeSet.getAttributeValues().getRequiredTimestampValue(AttrTstTimestamp.INSTANCE),
                JUtil.FORMAT_FOR_CODE));
  }

  @Override
  public void modifyAction(JContext ctx, JSnapshotChanges changeSet) {
    JDomainObject object = new JDomainObject(changeSet.getId());

    object.changes()
        .setAttributeValue(AttrTstTimestamp.INSTANCE, Instant.now())
        .setTitle(ctx.getLFName());

    object.applyChanges(ctx);

    SelectObjectBasics basics = object.selectBasics(ctx);

    if (basics.getState().equals(StateNew.INSTANCE)) {
      object.promote(ctx);
    }

    if (changeSet.getBasics().containsKey(BasicFullTitle.INSTANCE)) {
      object.changes().setDescription(ctx.getLFName());
      object.applyChanges(ctx);
    }
  }

}
