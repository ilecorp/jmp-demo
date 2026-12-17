package ru.demo.jmp.commons.schema.select;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.demo.jmp.commons.schema.relationship.RelOrganizationMember;
import ru.demo.jmp.commons.schema.relationship.RelProjectMember;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectFromRelated;
import ru.ilecorp.jmp.core.domain.IJSelectPersonDataCache;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.attribute.AttrMiddleName;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectPersonDataCache extends JSelectObject implements IJSelectPersonDataCache {

  @JSelectBasic(BasicCode.class)
  private String login;
  @JSelectBasic(BasicTitle.class)
  private String title;
  @JSelectBasic(BasicFullTitle.class)
  private String fullTitle;

  @JSelectAttribute(AttrFirstName.class)
  private String firstName;
  @JSelectAttribute(AttrLastName.class)
  private String lastName;
  @JSelectAttribute(AttrMiddleName.class)
  private String middleName;

  @JSelectAttribute(AttrEmail.class)
  private String email;

  @JSelectFromRelated(RelOrganizationMember.class)
  private List<SelectOrganizationDataCacheConnection> organization;

  @JSelectFromRelated(RelProjectMember.class)
  private List<SelectProjectDataCacheConnection> projects;

  @Override
  public String getShortTitle() {
    if (title == null || title.isBlank()) {
      return "%s%s%s".formatted(lastName,
          firstName == null || firstName.isBlank() ? "" : " " + firstName.substring(0, 1).toUpperCase() + ".",
          middleName == null || middleName.isBlank() ? "" : " " + middleName.substring(0, 1).toUpperCase() + ".");
    }

    return title;
  }
}
