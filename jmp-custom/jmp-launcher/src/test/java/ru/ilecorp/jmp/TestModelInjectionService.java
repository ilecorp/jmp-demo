package ru.ilecorp.jmp;

import org.springframework.stereotype.Component;

/**
 * Тестовый сервис для проверки внедрения зависимостей в модели.
 */
@Component
public class TestModelInjectionService {

  public String marker() {
    return "injected";
  }
}
