package ru.ilecorp.jmp.schema.domain;

import java.util.UUID;

import ru.demo.jmp.commons.schema.attribute.AttrTIN;
import ru.demo.jmp.commons.schema.policy.PolicyCompany;
import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.ilecorp.jmp.core.admin.JAttributeValues;
import ru.ilecorp.jmp.core.annotation.JProvider;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.exception.JLocalizedError;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;

@JProvider
public class DomainCompany extends JDomainObject {
  public DomainCompany(UUID id) {
    super(id);
  }

  public DomainCompany() {
    super();
  }

  public void create(JContext ctx, String email, String tin, String title, String fullTitle)
      throws JLocalizedError {
    JAttributeValues attributeValues = new JAttributeValues();
    attributeValues.put(AttrTIN.INSTANCE, new JString(tin));
    attributeValues.put(AttrEmail.INSTANCE, new JString(email));

    changes().setAttributeValues(attributeValues);

    changes().setTitle(title);
    changes().setFullTitle(fullTitle);

    super.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);
  }

  public void create(JContext ctx) {
    super.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);
  }

}
