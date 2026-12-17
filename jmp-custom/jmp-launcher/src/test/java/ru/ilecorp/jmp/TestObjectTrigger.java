package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;

import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JBoolean;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JReal;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JTimeStamp;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JUtil;
import ru.ilecorp.jmp.core.domain.SelectObjectBasics;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.policy.PolicyTstTrigger;
import ru.ilecorp.jmp.schema.type.TypeTstTrigger;

public class TestObjectTrigger extends TstBaseApp {

  @Test
  void test() {
    JContext ctx = testContextService.createMigrationContext();

    Instant now = Instant.now();

    ctx.services().getTxUpdate().executeWithoutResult(trans -> {
      JDomainObject object = new JDomainObject();

      object.changes().setTitle("title");

      object.changes()
          .setAttributeValue(AttrTstString.INSTANCE, new JString("eee"))
          .setAttributeValue(AttrTstReal.INSTANCE, new JReal(444.444))
          .setAttributeValue(AttrTstBoolean.INSTANCE, new JBoolean(true))
          .setAttributeValue(AttrTstTimestamp.INSTANCE, new JTimeStamp(now))
          .setAttributeValue(AttrTstInteger.INSTANCE, new JInteger(555));

      object.create(ctx, TypeTstTrigger.INSTANCE, PolicyTstTrigger.INSTANCE);

      object.changes().setAttributeValue(AttrTstString.INSTANCE, new JString("yyy"));
      object.applyChanges(ctx);

      SelectObjectBasics basics = object.selectBasics(ctx);

      assertEquals(ctx.getLFName(), basics.getTitle());// modifyAction
      assertEquals(ctx.getLFName(), basics.getFullTitle());// promoteAction
      assertEquals(null, basics.getDescription());// promoteAction -> modifyAction skip

      assertTrue(
          now.isBefore(
              object.selectAttributeValues(ctx).getRequiredTimestamp(AttrTstTimestamp.INSTANCE).getValue()));

      object.promote(ctx);

      basics = object.selectBasics(ctx);

      assertEquals(ctx.getLogin(), basics.getFullTitle());// promoteAction

      assertEquals(JUtil.formatInstant(now, JUtil.FORMAT_FOR_CODE), basics.getCode());
    });
  }
}
