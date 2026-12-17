package ru.ilecorp.jmp.schema.domain;

import java.time.Instant;

import ru.ilecorp.jmp.core.admin.JAttributeValues;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.exception.JLocalizedError;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.type.TypeTstFull;

public class DomainTstFull extends JDomainObject {

  public void create(JContext ctx, String string, long integer, double real, boolean bool, Instant ts) {
    JAttributeValues attributeValues = new JAttributeValues();
    attributeValues.put(AttrTstString.INSTANCE, string);
    attributeValues.put(AttrTstInteger.INSTANCE, integer);
    attributeValues.put(AttrTstReal.INSTANCE, real);
    attributeValues.put(AttrTstBoolean.INSTANCE, bool);
    attributeValues.put(AttrTstTimestamp.INSTANCE, ts);

    changes().setAttributeValues(attributeValues);

    create(ctx);
  }

  public void create(JContext ctx) throws JLocalizedError {
    super.create(ctx, TypeTstFull.INSTANCE, PolicyTstAll.INSTANCE);
  }
}
