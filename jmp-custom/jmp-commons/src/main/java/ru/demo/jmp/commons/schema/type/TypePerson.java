package ru.demo.jmp.commons.schema.type;

import java.util.Set;

import org.springframework.util.StringUtils;

import ru.demo.jmp.commons.schema.attribute.AttrBirthday;
import ru.demo.jmp.commons.schema.ui.navigator.NaviPerson;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JAttributeValues;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSnapshotChanges;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.attribute.AttrMiddleName;
import ru.ilecorp.jmp.core.schema.attribute.AttrPosition;
import ru.ilecorp.jmp.core.schema.basic.BasicOwner;

@JModelPart
public class TypePerson extends JType {
  public final static TypePerson INSTANCE = new TypePerson();

  @Override
  public JMenu getNavigator() {
    return NaviPerson.INSTANCE;
  }

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(
        AttrFirstName.INSTANCE,
        AttrLastName.INSTANCE,
        AttrMiddleName.INSTANCE,
        AttrEmail.INSTANCE,
        AttrPosition.INSTANCE,
        AttrBirthday.INSTANCE);
  }

  @Override
  public void createAction(JContext ctx, JSnapshotChanges changeSet) {
    JDomainObject object = new JDomainObject(changeSet.getId());

    // при создании объекта, в него добавляются все атрибуты типа, со значениями по
    // умолчанию, если они не объявлены в changes
    String lastName = changeSet.getAttributeValues().getRequiredStringValue(AttrLastName.INSTANCE);
    String firstName = changeSet.getAttributeValues().getRequiredStringValue(AttrFirstName.INSTANCE);
    String middleName = changeSet.getAttributeValues().getRequiredStringValue(AttrMiddleName.INSTANCE);

    String shortTitle = getShortTitle(lastName, firstName, middleName);
    String fullTitle = getFullTitle(lastName, firstName, middleName);

    object.changes().setTitle(shortTitle);
    object.changes().setFullTitle(fullTitle);

    if (changeSet.getAttributeValues().getRequiredStringValue(AttrEmail.INSTANCE) != null) {
      object.changes().setFullCode(changeSet.getAttributeValues().getRequiredStringValue(AttrEmail.INSTANCE));
    }

    // JMatrix отслеживает запуск триггеров, этот applyChanges не вызовет запуск
    // modifyAction не смотря на то, что текущий процесс это createAction
    object.applyChanges(ctx);

    BasicOwner.putCache(changeSet.getId(), shortTitle, fullTitle);
  }

  @Override
  public void modifyAction(JContext ctx, JSnapshotChanges changeSet) {
    JDomainObject object = new JDomainObject(changeSet.getId());

    JAttributeValues attributeValues = changeSet.getAttributeValues();

    // если меняем один из атрибутов
    if (attributeValues.containsKey(AttrLastName.INSTANCE)
        || attributeValues.containsKey(AttrFirstName.INSTANCE)
        || attributeValues.containsKey(AttrMiddleName.INSTANCE)) {
      // считаем, что ФИО должны меняться одновременно
      // чтобы не вызывать дополнительный object.select для получения старых значений
      // и расчёта по ним нового title или fullTitle
      String lastName = attributeValues.getRequiredStringValue(AttrLastName.INSTANCE);
      String firstName = attributeValues.getRequiredStringValue(AttrFirstName.INSTANCE);
      String middleName = attributeValues.getRequiredStringValue(AttrMiddleName.INSTANCE);

      String shortTitle = getShortTitle(lastName, firstName, middleName);
      String fullTitle = getFullTitle(lastName, firstName, middleName);

      object.changes().setTitle(shortTitle);
      object.changes().setFullTitle(fullTitle);

      BasicOwner.putCache(changeSet.getId(), shortTitle, fullTitle);
    }

    if (attributeValues.containsKey(AttrEmail.INSTANCE)) {
      object.changes().setFullCode(attributeValues.getRequiredStringValue(AttrEmail.INSTANCE));
    }

    // JMatrix отслеживает запуск триггеров, этот applyChanges не вызовет повторный
    // запуск modifyAction, следует иметь в это в виду
    object.applyChanges(ctx);
  }

  private String getShortTitle(String lastName, String firstName, String middleName) {
    return "%s%s%s".formatted(
        StringUtils.hasText(lastName) ? lastName : "#undefined",
        StringUtils.hasText(firstName) ? " " + firstName.substring(0, 1) + "." : "",
        StringUtils.hasText(middleName) ? middleName.substring(0, 1) + "." : "");
  }

  private String getFullTitle(String lastName, String firstName, String middleName) {
    return "%s%s%s".formatted(
        StringUtils.hasText(lastName) ? lastName : "#undefined",
        StringUtils.hasText(firstName) ? " " + firstName : "",
        StringUtils.hasText(middleName) ? " " + middleName : "");
  }
}
