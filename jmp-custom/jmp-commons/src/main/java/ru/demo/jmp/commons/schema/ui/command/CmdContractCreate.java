package ru.demo.jmp.commons.schema.ui.command;

import java.util.List;

import ru.demo.jmp.commons.schema.policy.PolicyContract;
import ru.demo.jmp.commons.schema.type.TypeContract;
import ru.demo.jmp.commons.schema.ui.form.FormContractCreate;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateRefreshOpener;

@JModelPart
public class CmdContractCreate extends JCommand {
  public final static CmdContractCreate INSTANCE = new CmdContractCreate();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefForm(
        FormContractCreate.INSTANCE,
        JTarget.RIGHT,
        ctx.getMessage("ru.common.jmp.label.create"),
        null,
        MenuActions.INSTANCE)
        .setMode(JHrefForm.Mode.edit)
        .putRequestParam(JRequestParams.TYPE, TypeContract.INSTANCE)
        .putRequestParam(JRequestParams.POLICY, PolicyContract.INSTANCE)
        .putRequestParam(JRequestParams.SUB_HEADER, TypeContract.INSTANCE.getLabel(ctx));
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.create");
  }

  @JModelPart
  public static class MenuActions extends JMenu {
    public final static MenuActions INSTANCE = new MenuActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdFormSubmitCreateRefreshOpener.INSTANCE);
    }
  }
}
