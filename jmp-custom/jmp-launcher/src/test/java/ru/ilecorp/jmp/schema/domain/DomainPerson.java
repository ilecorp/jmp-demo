package ru.ilecorp.jmp.schema.domain;

import java.util.UUID;

import ru.demo.jmp.commons.schema.policy.PolicyPerson;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JAttributeValues;
import ru.ilecorp.jmp.core.annotation.JProvider;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.exception.JLocalizedError;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;

@JProvider
public class DomainPerson extends JDomainObject {
  public DomainPerson(UUID id) {
    super(id);
  }

  public DomainPerson() {
    super();
  }

  public void create(JContext ctx, String login, String firstName, String lastName, String email)
      throws JLocalizedError {
    JAttributeValues attributeValues = new JAttributeValues();
    attributeValues.put(AttrFirstName.INSTANCE, new JString(firstName));
    attributeValues.put(AttrLastName.INSTANCE, new JString(lastName));
    attributeValues.put(AttrEmail.INSTANCE, new JString(email));

    changes().setAttributeValues(attributeValues);

    changes().setCode(login);

    super.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);
  }

  public void create(JContext ctx) {
    super.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);
  }

}
