package ru.ilecorp.jmp.schema.type;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.annotation.PostConstruct;
import ru.ilecorp.jmp.TestModelInjectionService;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstIntegerChoices;
import ru.ilecorp.jmp.schema.attribute.AttrTstIntegerChoices2;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstRealChoices;
import ru.ilecorp.jmp.schema.attribute.AttrTstRealChoices2;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstStringChoices;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.ui.navigator.NaviTstUi;

@JModelPart
public class TypeTstAllNew extends JType {
  public final static TypeTstAllNew INSTANCE = new TypeTstAllNew();

  /** Тестовый сервис, внедряемый Spring. */
  @Autowired
  private transient TestModelInjectionService injectionService;

  /** Признак того, что {@code @PostConstruct} был вызван. */
  private boolean postConstructCalled;

  /** Проверяет, что {@code @PostConstruct} вызывается на INSTANCE. */
  @PostConstruct
  void onInit() {
    postConstructCalled = true;
  }

  /** Возвращает внедрённый тестовый сервис. */
  public TestModelInjectionService getInjectionService() {
    return injectionService;
  }

  /** Возвращает признак вызова {@code @PostConstruct}. */
  public boolean isPostConstructCalled() {
    return postConstructCalled;
  }

  @Override
  public JMenu getNavigator() {
    return NaviTstUi.INSTANCE;
  }

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(
        AttrTstString.INSTANCE,
        AttrTstInteger.INSTANCE,
        AttrTstReal.INSTANCE,
        AttrTstBoolean.INSTANCE,
        AttrTstTimestamp.INSTANCE,

        AttrTstStringChoices.INSTANCE,
        AttrTstIntegerChoices.INSTANCE,
        AttrTstIntegerChoices2.INSTANCE,
        AttrTstRealChoices.INSTANCE,
        AttrTstRealChoices2.INSTANCE);
  }
}
