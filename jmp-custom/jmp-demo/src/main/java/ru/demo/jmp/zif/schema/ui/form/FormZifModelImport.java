package ru.demo.jmp.zif.schema.ui.form;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import lombok.extern.slf4j.Slf4j;
import ru.demo.jmp.zif.schema.policy.PolicyBranch;
import ru.demo.jmp.zif.schema.policy.PolicyVehicle;
import ru.demo.jmp.zif.schema.relationship.RelBranchChild;
import ru.demo.jmp.zif.schema.relationship.RelBranchVehicle;
import ru.demo.jmp.zif.schema.type.TypeZifBranch;
import ru.demo.jmp.zif.schema.type.TypeZifModel;
import ru.demo.jmp.zif.utils.ZifOMClient;
import ru.demo.jmp.zif.utils.ZifOMClient.DTOObject;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.datatransfer.JFormCreateRSDto;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.SelectObjectBasics;
import ru.ilecorp.jmp.core.domain.SelectRelatedConnectionDefault;
import ru.ilecorp.jmp.core.schema.basic.BasicID;

@Slf4j

@JModelPart
public class FormZifModelImport extends JForm {
  public final static FormZifModelImport INSTANCE = new FormZifModelImport();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicID.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.zifdemo.Label.ModelUUID"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    ZifOMClient zifOMClient = ctx.services().getBean(ZifOMClient.class);

    JDomainObject modelDO = new JDomainObject(requestParams.getRequiredOID());

    ZifOMClient.DTOObjects dtoResponse = zifOMClient.getAllObjectsList(modelDO.getId());
    List<ZifOMClient.DTOObject> dtoObjects = dtoResponse.getContent();

    log.info("ZifObjects for create: {}", dtoObjects.size());

    for (DTOObject dtoObject : dtoObjects) {
      JDomainObject domainObject = new JDomainObject(dtoObject.getId());
      domainObject.changes().setTitle(dtoObject.getName());

      JType targetType = TypeZifBranch.INSTANCE;
      JPolicy targetPolicy = PolicyBranch.INSTANCE;

      List<SelectRelatedConnectionDefault> connections = new ArrayList<>();
      if (domainObject.exists(ctx)) {
        log.trace("ZifObject {} exists. Nothing create.", dtoObject.getName());
        domainObject.applyBasics(ctx);

        connections = domainObject.selectFromConnections(ctx, Set.of(TypeZifBranch.INSTANCE, TypeZifModel.INSTANCE),
            Set.of(RelBranchChild.INSTANCE, RelBranchVehicle.INSTANCE), 0);
      } else {
        if (dtoObject.getClassId() != null) {
          JDomainObject mappingDO = new JDomainObject(dtoObject.getClassId());
          if (mappingDO.exists(ctx)) {
            SelectObjectBasics basics = mappingDO.selectBasics(ctx);

            JType mappingType = JModel.getRequiredAdminByName(basics.getCode());
            targetType = mappingType;
            targetPolicy = PolicyVehicle.INSTANCE;
          }
        }

        log.info("Create ZifObject: {} {}", dtoObject.getId(), dtoObject.getName());
        domainObject.create(ctx, targetType, targetPolicy);
      }

      if (connections.isEmpty()) {
        if (dtoObject.getParentid() == null) {
          new JDomainConnection().create(ctx, RelBranchChild.INSTANCE, modelDO,
              domainObject);
        } else {
          JDomainObject parentDO = new JDomainObject(dtoObject.getParentid());
          if (!parentDO.exists(ctx)) {
            log.info("Create empty parent ZifObject: {}", dtoObject.getParentid());
            parentDO.create(ctx, TypeZifBranch.INSTANCE, PolicyBranch.INSTANCE);
          }

          if (dtoObject.getName().toLowerCase().startsWith("самосвал"))

            log.info("Create connection between: {} and ZifObject {}", dtoObject.getParentid(), dtoObject.getName());
          new JDomainConnection().create(ctx,
              targetType == TypeZifBranch.INSTANCE ? RelBranchChild.INSTANCE : RelBranchVehicle.INSTANCE, parentDO,
              domainObject);
        }
      }
    }
  }

  @Override
  public JFormCreateRSDto create(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JType type = JModel.getRequiredAdminByName(requestBody.getRequestParams().getRequiredParam(JRequestParams.TYPE));
    JPolicy policy = JModel
        .getRequiredAdminByName(requestBody.getRequestParams().getRequiredParam(JRequestParams.POLICY));

    String modelId = requestBody.getSubmitFields().getOptional(BasicID.INSTANCE).get().getValue().getInput().get(0)
        .getValue();
    JDomainObject domainObject = new JDomainObject(UUID.fromString(modelId));

    domainObject.create(ctx, type, policy);

    requestParams.put(JRequestParams.OID, domainObject.getId().toString());

    doSubmit(ctx, requestParams, requestBody);

    return new JFormCreateRSDto(domainObject);
  }
}
