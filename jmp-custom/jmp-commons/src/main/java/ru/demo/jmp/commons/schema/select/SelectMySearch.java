package ru.demo.jmp.commons.schema.select;

import java.time.Instant;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectFiles;
import ru.ilecorp.jmp.core.domain.JFile;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectMySearch extends JSelectObject {

  @JSelectBasic(BasicCode.class)
  private String code;
  @JSelectBasic(BasicTitle.class)
  private String title;
  @JSelectBasic(BasicFullTitle.class)
  private String fullTitle;
  @JSelectBasic(BasicRelease.class)
  private String release;
  @JSelectBasic(BasicDescription.class)
  private String description;

  @JSelectBasic(BasicOriginated.class)
  private Instant originated;

  @JSelectFiles
  private List<JFile> files;
}
