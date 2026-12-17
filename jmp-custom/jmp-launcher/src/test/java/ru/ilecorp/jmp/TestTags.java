package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ru.demo.jmp.commons.schema.attribute.AttrPersonRole;
import ru.demo.jmp.commons.schema.policy.PolicyCompany;
import ru.demo.jmp.commons.schema.policy.PolicyPerson;
import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JDomainTags;
import ru.ilecorp.jmp.core.admin.JQ;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryConnection;
import ru.ilecorp.jmp.core.domain.JQueryConnectionResult;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.domain.JSearch;
import ru.ilecorp.jmp.core.exception.JLocalizedError;
import ru.ilecorp.jmp.core.schema.basic.BasicTags;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.select.SelectTagTest;
import ru.ilecorp.jmp.schema.select.SelectTagTestFull;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

public class TestTags extends TstBaseApp {

  @Test
  @DisplayName("Проверяем Tags для Object")
  void testTagForObject() throws JLocalizedError {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject jDO = new JDomainObject();
      jDO.changes().setTags(JDomainTags.of("test1", "test2", "test3"));
      jDO.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);

      assertEquals(3, jDO.selectTags(ctx).size());

      JDomainObject jDOfromId = new JDomainObject(jDO.getId());
      assertEquals(3, jDOfromId.selectTags(ctx).size());

      jDOfromId.changes()
          .setDescription("testTags")
          .setTags(JDomainTags.of("test4", "test5"));
      jDOfromId.applyChanges(ctx);
      assertEquals(5, jDOfromId.selectTags(ctx).size());

      jDOfromId.addTags(ctx, JDomainTags.of("test4", "test6"));
      assertEquals(6, jDOfromId.selectTags(ctx).size());

      jDOfromId.removeTags(ctx, JDomainTags.of("test4", "test6", "test7"));
      assertEquals(4, jDOfromId.selectTags(ctx).size());

      jDOfromId.setTags(ctx, JDomainTags.of("test2", "test3"));
      assertEquals(2, jDOfromId.selectTags(ctx).size());

      JDomainObject newObject = jDOfromId.copy(ctx);

      assertEquals(2, newObject.selectTags(ctx).size());

      jDOfromId.clearTags(ctx);
      assertEquals(jDOfromId.selectTags(ctx).size(), 0);

      newObject.deleteForce(ctx);
      jDO.deleteForce(ctx);
    });
  }

  @Test
  @DisplayName("Проверяем Tags для Connection")
  void testTagForConnection() throws JLocalizedError {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainConnection jDC = new JDomainConnection();
      JDomainObject companyDO = new JDomainObject();
      companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);
      JDomainObject personDO = new JDomainObject();
      personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);
      jDC.changes().setTags(JDomainTags.of("test1", "test2", "test3"));
      jDC.create(ctx, RelMember.INSTANCE, companyDO, personDO);

      assertEquals(3, jDC.selectTags(ctx).size());

      JDomainConnection jDCfromId = new JDomainConnection(jDC.getId());
      assertEquals(3, jDCfromId.selectTags(ctx).size());

      jDCfromId.changes()
          .setAttributeValue(AttrPersonRole.INSTANCE, new JString("PM"))
          .setTags(JDomainTags.of("test4", "test5"));
      jDCfromId.applyChanges(ctx);
      assertEquals(5, jDCfromId.selectTags(ctx).size());

      jDCfromId.addTags(ctx, JDomainTags.of("test4", "test6"));
      assertEquals(6, jDCfromId.selectTags(ctx).size());

      jDCfromId.removeTags(ctx, JDomainTags.of("test4", "test6", "test7"));
      assertEquals(4, jDCfromId.selectTags(ctx).size());

      jDCfromId.setTags(ctx, JDomainTags.of("test2", "test3"));
      assertEquals(2, jDCfromId.selectTags(ctx).size());

      jDCfromId.clearTags(ctx);
      assertEquals(0, jDCfromId.selectTags(ctx).size());

      jDC.deleteForce(ctx);
      companyDO.deleteForce(ctx);
      personDO.deleteForce(ctx);
    });
  }

  @Test
  @DisplayName("Проверяем Query Tags для Object")
  void testQueryTagForObject() throws JLocalizedError {
    JContext ctx = testContextService.createMigrationContext();
    String title = UUID.randomUUID().toString();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject object = new JDomainObject();
      object.changes()
          .setTitle(title)
          .setTags(JDomainTags.of("test1", "test2", "test3"));
      object.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);

      JQueryObjectResult results = JDomainObject.query(
          ctx,
          JQueryObject.builder(Set.of(TypeTstAllNew.INSTANCE), false)
              .setWhere(JSearch.builder()
                  .and(BasicTitle.INSTANCE, JQ.EQ, title)
                  .andIn(BasicTags.INSTANCE, Set.of("test1"))
                  .build())
              .build());

      assertEquals(1, results.getTotal());

      object.deleteForce(ctx);
    });
  }

  @Test
  @DisplayName("Проверяем Select Tags для Object")
  void testSelectTagForObject() throws JLocalizedError {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject object = new JDomainObject();
      object.changes().setTags(JDomainTags.of("test1", "test2", "test3"));
      object.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);

      SelectTagTest jslTagTest = object.select(ctx, SelectTagTest.class);
      assertEquals(3, jslTagTest.getTags().size());
      assertEquals(Set.of("test1", "test2", "test3"), jslTagTest.getTags());

      object.deleteForce(ctx);
    });
  }

  @Test
  @DisplayName("Проверяем Query Tags для Connection")
  void testQueryTagForConnection() throws JLocalizedError {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {

      JDomainObject companyDO = new JDomainObject();
      companyDO.changes().setTags(JDomainTags.of("test1", "test2", "test3"));
      companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

      JDomainObject personDO = new JDomainObject();
      personDO.changes().setTags(JDomainTags.of("test4", "test5", "test6"));
      personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

      JDomainConnection jDC = new JDomainConnection();
      jDC.changes().setTags(JDomainTags.of("test7", "test8", "test9"));
      jDC.create(ctx, RelMember.INSTANCE, companyDO, personDO);

      JQueryConnectionResult results = JDomainConnection.query(
          ctx,
          JQueryConnection.builder(Set.of(RelMember.INSTANCE))
              .setWhere(JSearch.builder()
                  .andIn(BasicTags.INSTANCE, Set.of("test9"))
                  .build())
              .build());
      assertEquals(1, results.getTotal());

      jDC.deleteForce(ctx);
      companyDO.deleteForce(ctx);
      personDO.deleteForce(ctx);
    });
  }

  @Test
  @DisplayName("Проверяем Select Tags для Connection")
  void testSelectTagForConnection() throws JLocalizedError {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {

      JDomainObject companyDO = new JDomainObject();
      companyDO.changes().setTags(JDomainTags.of("test1", "test2", "test3"));
      companyDO.create(ctx, TypeCompany.INSTANCE, PolicyCompany.INSTANCE);

      JDomainObject personDO = new JDomainObject();
      personDO.changes().setTags(JDomainTags.of("test4", "test5", "test6"));
      personDO.create(ctx, TypePerson.INSTANCE, PolicyPerson.INSTANCE);

      JDomainConnection jDC = new JDomainConnection();
      jDC.changes().setTags(JDomainTags.of("test7", "test8", "test9"));
      jDC.create(ctx, RelMember.INSTANCE, companyDO, personDO);

      SelectTagTestFull jslTagTestFull = personDO.select(ctx, SelectTagTestFull.class);
      assertEquals(3, jslTagTestFull.getTags().size());
      assertEquals(Set.of("test4", "test5", "test6"), jslTagTestFull.getTags());
      assertEquals(1, jslTagTestFull.getMembers().size());
      assertEquals(3, jslTagTestFull.getMembers().get(0).getTags().size());
      assertEquals(Set.of("test7", "test8", "test9"), jslTagTestFull.getMembers().get(0).getTags());
      assertEquals(3, jslTagTestFull.getMembers().get(0).getRelated().getTags().size());
      assertEquals(Set.of("test1", "test2", "test3"), jslTagTestFull.getMembers().get(0).getRelated().getTags());

      jDC.deleteForce(ctx);
      companyDO.deleteForce(ctx);
      personDO.deleteForce(ctx);
    });
  }
}