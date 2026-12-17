package ru.demo.jmp.commons.schema.select;

import java.time.Instant;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.commons.schema.attribute.AttrAge;
import ru.demo.jmp.commons.schema.attribute.AttrPersonRole;
import ru.demo.jmp.commons.schema.attribute.AttrSAPID;
import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.relationship.RelPersonDelegates;
import ru.demo.jmp.commons.schema.relationship.RelProjectCompany;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectFromRelated;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.attribute.AttrMiddleName;
import ru.ilecorp.jmp.core.schema.attribute.AttrPosition;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectPersonFull extends JSelectObject {

  @JSelectBasic(BasicCode.class)
  private String login;
  @JSelectBasic(BasicTitle.class)
  private String title;
  @JSelectBasic(BasicOriginated.class)
  private Instant originated;
  @JSelectAttribute(AttrFirstName.class)
  private String firstName;
  @JSelectAttribute(AttrLastName.class)
  private String lastName;
  @JSelectAttribute(AttrMiddleName.class)
  private String middleName;
  @JSelectAttribute(AttrEmail.class)
  private String email;
  @JSelectAttribute(AttrPosition.class)
  private String position;
  @JSelectAttribute(AttrAge.class)
  private Long age;
  // to[Member]
  @JSelectFromRelated(RelMember.class)
  private List<SelectMember> members;

  @JSelectToRelated(RelPersonDelegates.class)
  private List<SelectDelegate> delegates;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectMember extends JSelectRelatedConnection<SelectCompany> {
    @JSelectAttribute(AttrPersonRole.class)
    private String role;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectDelegate extends JSelectRelatedConnection<SelectPerson> {
    @JSelectAttribute(AttrPersonRole.class)
    private String role;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectCompany extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String shortCode;
    @JSelectBasic(BasicTitle.class)
    private String title;
    @JSelectAttribute(AttrEmail.class)
    private String email;

    @JSelectBasic(BasicFullTitle.class)
    private String fullTitle;

    // to[Client]
    @JSelectFromRelated(RelProjectCompany.class)
    private List<SelectProjectCompany> projects;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectProjectCompany extends JSelectRelatedConnection<SelectProject> {
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectProject extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String shortCode;
    @JSelectAttribute(AttrSAPID.class)
    private String sapId;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectPerson extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String login;
    @JSelectBasic(BasicFullTitle.class)
    private String fullTitle;
    @JSelectBasic(BasicTitle.class)
    private String title;
    @JSelectAttribute(AttrFirstName.class)
    private String firstName;
    @JSelectAttribute(AttrLastName.class)
    private String lastName;
    @JSelectAttribute(AttrEmail.class)
    private String email;
    @JSelectAttribute(AttrAge.class)
    private Long age;

  }
}
