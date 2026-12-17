package ru.demo.jmp.zif.schema.ui.form;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.demo.jmp.zif.schema.relationship.RelClassMapping;
import ru.demo.jmp.zif.schema.ui.command.CmdZifReferenceMapping;
import ru.demo.jmp.zif.schema.ui.inquiry.InquiryMappingsDesk;
import ru.demo.jmp.zif.schema.ui.table.TableZifClassMapping;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JInput.JValue;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormZifBranchView extends JForm {
  public final static FormZifBranchView INSTANCE = new FormZifBranchView();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectZifBranchMapping jsl = new JDomainObject(requestParams.getRequiredOID()).select(ctx, SelectZifBranchMapping.class);

    JFields fields = new JFields();

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue(f -> new JInput(jsl.getTitle())));

    fields.put(BasicDescription.INSTANCE, JField.builder()
        .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextarea)
        .setValue(f -> new JInput(jsl.getDescription())));

    fields.put(RelClassMapping.INSTANCE, JField.builder()
        .setLabel(CmdZifReferenceMapping.INSTANCE.getLabel(ctx))
        .setRenderComponent(JField.R.JChoice)
        .setEditable(true)
        .setRequired(false)
        .setShowClear(true)
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setChoice(new JHrefTable(
            TableZifClassMapping.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryMappingsDesk.INSTANCE,
            JHrefTable.RowSelection.SINGLE))
        .setValue(f -> {
          List<SelectZifBranchMapping.Connection> mappings = jsl.getMapping();
          List<JValue> values = new ArrayList<>();
          for (SelectZifBranchMapping.Connection mapping : mappings) {
            values
                .add(new JValue(mapping.getRelated().getTitle(), mapping.getRelated().getTitle(),
                    mapping.getRelated().getId(),
                    mapping.getId()));
          }

          return new JInput(values);
        }));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

    JFields fields = requestBody.getSubmitFields();

    fields.ifSingleInputChanged(BasicTitle.INSTANCE, input -> {
      domainObject.changes().setTitle(input.getValue());
    });

    fields.ifSingleInputChanged(BasicDescription.INSTANCE, input -> {
      domainObject.changes().setDescription(input.getValue());
    });

    domainObject.applyChanges(ctx);

    requestBody.getSubmitFields().reConnect(ctx, RelClassMapping.INSTANCE, domainObject,
        RelClassMapping.INSTANCE, JDirection.FROM);

  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectZifBranchMapping extends JSelectObject {

    @JSelectBasic(BasicDescription.class)
    private String description;

    @JSelectBasic(BasicTitle.class)
    private String title;

    @JSelectToRelated(RelClassMapping.class)
    private List<Connection> mapping;

    @NoArgsConstructor
    @Getter
    @Setter
    public static class Connection extends JSelectRelatedConnection<SelectMapping> {
    }

    @NoArgsConstructor
    @Getter
    @Setter
    public static class SelectMapping extends JSelectObject {

      @JSelectBasic(BasicTitle.class)
      private String title;

      @JSelectBasic(BasicCode.class)
      private String targetType;

      public JType getTargetJType() {
        return JModel.getRequiredAdminByName(targetType);
      }
    }
  }
}
