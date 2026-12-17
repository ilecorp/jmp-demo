package ru.demo.jmp.zif.schema.ui.command;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.zif.schema.type.TypeZifModel;
import ru.demo.jmp.zif.schema.ui.table.TableModelDesk;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuPromoteDemoteGeneric;

@JModelPart
public class CmdZifModelsDesk extends JCommand {
  public final static CmdZifModelsDesk INSTANCE = new CmdZifModelsDesk();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(
        TableModelDesk.INSTANCE,
        JTarget.CONTENT,
        MenuActions.INSTANCE,
        null,
        CmdZifModelsDesk.InquiryBranches.INSTANCE,
        JHrefTable.RowSelection.MULTI);
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "zif",
        "ресурсы",
        "объектнаямодель");
  }

  @JModelPart
  public static class MenuActions extends JMenu {
    public final static MenuActions INSTANCE = new MenuActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(
          CmdModelCreate.INSTANCE,
          CmdModelImport.INSTANCE,
          CmdTableRowsRemove.INSTANCE,
          MenuPromoteDemoteGeneric.INSTANCE);
    }
  }

  @JModelPart
  public static class InquiryBranches extends JInquiry {
    public final static InquiryBranches INSTANCE = new InquiryBranches();

    @Override
    public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JQueryObject objectQuery = JQueryObject.builder(Set.of(TypeZifModel.INSTANCE), true)
          .setByRequestMap(requestParams)
          .setMapper(getJSLByTable(requestParams))
          .build();

      return JDomainObject.query(ctx, objectQuery);
    }
  }

}
