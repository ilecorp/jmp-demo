package ru.demo.jmp.supply.schema.select;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectAssertBranch extends JSelectObject {

  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectBasic(BasicTitle.class)
  private String title;

  @JSelectBasic(BasicDescription.class)
  private String description;
}