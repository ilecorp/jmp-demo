package ru.ilecorp.jmp.schema.select;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.admin.JObjectStates;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectStates;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicExternalPolicyState;

@NoArgsConstructor
@Getter
@Setter
public class SelectStates extends JSelectObject {
  @JSelectBasic(BasicCode.class)
  private String code;
  @JSelectBasic(BasicExternalPolicyState.class)
  private String externalState;
  @JSelectStates
  private JObjectStates states;
}
