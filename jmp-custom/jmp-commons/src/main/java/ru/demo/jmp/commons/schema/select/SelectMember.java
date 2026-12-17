package ru.demo.jmp.commons.schema.select;

import java.time.Instant;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.ilecorp.jmp.core.admin.JObjectStates;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectStates;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.domain.JSelectConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;

@Getter
@Setter
@NoArgsConstructor
public class SelectMember extends JSelectConnection<SelectPerson, SelectMember.SelectCompany> {

  @JSelectBasic(BasicOriginated.class)
  private Instant originated;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectPerson extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String login;
    @JSelectAttribute(AttrFirstName.class)
    private String firstName;
    @JSelectAttribute(AttrLastName.class)
    private String lastName;
    @JSelectAttribute(AttrEmail.class)
    private String email;

    @JSelectStates
    private JObjectStates states;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectCompany extends JSelectObject {
    @JSelectBasic(BasicFullTitle.class)
    private String fullTitle;
    @JSelectAttribute(AttrEmail.class)
    private String email;

    @JSelectStates
    private JObjectStates states;
  }

}
