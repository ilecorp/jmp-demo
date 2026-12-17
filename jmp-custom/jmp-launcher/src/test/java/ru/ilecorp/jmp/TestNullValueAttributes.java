package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertTrue;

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
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.type.TypeTstFull;

public class TestNullValueAttributes extends TstBaseApp {
  @Test
  void test() {
    JContext ctx = testContextService.createMigrationContext();

    JDomainObject domainObject = new JDomainObject();

    domainObject.create(ctx, TypeTstFull.INSTANCE, PolicyTstAll.INSTANCE);

    JAttributeValues attributeValuesDefault = domainObject.selectAttributeValues(ctx);
    assertTrue(attributeValuesDefault.getRequiredInteger(AttrTstInteger.INSTANCE).getValue()
        .equals(((JInteger) AttrTstInteger.INSTANCE.getDataTypeValue()).getValue()));
    assertTrue(attributeValuesDefault.getRequiredString(AttrTstString.INSTANCE).getValue()
        .equals(((JString) AttrTstString.INSTANCE.getDataTypeValue()).getValue()));
    assertTrue(attributeValuesDefault.getRequiredReal(AttrTstReal.INSTANCE).getValue()
        .equals(((JReal) AttrTstReal.INSTANCE.getDataTypeValue()).getValue()));
    assertTrue(attributeValuesDefault.getRequiredTimestamp(AttrTstTimestamp.INSTANCE).getValue()
        .equals(((JTimeStamp) AttrTstTimestamp.INSTANCE.getDataTypeValue()).getValue()));
    assertTrue(attributeValuesDefault.getRequiredBoolean(AttrTstBoolean.INSTANCE)
        .getValue() == (((JBoolean) AttrTstBoolean.INSTANCE.getDataTypeValue()).getValue()));

    domainObject.changes().setAttributeValue(AttrTstInteger.INSTANCE, (Long) null);
    domainObject.changes().setAttributeValue(AttrTstReal.INSTANCE, (Double) null);
    domainObject.changes().setAttributeValue(AttrTstTimestamp.INSTANCE, (Instant) null);
    domainObject.changes().setAttributeValue(AttrTstString.INSTANCE, (String) null);
    domainObject.changes().setAttributeValue(AttrTstBoolean.INSTANCE, new JBoolean(null));

    domainObject.applyChanges(ctx);

    JAttributeValues attributeValues = domainObject.selectAttributeValues(ctx);

    assertTrue(attributeValues.getRequiredInteger(AttrTstInteger.INSTANCE).getValue() == null);
    assertTrue(attributeValues.getRequiredReal(AttrTstReal.INSTANCE).getValue() == null);
    assertTrue(attributeValues.getRequiredTimestamp(AttrTstTimestamp.INSTANCE).getValue() == null);
    assertTrue(attributeValues.getRequiredString(AttrTstString.INSTANCE).getValue() == null);
    assertTrue(attributeValues.getRequiredBoolean(AttrTstBoolean.INSTANCE).getValue() == false);

  }
}
