package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.demo.jmp.commons.schema.attribute.AttrPersonRole;
import ru.demo.jmp.commons.schema.attribute.AttrSAPID;
import ru.demo.jmp.commons.schema.policy.PolicyProject;
import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.relationship.RelProjectCompany;
import ru.demo.jmp.commons.schema.select.SelectPerson;
import ru.demo.jmp.commons.schema.select.SelectPersonFull;
import ru.demo.jmp.commons.schema.select.SelectPersonFull.SelectMember;
import ru.demo.jmp.commons.schema.select.SelectPersonFull.SelectProjectCompany;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.demo.jmp.commons.schema.type.TypeProject;
import ru.ilecorp.jmp.core.admin.JDirection;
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
import ru.ilecorp.jmp.core.domain.JRelationshipIdSelect;
import ru.ilecorp.jmp.core.domain.JSearch;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.basic.BasicTags;
import ru.ilecorp.jmp.schema.domain.DomainCompany;
import ru.ilecorp.jmp.schema.domain.DomainPerson;
import ru.ilecorp.jmp.schema.policy.PolicyTstReference;
import ru.ilecorp.jmp.schema.relationship.RelTstReference;
import ru.ilecorp.jmp.schema.select.SelectPersonExpand;
import ru.ilecorp.jmp.schema.type.TypeTstReference;

public class TestConnection extends TstBaseApp {

  private static final int PROJECT_COUNT = 5;
  private static final int PERSON_COUNT = 5;

  private static final int PERSON_TOTAL = PERSON_COUNT * PROJECT_COUNT;
  private static final int PERSON_DESIGNER_TOTAL = PERSON_TOTAL - 5;

  private final String testTag = UUID.randomUUID().toString();
  private final JDomainTags tags = JDomainTags.of(testTag);

  @Test
  void createConnection() {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      UUID companyId = massCreate(ctx);
      check1(ctx);
      check2(ctx);

      checkExpandPerson(ctx);
      checkSearchPersonByCompanyId(ctx, companyId);

      checkSearchConnections(ctx);
    });
  }

  void check1(JContext ctx) {
    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypePerson.INSTANCE), false)
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .build())
            .setMapper(SelectPerson.class)
            .build());

    while (queryResultAll.nextPage(ctx)) {
      for (JSelectObject object : queryResultAll.getObjects()) {
        SelectPerson personSL = (SelectPerson) object;

        assertEquals("Test Inc", personSL.getCompany().getFullTitle());
        assertEquals("test@mail.ru", personSL.getCompany().getEmail());

        assertEquals("SAP_TEST_STRING", personSL.getCompany().getProject().getSapId());
      }
    }
  }

  void check2(JContext ctx) {
    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypePerson.INSTANCE), false)
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .build())
            .setMapper(SelectPersonFull.class)
            .build());

    while (queryResultAll.nextPage(ctx)) {
      for (JSelectObject object : queryResultAll.getObjects()) {
        SelectPersonFull personSL = (SelectPersonFull) object;

        for (SelectMember member : personSL.getMembers()) {
          assertTrue("DESIGNER".equalsIgnoreCase(member.getRole()) || "PM".equalsIgnoreCase(member.getRole()));

          assertEquals("Test Inc", member.getRelated().getFullTitle());
          assertEquals("test@mail.ru", member.getRelated().getEmail());

          for (SelectProjectCompany project : member.getRelated().getProjects()) {
            assertEquals("SAP_TEST_STRING", project.getRelated().getSapId());
          }
        }
      }
    }
  }

  void checkExpandPerson(JContext ctx) {
    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypePerson.INSTANCE), false)
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .build())
            .build());

    while (queryResultAll.nextPage(ctx)) {
      for (JSelectObject object : queryResultAll.getObjects()) {
        JDomainObject domainObject = new JDomainObject(object.getId());
        SelectPersonExpand expandedObject = domainObject.expandWithRoot(
            ctx,
            Set.of(RelMember.INSTANCE, RelProjectCompany.INSTANCE),
            Set.of(),
            JDirection.FROM,
            0,
            SelectPersonExpand.class,
            null, null,
            0);

        assertEquals("rrr", expandedObject.getEmail());
        assertEquals("refTitle", expandedObject.getRefs().get(0).getRelated().getTitle());

        for (SelectPersonExpand.Child connection1 : expandedObject.getConnections()) {
          SelectPersonExpand level1 = connection1.getRelated();
          assertEquals("test@mail.ru", level1.getEmail());
          assertEquals("refTitle", level1.getRefs().get(0).getRelated().getTitle());

          for (SelectPersonExpand.Child connection2 : level1.getConnections()) {
            SelectPersonExpand level2 = connection2.getRelated();
            assertEquals("SAP_TEST_STRING", level2.getSapId());
            assertEquals("refTitle", level2.getRefs().get(0).getRelated().getTitle());
          }
        }

      }
    }
  }

  void checkSearchPersonByCompanyId(JContext ctx, UUID companyId) {
    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypePerson.INSTANCE), false)
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .and(AttrFirstName.INSTANCE, JQ.EQ, "www")
                .and(new JRelationshipIdSelect(JDirection.FROM, RelMember.INSTANCE), JQ.EQ, companyId)
                .build())
            .build());

    assertEquals(PERSON_COUNT, queryResultAll.getFirstPage().size());
  }

  void checkSearchConnections(JContext ctx) {
    JQueryConnectionResult queryResultAll = JDomainConnection.query(
        ctx,
        JQueryConnection.builder(Set.of(RelMember.INSTANCE))
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .and(AttrPersonRole.INSTANCE, JQ.EQ, "DESIGNER")
                .build())
            .build());

    assertEquals(PERSON_DESIGNER_TOTAL, queryResultAll.getFirstPage().size());

    JQueryConnectionResult queryResultAll2 = JDomainConnection.query(
        ctx,
        JQueryConnection.builder(Set.of(RelMember.INSTANCE))
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .and(AttrPersonRole.INSTANCE, JQ.EQ, "PM")
                .build())
            .build());

    assertEquals(PERSON_COUNT, queryResultAll2.getFirstPage().size());
  }

  UUID massCreate(JContext ctx) {
    JDomainObject ref = new JDomainObject();
    ref.changes().setTitle("refTitle");
    ref.changes().setTags(tags);
    ref.create(ctx, TypeTstReference.INSTANCE, PolicyTstReference.INSTANCE);

    UUID companyId = null;
    for (int i = 0; i < PROJECT_COUNT; i++) {
      JDomainObject projectDO = createProject(ctx, ref);
      JDomainObject companyDO = createCompany(ctx, projectDO, ref);

      createPersons(ctx, companyDO, ref);

      companyId = companyDO.getId();
    }

    return companyId;
  }

  JDomainObject createProject(JContext ctx, JDomainObject refDO) {
    JDomainObject projectDO = new JDomainObject();
    projectDO.changes().setAttributeValue(AttrSAPID.INSTANCE, new JString("SAP_TEST_STRING"));
    projectDO.changes().setTags(tags);
    projectDO.create(ctx, TypeProject.INSTANCE, PolicyProject.INSTANCE);

    JDomainConnection projectRef = new JDomainConnection();
    projectRef.changes().setTags(tags);
    projectRef.create(ctx, RelTstReference.INSTANCE, projectDO, refDO);

    return projectDO;
  }

  JDomainObject createCompany(JContext ctx, JDomainObject projectDO, JDomainObject refDO) {
    DomainCompany companyPV = new DomainCompany();
    companyPV.changes().setTags(tags);
    companyPV.create(ctx, "test@mail.ru", "123456789", "Test", "Test Inc");

    JDomainConnection projectCompany = new JDomainConnection();
    projectCompany.changes().setTags(tags);
    projectCompany.create(ctx, RelProjectCompany.INSTANCE, projectDO, companyPV);

    JDomainConnection companyRef = new JDomainConnection();
    companyRef.changes().setTags(tags);
    companyRef.create(ctx, RelTstReference.INSTANCE, companyPV, refDO);

    return companyPV;
  }

  void createPersons(JContext ctx, JDomainObject companyDO, JDomainObject refDO) {
    for (int i = 0; i < PERSON_COUNT; i++) {
      DomainPerson personPV = new DomainPerson();
      personPV.changes().setTags(tags);
      personPV.create(ctx, UUID.randomUUID().toString(), "www", "eee", "rrr");

      JDomainConnection connection = new JDomainConnection();
      connection.changes().setTags(tags);
      if (i == 0) {
        connection.changes().setAttributeValue(AttrPersonRole.INSTANCE, new JString("PM"));
      }
      connection.create(ctx, RelMember.INSTANCE, companyDO, personPV);

      JDomainConnection personRef = new JDomainConnection();
      personRef.changes().setTags(tags);
      personRef.create(ctx, RelTstReference.INSTANCE, personPV, refDO);
    }
  }
}
