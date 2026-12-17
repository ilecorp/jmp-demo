package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ru.demo.jmp.commons.schema.select.SelectPerson;
import ru.ilecorp.jmp.core.admin.JDomainTags;
import ru.ilecorp.jmp.core.admin.JQ;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.domain.JSearch;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicTags;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstIntegerRange;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstRealRange;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstStringMulti;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestampRange;
import ru.ilecorp.jmp.schema.domain.DomainPerson;
import ru.ilecorp.jmp.schema.domain.DomainTstFull;
import ru.ilecorp.jmp.schema.type.TypeTstFull;

public class TestObject extends TstBaseApp {

  private static final int ITEMS_COUNT = 10;
  private static final int TOTAL_COUNT = ITEMS_COUNT * 4;

  private final String testTag = UUID.randomUUID().toString();
  private final JDomainTags tags = JDomainTags.of(testTag);

  @Test
  @DisplayName("Проверяем создание и поиск объектов по разным атрибутам, после - удаляем всё, и проверем что поиск ничего не находит")
  void queryPagination() {
    JContext ctx = testContextService.createMigrationContext();
    Instant timestamp = Instant.now();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      checkCreateObjects(ctx, timestamp);

      checkObjectCounts(ctx, TOTAL_COUNT);

      checkObjectCountsPagination(ctx);

      checkObjectSearch1(ctx, timestamp);
      checkObjectSearch2(ctx);
      checkObjectSearch3(ctx);

      checkObjectSearchMulti(ctx);
      checkObjectSearchRange(ctx, timestamp);

      checkDeleteObject(ctx);

      checkObjectCounts(ctx, 0);
    });
  }

  @Test
  @DisplayName("Проверяем JDomainObject.select")
  public void selectEngine() {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      DomainPerson personPV = new DomainPerson();

      String login = UUID.randomUUID().toString();
      String firstName = UUID.randomUUID().toString();
      String lastName = UUID.randomUUID().toString();
      String email = UUID.randomUUID().toString();

      personPV.create(ctx, login, firstName, lastName, email);

      UUID newPersonId = personPV.getId();

      JDomainObject personDO = new JDomainObject(newPersonId);
      SelectPerson personSL = personDO.select(ctx, SelectPerson.class);

      personPV.delete(ctx);

      assertEquals(newPersonId, personSL.getId());
      assertEquals(login, personSL.getLogin());
      assertEquals(firstName, personSL.getFirstName());
      assertEquals(lastName, personSL.getLastName());
      assertEquals(email, personSL.getEmail());
    });
  }

  private void checkDeleteObject(JContext ctx) {

    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject
            .builder(
                Set.of(TypeTstFull.INSTANCE), false)
            .setWhere(
                JSearch.builder()
                    .andIn(BasicTags.INSTANCE, Set.of(testTag))
                    .build())
            .build());

    while (queryResultAll.nextPage(ctx)) {
      List<JSelectObject> list = queryResultAll.getObjects();
      for (JSelectObject baseSL : list) {
        new JDomainObject(baseSL.getId()).delete(ctx);
      }
    }
  }

  private void checkCreateObjects(JContext ctx, Instant timestamp) {
    for (int i = 0; i < ITEMS_COUNT; i++) {
      DomainTstFull object = new DomainTstFull();
      object.changes().setTags(tags);
      object.create(ctx);
    }
    for (int i = 0; i < ITEMS_COUNT; i++) {
      DomainTstFull object = new DomainTstFull();
      object.changes().setTags(tags);
      object.create(ctx, "qqq", 111, 111.111, true, timestamp);
    }
    for (int i = 0; i < ITEMS_COUNT; i++) {
      DomainTstFull object = new DomainTstFull();
      object.changes().setTags(tags);
      object.create(ctx, "www", 222, 222.222, true, timestamp);
    }
    for (int i = 0; i < ITEMS_COUNT; i++) {
      DomainTstFull object = new DomainTstFull();
      object.changes().setTags(tags);
      object.create(ctx, "eee", 333, 333.333, false, timestamp);
    }
  }

  private void checkObjectCounts(JContext ctx, long total) {
    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypeTstFull.INSTANCE), false)
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .build())
            .build());

    long count = 0;
    while (queryResultAll.nextPage(ctx)) {
      count += queryResultAll.getObjects().size();
    }

    assertEquals(total, count);
  }

  private void checkObjectCountsPagination(JContext ctx) {
    int pageSize = 10;

    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypeTstFull.INSTANCE), false)
            .setLimit(TOTAL_COUNT)
            .setPageSize(pageSize)
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .build())
            .build());

    long count = 0;
    while (queryResultAll.nextPage(ctx)) {
      count += queryResultAll.getObjects().size();
      assertEquals(pageSize, queryResultAll.getObjects().size());
    }

    assertEquals(TOTAL_COUNT, count);
  }

  private void checkObjectSearch1(JContext ctx, Instant timestamp) {
    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypeTstFull.INSTANCE), false)
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .and(AttrTstString.INSTANCE, JQ.EQ, "qqq")
                .and(AttrTstInteger.INSTANCE, JQ.EQ, 111)
                .and(AttrTstReal.INSTANCE, JQ.EQ, 111.111)
                .and(AttrTstBoolean.INSTANCE, JQ.EQ, true)
                .and(AttrTstTimestamp.INSTANCE, JQ.EQ, timestamp)
                .build())
            .build());

    long count = 0;
    while (queryResultAll.nextPage(ctx)) {
      count += queryResultAll.getObjects().size();

    }

    assertEquals(ITEMS_COUNT, count);
  }

  private void checkObjectSearch2(JContext ctx) {

    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypeTstFull.INSTANCE), false)
            .setWhere(
                JSearch.builder()
                    .andIn(BasicTags.INSTANCE, Set.of(testTag))
                    .andIn(AttrTstInteger.INSTANCE, Set.of(111, 222, 333))
                    .build())
            .build());

    long count = 0;
    while (queryResultAll.nextPage(ctx)) {
      count += queryResultAll.getObjects().size();
    }

    assertEquals(ITEMS_COUNT * 3, count);
  }

  private void checkObjectSearch3(JContext ctx) {
    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypeTstFull.INSTANCE), false)
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .and(AttrTstString.INSTANCE, JQ.EQ, "qqq")
                .and(AttrTstInteger.INSTANCE, JQ.EQ, 222)
                .build())
            .build());

    long count = 0;
    while (queryResultAll.nextPage(ctx)) {
      count += queryResultAll.getObjects().size();
    }

    assertEquals(0, count);
  }

  private void checkObjectSearchMulti(JContext ctx) {
    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypeTstFull.INSTANCE), false)
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .and(AttrTstStringMulti.INSTANCE, JQ.EQ, "Is Default Value 2")
                .build())
            .build());

    long count = 0;
    while (queryResultAll.nextPage(ctx)) {
      count += queryResultAll.getObjects().size();
    }

    assertEquals(TOTAL_COUNT, count);
  }

  private void checkObjectSearchRange(JContext ctx, Instant timestamp) {
    JQueryObjectResult queryResultAll = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypeTstFull.INSTANCE), false)
            .setWhere(JSearch.builder()
                .andIn(BasicTags.INSTANCE, Set.of(testTag))
                .and(AttrTstIntegerRange.INSTANCE, JQ.EQ, 222)
                .and(AttrTstRealRange.INSTANCE, JQ.EQ, 222.222)
                .and(AttrTstTimestampRange.INSTANCE, JQ.EQ, timestamp.minus(1, ChronoUnit.DAYS))
                .build())
            .build());

    long count = 0;
    while (queryResultAll.nextPage(ctx)) {
      count += queryResultAll.getObjects().size();
    }

    assertEquals(TOTAL_COUNT, count);
  }

}
