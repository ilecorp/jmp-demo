package ru.demo.jmp.supply.schema.filetype;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class FileTypePDF2 extends JFileType {
  public final static FileTypePDF2 INSTANCE = new FileTypePDF2();

  @Override
  protected Set<String> defineExtensions() {
    return Set.of("pdf");
  }

}
