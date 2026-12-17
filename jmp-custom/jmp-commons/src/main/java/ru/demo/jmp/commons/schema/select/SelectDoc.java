package ru.demo.jmp.commons.schema.select;

import java.util.List;
import java.util.UUID;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectFiles;
import ru.ilecorp.jmp.core.annotation.JSelectReleases;
import ru.ilecorp.jmp.core.domain.JFile;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicID;
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;
import ru.ilecorp.jmp.core.schema.basic.BasicReleaseIsLast;

@NoArgsConstructor
@Getter
@Setter
public class SelectDoc extends JSelectObject {

  @JSelectBasic(BasicCode.class)
  private String code;
  @JSelectReleases
  private List<SelectDocRev> releases;
  @JSelectBasic(BasicReleaseIsLast.class)
  private boolean releaseLast;
  @JSelectFiles
  private List<JFile> files;

  @NoArgsConstructor
  @Getter
  @Setter
  private static class SelectDocRev extends JSelectObject {
    @JSelectBasic(BasicID.class)
    private UUID id;
    @JSelectBasic(BasicRelease.class)
    private String release;
  }
}
