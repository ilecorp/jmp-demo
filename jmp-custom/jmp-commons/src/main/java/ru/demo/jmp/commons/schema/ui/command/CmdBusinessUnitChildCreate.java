package ru.demo.jmp.commons.schema.ui.command;

import ru.demo.jmp.commons.schema.policy.PolicyBusinessUnit;
import ru.demo.jmp.commons.schema.type.TypeBusinessUnit;
import ru.demo.jmp.commons.schema.ui.form.FormCompanyUnitCreate;
import ru.demo.jmp.commons.schema.ui.navigator.NaviCompany.MenuUnitCreateActions;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdBusinessUnitChildCreate extends JCommand {
  public final static CmdBusinessUnitChildCreate INSTANCE = new CmdBusinessUnitChildCreate();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefForm(
        FormCompanyUnitCreate.INSTANCE,
        JTarget.RIGHT,
        ctx.getMessage("ru.common.jmp.label.create"),
        null,
        MenuUnitCreateActions.INSTANCE)
        .setMode(JHrefForm.Mode.edit)
        .putRequestParam(JRequestParams.TYPE, TypeBusinessUnit.INSTANCE)
        .putRequestParam(JRequestParams.POLICY, PolicyBusinessUnit.INSTANCE)
        .putRequestParam(JRequestParams.SUB_HEADER, TypeBusinessUnit.INSTANCE.getLabel(ctx));
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.create");
  }

}