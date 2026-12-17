package ru.ilecorp.jmp.schema.select;

import java.util.Set;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectTags;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;

@NoArgsConstructor
@Getter
@Setter
public class SelectTagTest extends JSelectObject {

  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectTags
  private Set<String> tags;
}
