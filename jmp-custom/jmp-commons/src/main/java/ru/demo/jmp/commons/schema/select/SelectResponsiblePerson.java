package ru.demo.jmp.commons.schema.select;

import org.springframework.util.StringUtils;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectResponsiblePerson extends JSelectObject {
  @JSelectBasic(BasicCode.class)
  private String login;
  @JSelectBasic(BasicTitle.class)
  private String title;
  @JSelectAttribute(AttrFirstName.class)
  private String firstName;
  @JSelectAttribute(AttrLastName.class)
  private String lastName;
  @JSelectAttribute(AttrEmail.class)
  private String email;

  public String getDisplay() {
    return StringUtils.hasText(getTitle()) ? getTitle() : getLFName();
  }

  public String getLFName() {
    return StringUtils.hasText(getLastName()) ? "%s %s".formatted(getLastName(), getFirstName()) : getLogin();
  }
}