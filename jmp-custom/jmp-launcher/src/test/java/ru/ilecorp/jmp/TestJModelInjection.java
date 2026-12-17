package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

/**
 * Проверяет, что Spring применяет зависимости и {@code @PostConstruct} к
 * статическому {@code INSTANCE} модели.
 */
public class TestJModelInjection extends TstBaseApp {

  @Autowired
  private ApplicationContext applicationContext;

  /**
   * Проверяет внедрение сервиса, вызов {@code @PostConstruct} и identity бина.
   */
  @Test
  void springDependenciesAreAppliedToStaticInstance() {
    assertNotNull(TypeTstAllNew.INSTANCE.getInjectionService());
    assertEquals("injected", TypeTstAllNew.INSTANCE.getInjectionService().marker());
    assertTrue(TypeTstAllNew.INSTANCE.isPostConstructCalled());
    assertTrue(applicationContext.containsBean("TypeTstAllNew"));
    assertSame(TypeTstAllNew.INSTANCE, applicationContext.getBean(TypeTstAllNew.class));
  }
}
