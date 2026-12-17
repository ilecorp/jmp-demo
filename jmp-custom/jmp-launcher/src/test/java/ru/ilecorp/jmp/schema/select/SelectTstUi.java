package ru.ilecorp.jmp.schema.select;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;

@NoArgsConstructor
@Getter
@Setter
public class SelectTstUi extends JSelectObject {

  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectBasic(BasicTitle.class)
  private String title;

  @JSelectAttribute(AttrTstString.class)
  private String tstString;

  @JSelectAttribute(AttrTstInteger.class)
  private Long tstInteger;

  @JSelectAttribute(AttrTstBoolean.class)
  private boolean tstBool;
}
