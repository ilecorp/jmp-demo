package ru.demo.jmp.commons.schema.migration;

import java.util.UUID;

import ru.demo.jmp.commons.schema.policy.PolicyPerson;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.IJMigration;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;

public class Migrate_1768316403_Test implements IJMigration {

  @Override
  public void migrate(JContext ctx) {
    /**
    JDomainObject object = new JDomainObject();
    object.changes().setCode(UUID.randomUUID().toString());
    object.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);
    */
  }

}
