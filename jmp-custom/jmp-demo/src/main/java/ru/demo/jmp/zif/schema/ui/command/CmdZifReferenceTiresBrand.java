package ru.demo.jmp.zif.schema.ui.command;

import java.util.List;

import ru.demo.jmp.zif.schema.attribute.AttrTireAcceptablePressure;
import ru.demo.jmp.zif.schema.policy.PolicyReference;
import ru.demo.jmp.zif.schema.type.TypeTireBrand;
import ru.demo.jmp.zif.schema.ui.inquiry.InquiryTiresBrandAll;
import ru.demo.jmp.zif.schema.ui.table.TableTiresBrand;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JRealRange;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateAddRow;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;

@JModelPart
public class CmdZifReferenceTiresBrand extends JCommand {
  public final static CmdZifReferenceTiresBrand INSTANCE = new CmdZifReferenceTiresBrand();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(
        TableTiresBrand.INSTANCE,
        JTarget.CONTENT,
        MenuToolbar.INSTANCE,
        null,
        InquiryTiresBrandAll.INSTANCE,
        JHrefTable.RowSelection.MULTI);
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "zif",
        "шины",
        "справочникшин",
        "каталогшин");
  }

  @JModelPart
  public static class MenuToolbar extends JMenu {
    public final static MenuToolbar INSTANCE = new MenuToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(
          TireBrandCreate.INSTANCE,
          CmdTableRowsRemove.INSTANCE);
    }
  }

  @JModelPart
  public static class TireBrandCreate extends JCommand {
    public final static TireBrandCreate INSTANCE = new TireBrandCreate();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          CmdZifReferenceTiresBrand.FormTireBrandCreate.INSTANCE,
          JTarget.RIGHT,
          ctx.getMessage("ru.common.jmp.label.create"),
          null,
          Actions.INSTANCE)
          .setMode(JHrefForm.Mode.edit)
          .putRequestParam(JRequestParams.TYPE, TypeTireBrand.INSTANCE.getName())
          .putRequestParam(JRequestParams.POLICY, PolicyReference.INSTANCE.getName());
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.create");
    }

    @JModelPart
    public static class Actions extends JMenu {
      public final static Actions INSTANCE = new Actions();

      @Override
      public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
        return List.of(CmdFormSubmitCreateAddRow.INSTANCE);
      }
    }
  }

  @JModelPart
  public static class FormTireBrandCreate extends JForm {
    public final static FormTireBrandCreate INSTANCE = new FormTireBrandCreate();

    @Override
    public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JFields fields = new JFields();

      fields.put(BasicTitle.INSTANCE, JField.builder()
          .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
          .setEditable(true)
          .setRequired(true)
          .setRenderComponent(JField.R.JTextbox));

      fields.put(AttrTireAcceptablePressure.INSTANCE, JField.builder()
          .setLabel(AttrTireAcceptablePressure.INSTANCE.getLabel(ctx))
          .setEditable(true)
          .setRequired(true)
          .setRenderComponent(JField.R.JRealRange)
          .putSetting("min", "0")
          .putSetting("max", "15")
          .putSetting("step", "0.1"));

      return fields;
    }

    @Override
    public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

      JFields fields = requestBody.getSubmitFields();

      fields.ifSingleInputChanged(BasicTitle.INSTANCE, input -> {
        domainObject.changes().setTitle(input.getValue());
      });

      fields.ifMultiInputChanged(AttrTireAcceptablePressure.INSTANCE, input -> {
        JRealRange range = new JRealRange(
            Double.parseDouble(input.get(0).getValue()),
            Double.parseDouble(input.get(1).getValue()));

        domainObject.changes().setAttributeValue(AttrTireAcceptablePressure.INSTANCE, range);
      });

      domainObject.applyChanges(ctx);
    }
  }
}
