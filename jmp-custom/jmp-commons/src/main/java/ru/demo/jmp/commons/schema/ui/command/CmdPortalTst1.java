package ru.demo.jmp.commons.schema.ui.command;

import ru.demo.jmp.commons.schema.ui.inquiry.InquiryPersonsDesk;
import ru.demo.jmp.commons.schema.ui.table.TablePersonDesk;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;

@JModelPart
public class CmdPortalTst1 extends JCommand {
  public final static CmdPortalTst1 INSTANCE = new CmdPortalTst1();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(
        TablePersonDesk.INSTANCE,
        JTarget.CONTENT,
        MenuEmpty.INSTANCE,
        null,
        InquiryPersonsDesk.INSTANCE,
        JHrefTable.RowSelection.MULTI);
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "Persons";
  }
}
