package ru.demo.jmp.commons.schema.ui.command;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.form.FormPersonSearch;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryObjectSearch;
import ru.demo.jmp.commons.schema.ui.table.TablePersonDesk;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefSearch;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdContentSearchAction;
import ru.ilecorp.jmp.core.schema.ui.command.CmdContentSearchReset;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuPromoteDemoteGeneric;

@JModelPart
public class CmdPersonSearch extends JCommand {
  public final static CmdPersonSearch INSTANCE = new CmdPersonSearch();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefSearch(
        FormPersonSearch.INSTANCE, TablePersonDesk.INSTANCE, JTarget.TOP,
        MenuResultActions.INSTANCE, null,
        MenuFormToolbar.INSTANCE, MenuFormActionbar.INSTANCE,
        InquiryObjectSearch.INSTANCE,
        RowSelection.MULTI);
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.search");
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "поискпользователя",
        "найтипользователя",
        "найтичеловека",
        "usersearch",
        "searchuser",
        "searchpersons");
  }

  @JModelPart
  public static class MenuResultActions extends JMenu {
    public final static MenuResultActions INSTANCE = new MenuResultActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdTableRowsRemove.INSTANCE,
          MenuPromoteDemoteGeneric.INSTANCE);
    }
  }

  @JModelPart
  public static class MenuFormActionbar extends JMenu {
    public final static MenuFormActionbar INSTANCE = new MenuFormActionbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdContentSearchAction.INSTANCE);
    }
  }

  @JModelPart
  public static class MenuFormToolbar extends JMenu {
    public final static MenuFormToolbar INSTANCE = new MenuFormToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdContentSearchReset.INSTANCE);
    }
  }
}
