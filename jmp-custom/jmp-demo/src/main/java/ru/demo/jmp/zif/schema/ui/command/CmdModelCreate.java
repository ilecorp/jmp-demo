package ru.demo.jmp.zif.schema.ui.command;

import java.util.List;

import ru.demo.jmp.zif.schema.policy.PolicyBranch;
import ru.demo.jmp.zif.schema.type.TypeZifModel;
import ru.demo.jmp.zif.schema.ui.form.FormZifModelCreate;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateOpenAddRow;

@JModelPart
public class CmdModelCreate extends JCommand {
  public final static CmdModelCreate INSTANCE = new CmdModelCreate();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefForm(
        FormZifModelCreate.INSTANCE,
        JTarget.RIGHT,
        ctx.getMessage("ru.common.jmp.label.create"),
        null,
        MenuActions.INSTANCE)
        .setMode(JHrefForm.Mode.edit)
        .putRequestParam(JRequestParams.TYPE, TypeZifModel.INSTANCE.getName())
        .putRequestParam(JRequestParams.POLICY, PolicyBranch.INSTANCE.getName())
        .putRequestParam(JRequestParams.SUB_HEADER, TypeZifModel.INSTANCE.getLabel(ctx));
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
      return List.of(CmdFormSubmitCreateOpenAddRow.INSTANCE);
    }
  }

}
