package ru.demo.jmp.supply.schema.ui.command;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdPDFLinks extends JCommand {
  public final static CmdPDFLinks INSTANCE = new CmdPDFLinks();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHref(JTarget.CONTENT, "pdf", "assembly", "links");

  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.supply.Label.PDFView");
  }

}
