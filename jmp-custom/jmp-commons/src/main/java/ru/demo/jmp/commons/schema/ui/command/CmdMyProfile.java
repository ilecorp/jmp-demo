package ru.demo.jmp.commons.schema.ui.command;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.form.FormProfileView;
import ru.demo.jmp.commons.schema.ui.menu.MenuMyProfileActions;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdMyProfile extends JCommand {
  public final static CmdMyProfile INSTANCE = new CmdMyProfile();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefForm(
        FormProfileView.INSTANCE,
        JTarget.TOP,
        ctx.getMessage("ru.common.jmp.label.my-profile"),
        MenuMyProfileActions.INSTANCE,
        null).putRequestParam(JRequestParams.OID, ctx.getId().toString());
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "мойпрофиль",
        "моинастройки");
  }

}
