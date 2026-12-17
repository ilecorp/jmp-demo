package ru.demo.jmp.config;

import java.util.Set;

import org.springframework.context.annotation.Configuration;

import ru.demo.jmp.commons.schema.policy.PolicyCompany;
import ru.demo.jmp.commons.schema.policy.PolicyPerson;
import ru.demo.jmp.commons.schema.policy.PolicyProject;
import ru.demo.jmp.commons.schema.select.SelectPersonDataCache;
import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.demo.jmp.commons.schema.type.TypeProject;
import ru.demo.jmp.schema.ui.menu.MenuMyActions;
import ru.demo.jmp.schema.ui.menu.MenuMyDesk;
import ru.demo.jmp.schema.ui.menu.MenuMyHome;
import ru.demo.jmp.schema.ui.menu.MenuMySearch;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.config.IJModelConfig;
import ru.ilecorp.jmp.core.domain.IJSelectPersonDataCache;
import ru.ilecorp.jmp.support.schema.type.TypeAppSupport;
import ru.ilecorp.jmp.task.schema.relationship.RelRoute2Target;
import ru.ilecorp.jmp.task.schema.relationship.RelRouteTask2Person;
import ru.ilecorp.jmp.task.schema.relationship.RelTarget2Comment;

@Configuration
public class DefaultModelConfig implements IJModelConfig {

  public DefaultModelConfig() {
    RelRouteTask2Person.INSTANCE.setPersonType(definePersonType());
    RelRoute2Target.INSTANCE.setToDataTypes(Set.of(TypeAppSupport.INSTANCE));
    RelTarget2Comment.INSTANCE.setFromDataTypes(Set.of(TypeAppSupport.INSTANCE));
  }

  @Override
  public JMenu defineMyDesk() {
    return MenuMyDesk.INSTANCE;
  }

  @Override
  public JMenu defineMyActions() {
    return MenuMyActions.INSTANCE;
  }

  @Override
  public JMenu defineMyHome() {
    return MenuMyHome.INSTANCE;
  }

  @Override
  public JMenu defineMySearch() {
    return MenuMySearch.INSTANCE;
  }

  @Override
  public JType definePersonType() {
    return TypePerson.INSTANCE;
  }

  @Override
  public JPolicy definePersonPolicy() {
    return PolicyPerson.INSTANCE;
  }

  @Override
  public JType defineProjectType() {
    return TypeProject.INSTANCE;
  }

  @Override
  public JPolicy defineProjectPolicy() {
    return PolicyProject.INSTANCE;
  }

  @Override
  public JType defineOrganizationType() {
    return TypeCompany.INSTANCE;
  }

  @Override
  public JPolicy defineOrganizationPolicy() {
    return PolicyCompany.INSTANCE;
  }

  @Override
  public Class<? extends IJSelectPersonDataCache> defineSelectPersonDataCache() {
    return SelectPersonDataCache.class;
  }

}
