package ru.demo.jmp.td.schema.filetype;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class FileTypePDF extends JFileType {
  public final static FileTypePDF INSTANCE = new FileTypePDF();

  @Override
  protected Set<String> defineExtensions() {
    return Set.of("pdf");
  }

}
