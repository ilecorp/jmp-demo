package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;

import org.junit.jupiter.api.Test;

import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JModelNaming;
import ru.ilecorp.jmp.support.schema.policy.PolicyAppSupport;

/**
 * Проверяет вычисление уникальных имён моделей.
 */
public class TestJModelNaming {

  /**
   * По умолчанию используется короткое имя класса.
   */
  @Test
  void resolvesShortNameByDefault() {
    assertEquals("TypePerson", JModelNaming.resolveModelName(TypePerson.class, null, Map.of()));
  }

  /**
   * Явное значение {@code @JModelPart} имеет приоритет.
   */
  @Test
  void keepsHardCodedName() {
    assertEquals("legacy.TypePerson",
        JModelNaming.resolveModelName(TypePerson.class, "legacy.TypePerson", Map.of()));
  }

  /**
   * К имени добавляется префикс из {@code defineModelPackagePrefixMap()}.
   */
  @Test
  void appliesPackagePrefix() {
    assertEquals("commons.TypePerson",
        JModelNaming.resolveModelName(TypePerson.class, "",
            Map.of(".*\\.commons\\.schema\\..*", "commons")));
  }

  /**
   * Вложенный класс сохраняет внешний класс в binary-имени.
   */
  @Test
  void keepsNestedClassSuffix() {
    assertEquals("core.PolicyAppSupport$StateNew",
        JModelNaming.resolveModelName(PolicyAppSupport.StateNew.class, null,
            Map.of(".*\\.schema\\..*", "core")));
  }
}
