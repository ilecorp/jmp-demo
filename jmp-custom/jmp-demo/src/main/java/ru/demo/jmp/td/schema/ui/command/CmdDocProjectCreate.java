package ru.demo.jmp.td.schema.ui.command;

import java.util.List;

import ru.demo.jmp.td.schema.policy.PolicyProject2;
import ru.demo.jmp.td.schema.type.TypeDocProject;
import ru.demo.jmp.td.schema.ui.form.FormDocProjectCreate;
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
public class CmdDocProjectCreate extends JCommand {
  public final static CmdDocProjectCreate INSTANCE = new CmdDocProjectCreate();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefForm(
        FormDocProjectCreate.INSTANCE,
        JTarget.RIGHT,
        ctx.getMessage("ru.common.jmp.label.create"),
        null,
        MenuActions.INSTANCE)
        .setMode(JHrefForm.Mode.edit)
        .putRequestParam(JRequestParams.TYPE, TypeDocProject.INSTANCE.getName())
        .putRequestParam(JRequestParams.POLICY, PolicyProject2.INSTANCE.getName())
        .putRequestParam(JRequestParams.SUB_HEADER, TypeDocProject.INSTANCE.getLabel(ctx));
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
