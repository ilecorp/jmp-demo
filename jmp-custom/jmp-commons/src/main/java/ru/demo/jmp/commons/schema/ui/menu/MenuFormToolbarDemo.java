package ru.demo.jmp.commons.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.command.CmdAlertDemo;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSCall;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuFormToolbarDemo extends JMenu {
  public final static MenuFormToolbarDemo INSTANCE = new MenuFormToolbarDemo();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "Form Edit Demo";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        MenuFormToolbarDemo.CmdEnableEdit.INSTANCE,
        CmdAlertDemo.INSTANCE);
  }

  @JModelPart
  public static class CmdEnableEdit extends JCommand {
    public final static CmdEnableEdit INSTANCE = new CmdEnableEdit();

    @Override
    public JSCall resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JSCall("useForm", "jmxActivateEditMode", JSettings.of());
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.enable-edit");
    }

    @Override
    public String resolveIcon(JContext ctx, JRequestParams requestParams) {
      return "../images/jmpFormEdit.svg";
    }
  }
}
