package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.apache.commons.io.IOUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import ru.ilecorp.jmp.core.admin.JQ;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.datatransfer.JPreCheckoutDto;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JFile;
import ru.ilecorp.jmp.core.domain.JPreCheckin;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.domain.JSearch;
import ru.ilecorp.jmp.core.schema.basic.BasicFile;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;
import ru.ilecorp.jmp.core.service.JObjectService;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.select.SelectFileTest;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

public class TestObjectFiles extends TstBaseApp {

  @Autowired
  private ApplicationContext applicationContext;
  @Autowired
  private JObjectService objectService;

  @Test
  @DisplayName("Проверяем JDomainObject.checkin")
  public void checkin() {
    JContext ctx = testContextService.createMigrationContext();
    try {
      InputStream inputStream = getClass().getClassLoader()
          .getResourceAsStream("http/_testfile.txt");

      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject object = new JDomainObject();
        object.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);

        JPreCheckin preCheckin = object.checkin(ctx, inputStream, FileTypeGeneric.INSTANCE, "www.pdf");

        List<JFile> files = object.selectFiles(ctx);

        assertEquals(1, files.size());

        try (InputStream downloadStream = object.checkout(ctx, preCheckin.fid())) {
          String result = IOUtils.toString(downloadStream, StandardCharsets.UTF_8);
          assertEquals("test file for upload and download", result);
        } catch (IOException e) {
          throw new RuntimeException(e);
        }

        JPreCheckoutDto preCheckout = objectService.preCheckout(ctx, object.getId(), preCheckin.fid(),
            new JRequestParams());

        try (InputStream in = URI.create(preCheckout.url()).toURL().openStream()) {
          String result = IOUtils.toString(in, StandardCharsets.UTF_8);
          assertEquals("test file for upload and download", result);
        } catch (Exception e) {
          throw new RuntimeException(e);
        }

        SelectFileTest jslFileTest = object.select(ctx, SelectFileTest.class);
        assertEquals(1, jslFileTest.getFiles().size());
        JFile file = jslFileTest.getFiles().get(0);

        assertEquals("www.pdf", file.title());
        assertEquals(FileTypeGeneric.INSTANCE.getName(), file.getFileType());

        object.removeFile(ctx, preCheckin.fid());

        assertEquals(0, object.selectFiles(ctx).size());
      });
    } catch (Exception ex) {
      throw new RuntimeException(ex);
    }
  }

  @Test
  @DisplayName("Проверяем JDomainObject.query")
  public void query() {
    JContext ctx = testContextService.createMigrationContext();
    String title = UUID.randomUUID().toString();

    ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
      JDomainObject object = new JDomainObject();
      object.changes().setTitle(title);
      object.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);

      InputStream inputStream = getClass().getClassLoader()
          .getResourceAsStream("http/_testfile.txt");

      object.checkin(ctx, inputStream, FileTypeGeneric.INSTANCE, "www.pdf");

      JQueryObjectResult results = JDomainObject.query(
          ctx,
          JQueryObject.builder(Set.of(TypeTstAllNew.INSTANCE), false)
              .setWhere(JSearch.builder()
                  .and(BasicTitle.INSTANCE, JQ.EQ, title)
                  .and(BasicFile.Title.INSTANCE, JQ.EQ, "www.pdf")
                  .and(BasicFile.Owner.INSTANCE, JQ.EQ, ctx.getId())
                  .build())
              .build());

      assertEquals(1, results.getTotal());

      object.delete(ctx);
    });
  }
}
