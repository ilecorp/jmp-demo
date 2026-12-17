package ru.demo.jmp.schema.ui.menu;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefPortal;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JPortal;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdNews;
import ru.ilecorp.jmp.task.schema.command.CmdMyTasks;

@JModelPart
public class MenuMyHome extends JMenu {
  public final static MenuMyHome INSTANCE = new MenuMyHome();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "MyHome";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(MenuMyHome.CmdHomePortal.INSTANCE);
  }

  @JModelPart
  public static class CmdHomePortal extends JCommand {
    public final static CmdHomePortal INSTANCE = new CmdHomePortal();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefPortal(MyHomePortal.INSTANCE, JTarget.CONTENT);
    }
  }

  @JModelPart
  public static class MyHomePortal extends JPortal {
    public final static MyHomePortal INSTANCE = new MyHomePortal();

    @Override
    public List<Row> resolveRows(JContext ctx, JRequestParams requestParams) {
      return List.of(new Row("100%", new Channel("100%", CmdNews.INSTANCE, CmdMyTasks.INSTANCE)));
    }
  }

}