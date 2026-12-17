package ru.demo.jmp.zif.schema.ui.navigator;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.zif.schema.relationship.RelVehicleTire;
import ru.demo.jmp.zif.schema.select.SelectExpandVehicleTires;
import ru.demo.jmp.zif.schema.type.TypeTire;
import ru.demo.jmp.zif.schema.ui.command.CmdVehicleCmdPropertiesCategory;
import ru.demo.jmp.zif.schema.ui.form.FormTireView;
import ru.demo.jmp.zif.schema.ui.form.FormVehicleReplacementCreate;
import ru.demo.jmp.zif.schema.ui.inquiry.InquiryTireReplacementHistoryCategory;
import ru.demo.jmp.zif.schema.ui.table.TableTireReplacementHistoryCategory;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefPortal;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JPolicy.JACS;
import ru.ilecorp.jmp.core.admin.JPortal;
import ru.ilecorp.jmp.core.admin.JQ;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSearch;
import ru.ilecorp.jmp.core.exception.JException;
import ru.ilecorp.jmp.core.schema.basic.BasicReleaseIsLast;
import ru.ilecorp.jmp.core.schema.ui.command.CmdComingSoon;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateRefreshOpener;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFilesCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFullJsonCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectHistoryCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;

@JModelPart
public class NaviDumpTrack extends JMenu {
  public final static NaviDumpTrack INSTANCE = new NaviDumpTrack();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "Categories";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdVehicleCmdPropertiesCategory.INSTANCE,
        NaviDumpTrack.CmdDumpTruckTiresCategory.INSTANCE,
        CmdObjectFilesCategory.INSTANCE,
        CmdObjectHistoryCategory.INSTANCE,
        CmdObjectFullJsonCategory.INSTANCE);
  }

  @JModelPart
  public static class CmdDumpTruckTiresCategory extends JCommand {
    public final static CmdDumpTruckTiresCategory INSTANCE = new CmdDumpTruckTiresCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefPortal(NaviDumpTrack.PortalTiresCategory.INSTANCE, JTarget.CONTENT);

    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.zifdemo.Label.Tires");
    }
  }

  @JModelPart
  public static class PortalTiresCategory extends JPortal {
    public final static PortalTiresCategory INSTANCE = new PortalTiresCategory();

    @Override
    public List<Row> resolveRows(JContext ctx, JRequestParams requestParams) {
      JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

      List<SelectExpandVehicleTires.ConnectionTire> tires = domainObject.expand(ctx,
          Set.of(RelVehicleTire.INSTANCE), Set.of(TypeTire.INSTANCE),
          JDirection.TO,
          1, SelectExpandVehicleTires.ConnectionTire.class,
          null,
          JSearch.builder().and(BasicReleaseIsLast.INSTANCE, JQ.EQ, true).build(),
          0);

      SelectExpandVehicleTires tireFL = tires
          .stream()
          .filter(c -> c.getLocation().equals("FL"))
          .findFirst()
          .orElseThrow(() -> new JException("Не найдено колесо FL"))
          .getRelated();

      SelectExpandVehicleTires tireFR = tires
          .stream()
          .filter(c -> c.getLocation().equals("FR"))
          .findFirst()
          .orElseThrow(() -> new JException("Не найдено колесо FR"))
          .getRelated();

      SelectExpandVehicleTires tireRL = tires
          .stream()
          .filter(c -> c.getLocation().equals("RL"))
          .findFirst()
          .orElseThrow(() -> new JException("Не найдено колесо RL"))
          .getRelated();

      SelectExpandVehicleTires tireRR = tires
          .stream()
          .filter(c -> c.getLocation().equals("RR"))
          .findFirst()
          .orElseThrow(() -> new JException("Не найдено колесо RR"))
          .getRelated();

      return List.of(
          new Row("50%",
              new Channel("50%", JRequestParams.of("tireOID", tireFL.getId().toString(), "tireLocation", "FL"),
                  NaviDumpTrack.CmdTireFL.INSTANCE, NaviDumpTrack.CmdTireReplacementHistory.INSTANCE),
              new Channel("50%", JRequestParams.of("tireOID", tireFR.getId().toString(), "tireLocation", "FR"),
                  NaviDumpTrack.CmdTireFR.INSTANCE,
                  NaviDumpTrack.CmdTireReplacementHistory.INSTANCE)),
          new Row("50%",
              new Channel("50%", JRequestParams.of("tireOID", tireRL.getId().toString(), "tireLocation", "RL"),
                  NaviDumpTrack.CmdTireRL.INSTANCE, NaviDumpTrack.CmdTireReplacementHistory.INSTANCE),
              new Channel("50%", JRequestParams.of("tireOID", tireRR.getId().toString(), "tireLocation", "RR"),
                  CmdComingSoon.INSTANCE)));
    }
  }

  @JModelPart
  public static class CmdTireCommon extends JCommand {
    public final static CmdTireCommon INSTANCE = new CmdTireCommon();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(FormTireView.INSTANCE, JTarget.CONTENT, null,
          MenuFromViewToolbar.INSTANCE, null);
    }
  }

  @JModelPart
  public static class CmdTireFL extends JCommand {
    public final static CmdTireFL INSTANCE = new CmdTireFL();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return NaviDumpTrack.CmdTireCommon.INSTANCE.resolveHref(ctx, requestParams);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.zifdemo.Label.FLTire");
    }
  }

  @JModelPart
  public static class CmdTireFR extends JCommand {
    public final static CmdTireFR INSTANCE = new CmdTireFR();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return NaviDumpTrack.CmdTireCommon.INSTANCE.resolveHref(ctx, requestParams);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.zifdemo.Label.FRTire");
    }
  }

  @JModelPart
  public static class CmdTireRL extends JCommand {
    public final static CmdTireRL INSTANCE = new CmdTireRL();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return NaviDumpTrack.CmdTireCommon.INSTANCE.resolveHref(ctx, requestParams);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.zifdemo.Label.RLTire");
    }
  }

  @JModelPart
  public static class CmdTireReplacementHistory extends JCommand {
    public final static CmdTireReplacementHistory INSTANCE = new CmdTireReplacementHistory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefTable(TableTireReplacementHistoryCategory.INSTANCE, JTarget.CONTENT,
          MenuReplacementHistoryToolbar.INSTANCE,
          null,
          InquiryTireReplacementHistoryCategory.INSTANCE,
          RowSelection.MULTI);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.zifdemo.Label.ReplacementHistory");
    }
  }

  @JModelPart
  public static class MenuFromViewToolbar extends JMenu {
    public final static MenuFromViewToolbar INSTANCE = new MenuFromViewToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdObjectFormEnableEdit.INSTANCE);
    }
  }

  @JModelPart
  public static class MenuReplacementHistoryToolbar extends JMenu {
    public final static MenuReplacementHistoryToolbar INSTANCE = new MenuReplacementHistoryToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(ReplaceCreate.INSTANCE, CmdTableRowsRemove.INSTANCE);
    }

    @Override
    public boolean resolveShow(JContext ctx, JRequestParams requestParams) {
      JDomainObject object = new JDomainObject(requestParams.getRequiredOID());
      return object.checkAccess(ctx, JACS.MODIFY);
    }
  }

  @JModelPart
  public static class ReplaceCreate extends JCommand {
    public final static ReplaceCreate INSTANCE = new ReplaceCreate();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          FormVehicleReplacementCreate.INSTANCE,
          JTarget.RIGHT,
          ctx.getMessage("ru.common.jmp.label.create-release"),
          null,
          MenuReplacementHistoryActions.INSTANCE)
          .setMode(JHrefForm.Mode.edit);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.zifdemo.Label.ReplacementCreate");
    }
  }

  @JModelPart
  public static class MenuReplacementHistoryActions extends JMenu {
    public final static MenuReplacementHistoryActions INSTANCE = new MenuReplacementHistoryActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdFormSubmitCreateRefreshOpener.INSTANCE);
    }
  }
}
