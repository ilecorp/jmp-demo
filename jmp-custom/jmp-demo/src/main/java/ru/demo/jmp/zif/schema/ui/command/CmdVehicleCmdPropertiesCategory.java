package ru.demo.jmp.zif.schema.ui.command;

import java.util.List;

import ru.demo.jmp.zif.schema.ui.form.FormVehicleCmdPropertiesCategory;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;

@JModelPart
public class CmdVehicleCmdPropertiesCategory extends JCommand {
  public final static CmdVehicleCmdPropertiesCategory INSTANCE = new CmdVehicleCmdPropertiesCategory();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefForm(FormVehicleCmdPropertiesCategory.INSTANCE, JTarget.CONTENT, null,
        MenuActions.INSTANCE, null);
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.properties");
  }

  @JModelPart
  public static class MenuActions extends JMenu {
    public final static MenuActions INSTANCE = new MenuActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdObjectFormEnableEdit.INSTANCE);
    }
  }
}
