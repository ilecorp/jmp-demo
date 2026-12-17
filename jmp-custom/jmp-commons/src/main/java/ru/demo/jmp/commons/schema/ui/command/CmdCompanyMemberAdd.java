package ru.demo.jmp.commons.schema.ui.command;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.form.FormCompanyMemberAdd;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSCall;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdCompanyMemberAdd extends JCommand {
  public final static CmdCompanyMemberAdd INSTANCE = new CmdCompanyMemberAdd();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefForm(
        FormCompanyMemberAdd.INSTANCE,
        JTarget.RIGHT,
        ctx.getMessage("ru.common.jmp.label.add"),
        null,
        MenuActions.INSTANCE)
        .setMode(JHrefForm.Mode.edit)
        .putRequestParam(JRequestParams.OID, requestParams.getRequiredOID().toString())
        .putRequestParam(JRequestParams.SUB_HEADER, ctx.getMessage("ru.common.jmp.label.user"));
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.add");
  }

  @JModelPart
  public static class MenuActions extends JMenu {
    public final static MenuActions INSTANCE = new MenuActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(Submit.INSTANCE);
    }
  }

  @JModelPart
  public static class Submit extends JCommand {
    public final static Submit INSTANCE = new Submit();

    @Override
    public JSCall resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JSCall("useForm", "jmxFormSubmitWithSettings", JSettings.of());
    }

    @Override
    public JSettings resolveSettings(JContext ctx, JRequestParams requestParams) {
      return JSettings.of(
          "openNavigator", "false",
          "addNewRow", "false",
          "refreshOpener", "true");
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.add");
    }
  }
}
