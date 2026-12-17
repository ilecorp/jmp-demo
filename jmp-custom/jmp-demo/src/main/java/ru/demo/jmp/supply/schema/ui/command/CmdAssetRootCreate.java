package ru.demo.jmp.supply.schema.ui.command;

import java.util.List;

import ru.demo.jmp.supply.schema.policy.PolicyAssetRoot;
import ru.demo.jmp.supply.schema.type.TypeAssetRoot;
import ru.demo.jmp.supply.schema.ui.form.FormAssetRootCreate;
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
public class CmdAssetRootCreate extends JCommand {
  public final static CmdAssetRootCreate INSTANCE = new CmdAssetRootCreate();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefForm(
        FormAssetRootCreate.INSTANCE,
        JTarget.RIGHT,
        ctx.getMessage("ru.common.jmp.label.create"),
        null,
        CmdAssetRootCreate.MenuActions.INSTANCE)
        .setMode(JHrefForm.Mode.edit)
        .putRequestParam(JRequestParams.TYPE, TypeAssetRoot.INSTANCE.getName())
        .putRequestParam(JRequestParams.POLICY, PolicyAssetRoot.INSTANCE.getName())
        .putRequestParam(JRequestParams.SUB_HEADER, TypeAssetRoot.INSTANCE.getLabel(ctx));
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
