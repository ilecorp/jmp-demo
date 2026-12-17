package ru.demo.jmp.commons.schema.ui.command;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.form.FormCommonSearch;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryObjectSearch;
import ru.demo.jmp.commons.schema.ui.menu.MenuMySearchActions;
import ru.demo.jmp.commons.schema.ui.table.TableMySearchResults;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefSearch;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdContentSearchAction;
import ru.ilecorp.jmp.core.schema.ui.command.CmdContentSearchReset;

@JModelPart
public class CmdMySearchAction extends JCommand {
  public final static CmdMySearchAction INSTANCE = new CmdMySearchAction();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefSearch(
        FormCommonSearch.INSTANCE, TableMySearchResults.INSTANCE, JTarget.TOP,
        MenuMySearchActions.INSTANCE, null,
        MenuFormToolbar.INSTANCE, MenuFormActionbar.INSTANCE,
        InquiryObjectSearch.INSTANCE,
        RowSelection.MULTI);
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.search-content");
  }

  @Override
  public JSettings resolveSettings(JContext ctx, JRequestParams requestParams) {
    return JSettings.of(JSettings.MY_BASE_COMMAND, "mySearchByText");
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "поискконтента",
        "искатьобъекты",
        "данныеплатформы",
        "искатьвсё");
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
