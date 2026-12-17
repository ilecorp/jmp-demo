package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ru.demo.jmp.commons.schema.attribute.AttrPersonRole;
import ru.demo.jmp.commons.schema.policy.PolicyCompany;
import ru.demo.jmp.commons.schema.policy.PolicyPerson;
import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.relationship.RelProjectCompany;
import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSelectConnectionBasics;
import ru.ilecorp.jmp.core.exception.JConnectionConstraintViolationError;
import ru.ilecorp.jmp.core.exception.JDomainRecordNotFoundError;
import ru.ilecorp.jmp.core.exception.JRelationshipEndpointTypeError;
import ru.ilecorp.jmp.schema.relationship.RelTstMember2;
import ru.ilecorp.jmp.schema.relationship.RelTstMemberOne2Many;
import ru.ilecorp.jmp.schema.relationship.ReltstMemberOne2One;

public class TestConnectionChanges extends TstBaseApp {

  @Test
  @DisplayName("Проверяем JDomainConnection.applyChanges")
  public void create() {
    JContext ctx = testContextService.createMigrationContext();

    JDomainConnection connectionDO = new JDomainConnection();

    // проверяем что всё работает
    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject companyDO = new JDomainObject();
      companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

      JDomainObject personDO = new JDomainObject();
      personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

      connectionDO.changes().setAttributeValue(AttrPersonRole.INSTANCE, new JString("PM"));
      connectionDO.create(ctx, RelMember.INSTANCE, companyDO, personDO);

      JSelectConnectionBasics basics = connectionDO.selectBasics(ctx);

      assertEquals(RelMember.INSTANCE, basics.getRelationship());
      assertEquals("PM",
          ((JString) connectionDO.selectAttributeValues(ctx).get(AttrPersonRole.INSTANCE)).getValue());
    });

    // проверяем наличие ошибки про отсутствующий fromId
    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject personDO = new JDomainObject();
        personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

        new JDomainConnection()
            .create(ctx, RelMember.INSTANCE,
                new JDomainObject(UUID.fromString("bb32b486-1dc9-4328-af01-dcb7317c4f3f")), personDO);
      });
    } catch (JDomainRecordNotFoundError ex) {
      assertEquals(JDomainRecordNotFoundError.class, ex.getClass());
    }

    // проверяем наличие ошибки про отсутствующий toId
    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject companyDO = new JDomainObject();
        companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

        new JDomainConnection()
            .create(ctx, RelMember.INSTANCE, companyDO,
                new JDomainObject(UUID.fromString("bb32b486-1dc9-4328-af01-dcb7317c4f3f")));
      });
    } catch (JDomainRecordNotFoundError ex) {
      assertEquals(JDomainRecordNotFoundError.class, ex.getClass());
    }

    // проверяем наличие ошибки про несоответствиие fromId и toId новому rel
    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        connectionDO.changes().setRelationship(RelProjectCompany.INSTANCE);
        connectionDO.applyChanges(ctx);
      });
    } catch (JRelationshipEndpointTypeError ex) {
      assertEquals(JRelationshipEndpointTypeError.class, ex.getClass());
    }

    connectionDO.clearChanges();

    // проверяем успешное обновление rel
    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      connectionDO.changes().setRelationship(RelTstMember2.INSTANCE);
      connectionDO.changes().setAttributeValue(AttrPersonRole.INSTANCE, new JString("PM2"));
      connectionDO.applyChanges(ctx);

      JSelectConnectionBasics basics = connectionDO.selectBasics(ctx);

      assertEquals(RelTstMember2.INSTANCE, basics.getRelationship());
      assertEquals("PM2",
          ((JString) connectionDO.selectAttributeValues(ctx).get(AttrPersonRole.INSTANCE)).getValue());
    });

    connectionDO.clearChanges();
  }

  @Test
  @DisplayName("проверяем успешное обновление fromId и toId")
  public void changeFromToId() {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject companyDO = new JDomainObject();
      companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

      JDomainObject personDO = new JDomainObject();
      personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

      JDomainConnection connectionDO = new JDomainConnection();

      connectionDO.changes().setAttributeValue(AttrPersonRole.INSTANCE, new JString("PM"));
      connectionDO.create(ctx, RelMember.INSTANCE, companyDO, personDO);

      JDomainObject companyDO2 = new JDomainObject();
      companyDO2.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

      JDomainObject personDO2 = new JDomainObject();
      personDO2.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

      connectionDO.changes().setFromDomain(companyDO2);
      connectionDO.changes().setToDomain(personDO2);

      connectionDO.applyChanges(ctx);

      JSelectConnectionBasics jsl = connectionDO.selectBasics(ctx);

      assertEquals(companyDO2.getId(), jsl.getFrom().getId());
      assertEquals(personDO2.getId(), jsl.getTo().getId());
    });
  }

  @Test
  @DisplayName("проверяем ошибку violation")
  public void violationMany2One() {
    JContext ctx = testContextService.createMigrationContext();

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject companyDO = new JDomainObject();
        companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

        JDomainObject personDO = new JDomainObject();
        personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

        JDomainConnection connectionDO = new JDomainConnection();
        connectionDO.changes().setAttributeValue(AttrPersonRole.INSTANCE, new JString("PM"));
        connectionDO.create(ctx, RelMember.INSTANCE, companyDO, personDO);

        JDomainObject companyDO2 = new JDomainObject();
        companyDO2.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

        new JDomainConnection().create(ctx, RelMember.INSTANCE, companyDO2, personDO);
      });
    } catch (JConnectionConstraintViolationError ex) {
      assertEquals(JConnectionConstraintViolationError.class, ex.getClass());
    }
  }

  @Test
  @DisplayName("проверяем ошибку violation")
  public void violationOne2One() {
    JContext ctx = testContextService.createMigrationContext();

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject companyDO = new JDomainObject();
        companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

        JDomainObject personDO = new JDomainObject();
        personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

        new JDomainConnection().create(ctx, ReltstMemberOne2One.INSTANCE, companyDO, personDO);
        new JDomainConnection().create(ctx, ReltstMemberOne2One.INSTANCE, companyDO, personDO);
      });
    } catch (JConnectionConstraintViolationError ex) {
      assertEquals(JConnectionConstraintViolationError.class, ex.getClass());
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject companyDO = new JDomainObject();
        companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

        JDomainObject personDO = new JDomainObject();
        personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

        new JDomainConnection().create(ctx, ReltstMemberOne2One.INSTANCE, companyDO, personDO);

        JDomainObject companyDO2 = new JDomainObject();
        companyDO2.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

        new JDomainConnection().create(ctx, ReltstMemberOne2One.INSTANCE, companyDO2, personDO);
      });
    } catch (JConnectionConstraintViolationError ex) {
      assertEquals(JConnectionConstraintViolationError.class, ex.getClass());
    }

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject companyDO = new JDomainObject();
        companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

        JDomainObject personDO = new JDomainObject();
        personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

        new JDomainConnection().create(ctx, ReltstMemberOne2One.INSTANCE, companyDO, personDO);

        JDomainObject personDO2 = new JDomainObject();
        personDO2.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

        new JDomainConnection().create(ctx, ReltstMemberOne2One.INSTANCE, companyDO, personDO2);
      });
    } catch (JConnectionConstraintViolationError ex) {
      assertEquals(JConnectionConstraintViolationError.class, ex.getClass());
    }
  }

  @Test
  @DisplayName("проверяем ошибку violation")
  public void violationOne2Many() {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject companyDO = new JDomainObject();
      companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);
      JDomainObject companyDO2 = new JDomainObject();
      companyDO2.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

      JDomainObject personDO = new JDomainObject();
      personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

      new JDomainConnection().create(ctx, RelTstMemberOne2Many.INSTANCE, companyDO, personDO);
      new JDomainConnection().create(ctx, RelTstMemberOne2Many.INSTANCE, companyDO2, personDO);
    });

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject companyDO = new JDomainObject();
        companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

        JDomainObject personDO = new JDomainObject();
        personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);
        JDomainObject personDO2 = new JDomainObject();
        personDO2.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

        new JDomainConnection().create(ctx, RelTstMemberOne2Many.INSTANCE, companyDO, personDO);
        new JDomainConnection().create(ctx, RelTstMemberOne2Many.INSTANCE, companyDO, personDO2);
      });
    } catch (JConnectionConstraintViolationError ex) {
      assertEquals(JConnectionConstraintViolationError.class, ex.getClass());
    }
  }

}
