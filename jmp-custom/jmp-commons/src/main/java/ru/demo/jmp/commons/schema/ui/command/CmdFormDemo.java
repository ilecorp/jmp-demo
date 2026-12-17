package ru.demo.jmp.commons.schema.ui.command;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.form.FormAllTest;
import ru.demo.jmp.commons.schema.ui.menu.MenuFormToolbarDemo;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuFormActionbarDefault;

@JModelPart
public class CmdFormDemo extends JCommand {
  public final static CmdFormDemo INSTANCE = new CmdFormDemo();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefForm(
        FormAllTest.INSTANCE,
        JTarget.CONTENT,
        "All Fields types",
        MenuFormToolbarDemo.INSTANCE,
        MenuFormActionbarDefault.INSTANCE);
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "TestFormFields";
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "тестоваяформа",
        "тесты");
  }

}
