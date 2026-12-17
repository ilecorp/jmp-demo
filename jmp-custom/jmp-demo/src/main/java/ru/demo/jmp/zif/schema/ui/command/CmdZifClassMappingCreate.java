package ru.demo.jmp.zif.schema.ui.command;

import java.util.List;

import ru.demo.jmp.zif.schema.policy.PolicyReference;
import ru.demo.jmp.zif.schema.type.TypeZifClassMapping;
import ru.demo.jmp.zif.schema.ui.form.FormZifClassMappingCreate;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateAddRow;

@JModelPart
public class CmdZifClassMappingCreate extends JCommand {
  public final static CmdZifClassMappingCreate INSTANCE = new CmdZifClassMappingCreate();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefForm(
        FormZifClassMappingCreate.INSTANCE,
        JTarget.RIGHT,
        ctx.getMessage("ru.common.jmp.label.create"),
        null,
        MenuActions.INSTANCE)
        .setMode(JHrefForm.Mode.edit)
        .putRequestParam(JRequestParams.TYPE, TypeZifClassMapping.INSTANCE.getName())
        .putRequestParam(JRequestParams.POLICY, PolicyReference.INSTANCE.getName());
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
      return List.of(CmdFormSubmitCreateAddRow.INSTANCE);
    }
  }

}
