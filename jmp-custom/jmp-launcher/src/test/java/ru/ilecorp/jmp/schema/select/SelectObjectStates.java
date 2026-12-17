package ru.ilecorp.jmp.schema.select;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.admin.JObjectStates;
import ru.ilecorp.jmp.core.annotation.JSelectStates;
import ru.ilecorp.jmp.core.domain.JSelectObject;

@Getter
@Setter
@NoArgsConstructor
public class SelectObjectStates extends JSelectObject {
  @JSelectStates
  private JObjectStates states;
}
