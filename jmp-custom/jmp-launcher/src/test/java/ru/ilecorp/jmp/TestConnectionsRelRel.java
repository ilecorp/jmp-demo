package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;

import org.junit.jupiter.api.Test;

import ru.demo.jmp.commons.schema.policy.PolicyCompany;
import ru.demo.jmp.commons.schema.policy.PolicyPerson;
import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.schema.relationship.RelTstMember2Member;
import ru.ilecorp.jmp.schema.relationship.RelTstMember2Person;

public class TestConnectionsRelRel extends TstBaseApp {

  @Test
  public void createConnections() {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject person1 = new JDomainObject();
      person1.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

      JDomainObject person2 = new JDomainObject();
      person2.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

      JDomainObject person3 = new JDomainObject();
      person3.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

      JDomainObject company = new JDomainObject();
      company.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

      JDomainConnection connection1 = new JDomainConnection();
      connection1.create(ctx, RelMember.INSTANCE, company, person1);
      JDomainConnection connection2 = new JDomainConnection();
      connection2.create(ctx, RelMember.INSTANCE, company, person2);
      JDomainConnection connection3 = new JDomainConnection();
      connection3.create(ctx, RelMember.INSTANCE, company, person3);

      assertEquals(3,
          company.selectToConnections(ctx, Set.of(TypePerson.INSTANCE), Set.of(RelMember.INSTANCE), 0).size());

      assertEquals(0,
          person1.selectToConnections(ctx, Set.of(TypeCompany.INSTANCE), Set.of(RelMember.INSTANCE), 0).size());
      assertEquals(1,
          person1.selectFromConnections(ctx, Set.of(TypeCompany.INSTANCE), Set.of(RelMember.INSTANCE), 0).size());

      JDomainConnection connection4 = new JDomainConnection();
      connection4.create(ctx, RelTstMember2Member.INSTANCE, connection1, connection2);
      JDomainConnection connection5 = new JDomainConnection();
      connection5.create(ctx, RelTstMember2Member.INSTANCE, connection1, connection2);

      assertEquals(0, connection1
          .selectFromConnections(ctx, Set.of(RelMember.INSTANCE), Set.of(RelTstMember2Member.INSTANCE), 0).size());
      assertEquals(2, connection1
          .selectToConnections(ctx, Set.of(RelMember.INSTANCE), Set.of(RelTstMember2Member.INSTANCE), 0).size());

      new JDomainConnection().create(ctx, RelTstMember2Person.INSTANCE, connection1, person3);

      assertEquals(1, connection1
          .selectToConnections(ctx, Set.of(TypePerson.INSTANCE), Set.of(RelTstMember2Person.INSTANCE), 0).size());
      assertEquals(1, person3
          .selectFromConnections(ctx, Set.of(RelMember.INSTANCE), Set.of(RelTstMember2Person.INSTANCE), 0).size());
    });

  }
}
