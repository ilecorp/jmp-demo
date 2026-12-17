package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

public class TestObjectSearchVector extends TstBaseApp {

  @Test
  @DisplayName("Проверяем .andSearchVector")
  public void checkin() {
    JContext ctx = testContextService.createMigrationContext();

    try {
      ctx.services().getTxUpdate().executeWithoutResult(transactionStatus -> {
        JDomainObject object = new JDomainObject();

        object.changes().setDescription("vvvv bbbb nnnn");
        object.changes().setTitle("zzzz xxxx cccc");
        object.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);

        JQueryObjectResult result1 = JDomainObject.query(ctx,
            JQueryObject.builder(Set.of(TypeTstAllNew.INSTANCE), false)
                .andSearchVector("VVVV or BBBB or NNNN").build());
        assertEquals(1, result1.getTotal());

        JQueryObjectResult result2 = JDomainObject.query(ctx,
            JQueryObject.builder(Set.of(TypeTstAllNew.INSTANCE), false)
                .andSearchVector("ZZZZ or XXXX or CCCC").build());

        assertEquals(1, result2.getTotal());

        JQueryObjectResult result3 = JDomainObject.query(ctx,
            JQueryObject.builder(Set.of(TypeTstAllNew.INSTANCE), false)
                .andSearchVector("QQQQ").build());
        assertEquals(0, result3.getTotal());

        object.delete(ctx);
      });
    } catch (Exception ex) {
      throw new RuntimeException(ex);
    }
  }
}
