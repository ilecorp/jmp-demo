package ru.demo.jmp.td.schema.ui.navigator;

import java.util.List;

import ru.demo.jmp.td.schema.ui.form.FormDocumentView;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFilesCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFullJsonCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectHistoryCategory;

@JModelPart
public class NaviDocument extends JMenu {
  public final static NaviDocument INSTANCE = new NaviDocument();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "Categories";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdPropertiesCategory.INSTANCE,
        CmdObjectFilesCategory.INSTANCE,
        CmdObjectHistoryCategory.INSTANCE,
        CmdObjectFullJsonCategory.INSTANCE);
  }

  @JModelPart
  public static class CmdPropertiesCategory extends JCommand {
    public final static CmdPropertiesCategory INSTANCE = new CmdPropertiesCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(FormDocumentView.INSTANCE, JTarget.CONTENT, null,
          MenuPropertiesToolbar.INSTANCE, null);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.properties");
    }
  }

  @JModelPart
  public static class MenuPropertiesToolbar extends JMenu {
    public final static MenuPropertiesToolbar INSTANCE = new MenuPropertiesToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdObjectFormEnableEdit.INSTANCE);
    }
  }
}
