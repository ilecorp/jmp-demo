package ru.ilecorp.jmp.schema.domain;

import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JBoolean;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

public final class DomainTstUi extends JDomainObject {
  public static final String CODE_PREFIX = "UI-TST-";
  public static final String CODE_PREFIX_UPPER_BOUND = CODE_PREFIX + "\uFFFF";

  public void create(JContext ctx, int index) {
    changes().setCode(CODE_PREFIX + index);
    changes().setTitle("UI test object " + index);
    changes().setAttributeValue(AttrTstString.INSTANCE, new JString("Value " + index));
    changes().setAttributeValue(AttrTstInteger.INSTANCE, new JInteger(index == 1 ? 0 : index));
    changes().setAttributeValue(AttrTstBoolean.INSTANCE, new JBoolean(index % 2 == 0));

    create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);
  }
}
