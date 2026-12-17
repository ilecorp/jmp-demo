package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import org.apache.commons.io.IOUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.admin.JAttributeValues;
import ru.ilecorp.jmp.core.admin.JDomainTags;
import ru.ilecorp.jmp.core.admin.JQ;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JBoolean;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JReal;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JTimeStamp;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.domain.JSearch;
import ru.ilecorp.jmp.core.domain.SelectObjectBasics;
import ru.ilecorp.jmp.core.exception.JUniqueConstraintViolationError;
import ru.ilecorp.jmp.core.schema.basic.BasicTags;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.policy.PolicyTstRelease;
import ru.ilecorp.jmp.schema.relationship.RelTstReleaseFloat;
import ru.ilecorp.jmp.schema.relationship.RelTstReleaseReplicate;
import ru.ilecorp.jmp.schema.type.TypeTstRelease;

public class TestObjectRelease extends TstBaseApp {

  private final String testTag = UUID.randomUUID().toString();
  private final JDomainTags tags = JDomainTags.of(testTag);

  @Test
  @DisplayName("Проверяем JDomainObject.release")
  public void release() {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject object = new JDomainObject();

      object.changes().setDescription("description");
      object.changes().setTitle("title");

      object.changes()
          .setAttributeValue(AttrTstString.INSTANCE, new JString("eee"))
          .setAttributeValue(AttrTstReal.INSTANCE, new JReal(444.444))
          .setAttributeValue(AttrTstBoolean.INSTANCE, new JBoolean(true))
          .setAttributeValue(AttrTstTimestamp.INSTANCE, new JTimeStamp(Instant.now()))
          .setAttributeValue(AttrTstInteger.INSTANCE, new JInteger(555));

      object.create(ctx, TypeTstRelease.INSTANCE, PolicyTstRelease.INSTANCE);

      SelectObjectBasics basics = object.selectBasics(ctx);

      assertEquals(0, basics.getReleaseOrder());
      assertEquals("1", basics.getRelease());
      assertEquals(true, basics.getReleaseLast());

      JDomainObject newObject = object.release(ctx);

      basics = object.selectBasics(ctx);
      SelectObjectBasics basicsNew = newObject.selectBasics(ctx);

      assertEquals(1, basicsNew.getReleaseOrder());
      assertEquals("2", basicsNew.getRelease());

      assertEquals(false, basics.getReleaseLast());
      assertEquals(true, basicsNew.getReleaseLast());

      assertEquals(basics.getModified(), basicsNew.getOriginated());
      assertEquals(basicsNew.getModified(), basicsNew.getOriginated());

      JAttributeValues attributeValues = object.selectAttributeValues(ctx);
      JAttributeValues attributeValuesNew = newObject.selectAttributeValues(ctx);

      assertEquals(((JString) AttrTstString.INSTANCE.getDataTypeValue()).getValue(),
          ((JString) attributeValuesNew.get(AttrTstString.INSTANCE)).getValue());
      assertEquals(((JInteger) AttrTstInteger.INSTANCE.getDataTypeValue()).getValue(),
          ((JInteger) attributeValuesNew.get(AttrTstInteger.INSTANCE)).getValue());

      assertEquals(((JReal) attributeValues.get(AttrTstReal.INSTANCE)).getValue(),
          ((JReal) attributeValuesNew.get(AttrTstReal.INSTANCE)).getValue());
      assertEquals(((JBoolean) attributeValues.get(AttrTstBoolean.INSTANCE)).getValue(),
          ((JBoolean) attributeValuesNew.get(AttrTstBoolean.INSTANCE)).getValue());
      assertEquals(((JTimeStamp) attributeValues.get(AttrTstTimestamp.INSTANCE)).getValue(),
          ((JTimeStamp) attributeValuesNew.get(AttrTstTimestamp.INSTANCE)).getValue());

      newObject.delete(ctx);

      basics = object.selectBasics(ctx);

      assertEquals(true, basics.getReleaseLast());

      object.delete(ctx);
    });

  }

  @Test
  @DisplayName("Проверяем JDomainObject.release с указанием следующего релиза")
  public void releaseWithNextRelease() {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject object = new JDomainObject();

      object.changes().setDescription("description");
      object.changes().setTitle("title");
      object.create(ctx, TypeTstRelease.INSTANCE, PolicyTstRelease.INSTANCE);

      JDomainObject newObject = object.release(ctx, "2");

      SelectObjectBasics basics = newObject.selectBasics(ctx);

      assertEquals("2", basics.getRelease());

      newObject.delete(ctx);
      object.delete(ctx);
    });

  }

  @Test
  @DisplayName("Проверяем JDomainObject.release с указанием следующего релиза с ошибкой TCR")
  public void releaseWithNextReleaseUniqueError() {
    JContext ctx = testContextService.createMigrationContext();

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject object = new JDomainObject();

        object.changes().setDescription("description");
        object.changes().setTitle("title");
        object.create(ctx, TypeTstRelease.INSTANCE, PolicyTstRelease.INSTANCE);

        object.release(ctx, "1");
      });
    } catch (JUniqueConstraintViolationError ex) {
      assertEquals(JUniqueConstraintViolationError.class, ex.getClass());
    }
  }

  @Test
  @DisplayName("Проверяем JDomainObject.release с поиском last")
  public void releaseWithSearchLast() {
    JContext ctx = testContextService.createMigrationContext();

    String title = UUID.randomUUID().toString();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject object = new JDomainObject();

      object.changes().setTitle(title);
      object.changes().setTags(tags);
      object.create(ctx, TypeTstRelease.INSTANCE, PolicyTstRelease.INSTANCE);

      JDomainObject newObject = object.release(ctx);

      JQueryObjectResult result1 = JDomainObject.query(ctx,
          JQueryObject.builder(Set.of(TypeTstRelease.INSTANCE))
              .setWhere(JSearch.builder()
                  .andIn(BasicTags.INSTANCE, Set.of(testTag))
                  .build())
              .andTitle(JQ.EQ, title)
              .setLastReleaseOnly(true)
              .build());

      assertEquals(1, result1.getTotal());

      JQueryObjectResult result2 = JDomainObject.query(ctx,
          JQueryObject.builder(Set.of(TypeTstRelease.INSTANCE))
              .setWhere(JSearch.builder()
                  .andIn(BasicTags.INSTANCE, Set.of(testTag))
                  .build())
              .andTitle(JQ.EQ, title)
              .setLastReleaseOnly(false)
              .build());

      assertEquals(2, result2.getTotal());

      newObject.delete(ctx);
      object.delete(ctx);
    });

  }

  @Test
  @DisplayName("Проверяем JDomainObject.release со связями")
  public void releaseWithConnections() {
    JContext ctx = testContextService.createMigrationContext();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject from = new JDomainObject();
      from.create(ctx, TypeTstRelease.INSTANCE, PolicyTstRelease.INSTANCE);

      JDomainObject to = new JDomainObject();
      to.create(ctx, TypeTstRelease.INSTANCE, PolicyTstRelease.INSTANCE);

      JDomainObject object = new JDomainObject();
      object.create(ctx, TypeTstRelease.INSTANCE, PolicyTstRelease.INSTANCE);

      new JDomainConnection().create(ctx, RelTstReleaseReplicate.INSTANCE, from, object);
      new JDomainConnection().create(ctx, RelTstReleaseReplicate.INSTANCE, object, to);
      new JDomainConnection().create(ctx, RelTstReleaseFloat.INSTANCE, from, object);
      new JDomainConnection().create(ctx, RelTstReleaseFloat.INSTANCE, object, to);

      assertEquals(2, object.selectFromConnections(ctx).size());
      assertEquals(2, object.selectToConnections(ctx).size());

      JDomainObject newObject = object.release(ctx);

      assertEquals(2, newObject.selectFromConnections(ctx).size());
      assertEquals(2, newObject.selectToConnections(ctx).size());

      assertEquals(1, object.selectFromConnections(ctx).size());
      assertEquals(1, object.selectToConnections(ctx).size());

      newObject.delete(ctx);
      object.delete(ctx);
      from.delete(ctx);
      to.delete(ctx);
    });

  }

  @Test
  @DisplayName("Проверяем release with files")
  public void releaseWithFIles() throws Exception {
    JContext ctx = testContextService.createMigrationContext();

    InputStream inputStream = getClass().getClassLoader()
        .getResourceAsStream("http/_testfile.txt");

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject object = new JDomainObject();
      object.create(ctx, TypeTstRelease.INSTANCE, PolicyTstRelease.INSTANCE);

      object.checkin(ctx, inputStream, FileTypeGeneric.INSTANCE, "www.pdf");

      assertEquals(1, object.selectFiles(ctx).size());

      JDomainObject newObject = object.release(ctx, true);

      assertEquals(1, newObject.selectFiles(ctx).size());

      try (InputStream downloadStream = newObject.checkout(ctx, newObject.selectFiles(ctx).get(0).id())) {
        String result = IOUtils.toString(downloadStream, StandardCharsets.UTF_8);
        assertEquals("test file for upload and download", result);
      } catch (IOException e) {
        throw new RuntimeException(e);
      }

      newObject.delete(ctx);
      object.delete(ctx);

    });
  }
}
