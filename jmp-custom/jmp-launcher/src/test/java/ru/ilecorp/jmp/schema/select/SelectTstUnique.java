package ru.ilecorp.jmp.schema.select;

import lombok.Getter;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;

@Getter
@Setter
public class SelectTstUnique extends JSelectObject {
  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectAttribute(AttrTstString.class)
  private String test;

  @Override
  public String[] getUniqueHash() {
    return new String[] { getCode().toLowerCase(), getTest().toLowerCase() };
  }
}
