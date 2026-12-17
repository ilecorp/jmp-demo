package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ru.ilecorp.jmp.core.admin.JQ;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JRefMulti;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.domain.JSearch;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.exception.JException;
import ru.ilecorp.jmp.schema.attribute.AttrTstRefList;
import ru.ilecorp.jmp.schema.attribute.AttrTstStringMulti;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.policy.PolicyTstReference;
import ru.ilecorp.jmp.schema.select.SelectTstRefList;
import ru.ilecorp.jmp.schema.type.TypeTstRefList;
import ru.ilecorp.jmp.schema.type.TypeTstReference;

public class TestReferenceAttributeList extends TstBaseApp {

  @Test
  @DisplayName("Список UUID в атрибуте извлекается в Select POJO без SelectConnection")
  void selectReferences() {
    JContext ctx = testContextService.createMigrationContext();

    JDomainObject firstRef = createReference(ctx, "ref-1");
    JDomainObject secondRef = createReference(ctx, "ref-2");

    Map<UUID, String> titles = Map.of(
        firstRef.getId(), "ref-1",
        secondRef.getId(), "ref-2");

    JDomainObject nullRefs = createObject(ctx, null);
    JDomainObject one = createObject(ctx, List.of(firstRef.getId()));
    JDomainObject two = createObject(ctx, List.of(firstRef.getId(), secondRef.getId()));

    SelectTstRefList nullSelect = nullRefs.select(ctx, SelectTstRefList.class);
    assertNull(nullSelect.getRefs());

    assertRefs(one.select(ctx, SelectTstRefList.class), List.of(firstRef.getId()), titles);
    assertRefs(two.select(ctx, SelectTstRefList.class), List.of(firstRef.getId(), secondRef.getId()), titles);

    assertSearch(ctx, firstRef.getId(), Set.of(one.getId(), two.getId()));
    assertSearch(ctx, secondRef.getId(), Set.of(two.getId()));

    assertThrows(JException.class, () -> one.select(ctx, StringMultiReferenceSelect.class));
  }

  private static void assertSearch(JContext ctx, UUID referenceId, Set<UUID> expectedIds) {
    JQueryObjectResult result = JDomainObject.query(
        ctx,
        JQueryObject.builder(Set.of(TypeTstRefList.INSTANCE), false)
            .setWhere(JSearch.builder()
                .and(AttrTstRefList.INSTANCE, JQ.EQ, referenceId)
                .build())
            .build());

    Set<UUID> actualIds = result.getFirstPage().stream()
        .map(JSelectObject::getId)
        .collect(Collectors.toSet());

    assertEquals(expectedIds, actualIds);
  }

  private static JDomainObject createReference(JContext ctx, String title) {
    JDomainObject reference = new JDomainObject();
    reference.changes().setTitle(title);
    reference.create(ctx, TypeTstReference.INSTANCE, PolicyTstReference.INSTANCE);

    return reference;
  }

  private static JDomainObject createObject(JContext ctx, List<UUID> referenceIds) {
    JDomainObject object = new JDomainObject();

    object.changes().setAttributeValue(AttrTstRefList.INSTANCE, referenceIds == null
        ? new JRefMulti()
        : new JRefMulti(referenceIds));

    object.create(ctx, TypeTstRefList.INSTANCE, PolicyTstAll.INSTANCE);

    return object;
  }

  private static void assertRefs(SelectTstRefList object, List<UUID> expectedIds, Map<UUID, String> titles) {
    assertEquals(expectedIds.size(), object.getRefs().size());

    Set<UUID> actualIds = object.getRefs().stream()
        .map(JSelectObject::getId)
        .collect(Collectors.toSet());
    assertEquals(Set.copyOf(expectedIds), actualIds);

    for (SelectTstRefList.Ref ref : object.getRefs()) {
      assertNotNull(ref.getTitle());
      assertEquals(titles.get(ref.getId()), ref.getTitle());
    }
  }

  public static class StringMultiReferenceSelect extends JSelectObject {
    @JSelectAttribute(AttrTstStringMulti.class)
    private List<SelectTstRefList.Ref> refs;

    public List<SelectTstRefList.Ref> getRefs() {
      return refs;
    }

    public void setRefs(List<SelectTstRefList.Ref> refs) {
      this.refs = refs;
    }
  }
}
