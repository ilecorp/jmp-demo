package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Instant;

import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.admin.JAttributeValues;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JBoolean;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JReal;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JTimeStamp;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.SelectObjectBasics;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.policy.PolicyTstRelease;
import ru.ilecorp.jmp.schema.type.TypeTstRelease;

public class TestObjectCopy extends TstBaseApp {

  @Test
  public void copy() {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject object = new JDomainObject();

      object.changes().setDescription("description");
      object.changes().setTitle("title");

      object.changes()
          .setAttributeValue(AttrTstString.INSTANCE, new JString("eee"))
          .setAttributeValue(AttrTstReal.INSTANCE, new JReal(444.444))
          .setAttributeValue(AttrTstBoolean.INSTANCE, new JBoolean(true))
          .setAttributeValue(AttrTstTimestamp.INSTANCE, new JTimeStamp(Instant.now()))
          .setAttributeValue(AttrTstInteger.INSTANCE, new JInteger(555));

      object.create(ctx, TypeTstRelease.INSTANCE, PolicyTstRelease.INSTANCE);

      SelectObjectBasics basics = object.selectBasics(ctx);

      assertEquals(0, basics.getReleaseOrder());
      assertEquals("1", basics.getRelease());
      assertEquals(true, basics.getReleaseLast());

      JDomainObject newObject = object.copy(ctx);

      basics = object.selectBasics(ctx);
      SelectObjectBasics basicsNew = newObject.selectBasics(ctx);

      assertEquals(0, basics.getReleaseOrder());
      assertEquals("1", basics.getRelease());
      assertEquals(true, basics.getReleaseLast());

      assertEquals(0, basicsNew.getReleaseOrder());
      assertEquals("1", basicsNew.getRelease());
      assertEquals(true, basicsNew.getReleaseLast());

      assertEquals(basicsNew.getModified(), basicsNew.getOriginated());

      JAttributeValues attributeValues = object.selectAttributeValues(ctx);
      JAttributeValues attributeValuesNew = newObject.selectAttributeValues(ctx);

      assertEquals(((JString) AttrTstString.INSTANCE.getDataTypeValue()).getValue(),
          ((JString) attributeValuesNew.get(AttrTstString.INSTANCE)).getValue());
      assertEquals(((JInteger) AttrTstInteger.INSTANCE.getDataTypeValue()).getValue(),
          ((JInteger) attributeValuesNew.get(AttrTstInteger.INSTANCE)).getValue());

      assertEquals(((JReal) attributeValues.get(AttrTstReal.INSTANCE)).getValue(),
          ((JReal) attributeValuesNew.get(AttrTstReal.INSTANCE)).getValue());
      assertEquals(((JBoolean) attributeValues.get(AttrTstBoolean.INSTANCE)).getValue(),
          ((JBoolean) attributeValuesNew.get(AttrTstBoolean.INSTANCE)).getValue());
      assertEquals(((JTimeStamp) attributeValues.get(AttrTstTimestamp.INSTANCE)).getValue(),
          ((JTimeStamp) attributeValuesNew.get(AttrTstTimestamp.INSTANCE)).getValue());

      object.delete(ctx);

      newObject.delete(ctx);

    });
  }
}
