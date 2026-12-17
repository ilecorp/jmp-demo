package ru.demo.jmp.commons.schema.ui.command;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.inquiry.InquiryPersonsDesk;
import ru.demo.jmp.commons.schema.ui.menu.MenuPersonDeskTableActions;
import ru.demo.jmp.commons.schema.ui.table.TablePersonDesk;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdPersonDesk extends JCommand {
  public final static CmdPersonDesk INSTANCE = new CmdPersonDesk();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(
        TablePersonDesk.INSTANCE,
        INSTANCE.getLabel(ctx),
        JTarget.CONTENT,
        MenuPersonDeskTableActions.INSTANCE,
        null,
        InquiryPersonsDesk.INSTANCE,
        JHrefTable.RowSelection.MULTI);
  }

  @Override
  public String getDescription() {
    return "Реестр пользователей платформы";
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "пользователи",
        "структурапредприятия");
  }

}
