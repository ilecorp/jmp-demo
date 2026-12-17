package ru.ilecorp.jmp.schema.select;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicPayloadExists;

@Getter
@Setter
@NoArgsConstructor
public class SelectObjectPayloadTest extends JSelectObject {

  @JSelectBasic(BasicPayloadExists.class)
  private boolean payloadExists;

}
