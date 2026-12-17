package ru.demo.jmp.commons.schema.ui.inquiry;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JInput.JValue;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JQ;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.IJSelect;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.domain.JSearch;
import ru.ilecorp.jmp.core.exception.JBusinessError;
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;
import ru.ilecorp.jmp.core.schema.basic.BasicType;

@JModelPart
public class InquiryObjectSearch extends JInquiry {
  public final static InquiryObjectSearch INSTANCE = new InquiryObjectSearch();

  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JSearch.Builder searchBuilder = JSearch.builder();

    Set<JType> types = new HashSet<>();
    JFields searchFields = requestBody.getSubmitFields();

    searchFields.getOptional(BasicType.INSTANCE).ifPresent((f) -> {
      for (JValue value : f.getValue().getInput()) {
        types.add(JModel.getRequiredAdminByName(value.getValue()));
      }
    });

    // считаем что это глобальный поиск в верхней строке
    if (searchFields.isEmpty() || requestParams.containsKey(JRequestParams.SEARCH_TEXT)) {
      searchFields.getOptional(JRequestParams.SEARCH_TEXT).ifPresentOrElse(
          // если всё же что-то меняли в форме кроме searchText, то берём его из
          // requestParams
          (f) -> {
            if (!f.isClientChanged())
              searchBuilder.andSearchVector(requestParams.get(JRequestParams.SEARCH_TEXT));
          },
          // если в форме не меняли searchText
          () -> {
            searchBuilder.andSearchVector(requestParams.get(JRequestParams.SEARCH_TEXT));
          });

      if (types.isEmpty())
        types.addAll(JModel.getAllTypes());

    }

    if (types.isEmpty()) {
      throw new JBusinessError("ru.common.jmp.error.search.type-field-missing");
    }

    String table = requestParams.getRequiredParam(JRequestParams.TABLE);

    AtomicBoolean subTypes = new AtomicBoolean(true);
    searchFields.getOptional(BasicType.INSTANCE).ifPresent((f) -> {
      subTypes.set("true".equalsIgnoreCase(f.getSettings().get("subTypes")));
    });

    AtomicBoolean lastRelease = new AtomicBoolean(true);
    searchFields.getOptional(BasicRelease.INSTANCE).ifPresent((f) -> {
      lastRelease.set("true".equalsIgnoreCase(f.getSettings().get(JSettings.LAST_RELEASE)));
    });

    AtomicInteger limit = new AtomicInteger(5000);
    AtomicInteger pageSize = new AtomicInteger(500);
    searchFields.getOptional(JField.QUERY_LIMITS).ifPresent((f) -> {
      limit.set(Integer.parseInt(f.getSettings().get(JSettings.LIMIT)));
      pageSize.set(Integer.parseInt(f.getSettings().get(JSettings.PAGE_SIZE)));
    });

    searchFields.ifSingleInputChanged(JRequestParams.SEARCH_TEXT, input -> {
      searchBuilder.andSearchVector(input.getValue());
    });

    buildSearchFields(searchFields, searchBuilder);

    JQueryObject objectQuery = JQueryObject.builder(types, subTypes.get())
        .setByRequestMap(requestParams)
        .setWhere(searchBuilder.build())
        .setLimit(limit.get())
        .setPageSize(pageSize.get())
        .setMapper(((JTable) JModel.getRequiredAdminByName(table)).getRequiredGenericClz())
        .setLastReleaseOnly(lastRelease.get())
        .build();

    return JDomainObject.query(ctx, objectQuery);
  }

  private static void buildSearchFields(JFields searchFields, JSearch.Builder searchBuilder) {
    for (JField field : searchFields.values()) {
      // field.getValue().getInput().size() > 0 не проверяем потому что может быть
      // выбрано is null где нет значений
      if (field.getSearchTerm() != null && field.isClientChanged()) {
        IJSelect select = field.getRequiredSelect();

        List<Object> collection = field.getValue().getInput()
            .stream()
            .map((v) -> select.parseUIValue(v))
            .collect(Collectors.toList());

        String sop = field.getSettings().get("searchOperator");
        switch (sop) {
          case "IN" -> searchBuilder.andIn(select, collection);
          case "NIN" -> searchBuilder.andNotIn(select, collection);
          case "ISN" ->
            searchBuilder.andIsNull(select);
          case "NISN" ->
            searchBuilder.andNotIsNull(select);
          case "BTW" -> {
            if (!collection.isEmpty())
              searchBuilder.andBetween(select, collection.get(0), collection.get(1));
          }
          default -> {
            if (!collection.isEmpty())
              searchBuilder.and(select, JQ.valueOf(sop), collection.get(0));
          }
        }

      }
    }
  }

}
