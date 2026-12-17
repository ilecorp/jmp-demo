package ru.demo.jmp.supply.schema.filetype;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class FileTypePDFAssemblyView extends JFileType {
  public final static FileTypePDFAssemblyView INSTANCE = new FileTypePDFAssemblyView();

  @Override
  protected Set<String> defineExtensions() {
    return Set.of("pdf");
  }

}
