package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.exception.JBusinessError;
import ru.ilecorp.jmp.schema.domain.DomainCompany;
import ru.ilecorp.jmp.schema.domain.DomainPerson;

public class TestDomainIdExists extends TstBaseApp {

  @Test
  void oidExists() {
    JContext ctx = testContextService.createMigrationContext();

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        DomainPerson personPV = new DomainPerson();
        DomainCompany companyPV = new DomainCompany();

        personPV.create(ctx, UUID.randomUUID().toString(), "www", "eee", "rrr");

        companyPV.create(ctx, "qqq", "www", "eee", "rrr");

        new JDomainConnection(personPV.getId()).create(ctx, RelMember.INSTANCE, companyPV, personPV);
      });
    } catch (Exception ex) {
      JBusinessError error = assertInstanceOf(JBusinessError.class, ex);
      assertEquals("ru.ilecorp.jmp.core.error.domain.duplicate-id", error.getMessageKey());
    }
  }

  @Test
  void cidExists() {
    JContext ctx = testContextService.createMigrationContext();

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        DomainPerson personPV = new DomainPerson();
        DomainCompany companyPV = new DomainCompany();
        JDomainConnection connection = new JDomainConnection();

        personPV.create(ctx, UUID.randomUUID().toString(), "www", "eee", "rrr");
        companyPV.create(ctx, "qqq", "www", "eee", "rrr");

        connection.create(ctx, RelMember.INSTANCE, companyPV, personPV);

        new DomainPerson(connection.getId()).create(ctx, UUID.randomUUID().toString(), "www", "eee", "rrr");
      });
    } catch (Exception ex) {
      JBusinessError error = assertInstanceOf(JBusinessError.class, ex);
      assertEquals("ru.ilecorp.jmp.core.error.domain.duplicate-id", error.getMessageKey());
    }
  }
}
