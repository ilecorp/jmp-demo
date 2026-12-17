package ru.ilecorp.jmp.schema.select;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectFiles;
import ru.ilecorp.jmp.core.domain.JFile;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;

@NoArgsConstructor
@Getter
@Setter
public class SelectFileTest extends JSelectObject {

  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectFiles
  private List<JFile> files;
}
