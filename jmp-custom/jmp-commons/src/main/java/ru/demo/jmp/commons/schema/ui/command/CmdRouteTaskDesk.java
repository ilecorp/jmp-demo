package ru.demo.jmp.commons.schema.ui.command;

import ru.demo.jmp.commons.schema.ui.inquiry.InquiryAllRouteTasks;
import ru.demo.jmp.commons.schema.ui.table.TableProjectTaskDesk;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;

@JModelPart
public class CmdRouteTaskDesk extends JCommand {
  public final static CmdRouteTaskDesk INSTANCE = new CmdRouteTaskDesk();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(
        TableProjectTaskDesk.INSTANCE,
        JTarget.CONTENT,
        MenuEmpty.INSTANCE,
        null,
        InquiryAllRouteTasks.INSTANCE,
        JHrefTable.RowSelection.MULTI);
  }
}
