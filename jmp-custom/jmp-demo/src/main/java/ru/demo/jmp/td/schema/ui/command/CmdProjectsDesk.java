package ru.demo.jmp.td.schema.ui.command;

import java.util.List;

import ru.demo.jmp.td.schema.ui.table.TableProjectsDesk;
import ru.demo.jmp.td.schema.ui.unquiry.InquiryProjectsAll;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuPromoteDemoteGeneric;

@JModelPart
public class CmdProjectsDesk extends JCommand {
  public final static CmdProjectsDesk INSTANCE = new CmdProjectsDesk();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(
        TableProjectsDesk.INSTANCE,
        JTarget.CONTENT,
        MenuActions.INSTANCE,
        null,
        InquiryProjectsAll.INSTANCE,
        JHrefTable.RowSelection.MULTI);
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "документооборот",
        "демонстрация",
        "проекты",
        "комплекты");
  }

  @JModelPart
  public static class MenuActions extends JMenu {
    public final static MenuActions INSTANCE = new MenuActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(
          CmdDocProjectCreate.INSTANCE,
          CmdTableRowsRemove.INSTANCE,
          MenuPromoteDemoteGeneric.INSTANCE);
    }
  }

}
