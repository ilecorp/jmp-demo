package ru.demo.jmp.zif.utils;

import java.util.List;
import java.util.UUID;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Service("zifOMClient")
@Slf4j
@RequiredArgsConstructor
public class ZifOMClient {

  private final RestTemplate externalServiceRestTemplate;

  /**
   * Извлечь все объекты модели. Абсолютно все.
   * 
   * @param modelId идентификатор модели
   * @return коллекция объектов
   */
  public DTOObjects getAllObjectsList(UUID modelId) {
    String url = "/zif-om-object/objects?modelId={modelId}";

    ResponseEntity<DTOObjects> response = externalServiceRestTemplate.exchange(
        url,
        HttpMethod.GET,
        HttpEntity.EMPTY,
        DTOObjects.class,
        modelId.toString());

    return response.getBody();
  }

  /**
   * Извлечь свойства объекта по указанному primitiveId
   * 
   * @param objectId    идентификатор объекта
   * @param primitiveId идентификатор примитива свойства
   * @return коллекция свойств
   */
  public DTOProperties getObjectProperties(UUID objectId, UUID primitiveId) {
    String url = "/zif-om-object/properties?objectId={objectId}&primitiveIds={primitiveId}";

    ResponseEntity<DTOProperties> response = externalServiceRestTemplate.exchange(
        url,
        HttpMethod.GET,
        HttpEntity.EMPTY,
        DTOProperties.class,
        objectId.toString(),
        primitiveId.toString());

    return response.getBody();
  }

  /**
   * Извлечь значения свойств по указанному propertyId
   * 
   * @param propertyId идентификатор свойства
   * @return
   */
  public List<DTOPropertyValue> getPropertyValues(UUID propertyId) {
    String url = "/zif-om-properties-view/properties?propIdArray={propertyId}";

    ResponseEntity<List<DTOPropertyValue>> response = externalServiceRestTemplate.exchange(
        url,
        HttpMethod.GET,
        HttpEntity.EMPTY,
        new ParameterizedTypeReference<>() {
        },
        propertyId.toString());

    return response.getBody();
  }

  /**
   * Извлечь значение свойства объекта
   * 
   * @param objectId    идентификатор объекта
   * @param primitiveId идентификатор примитива свойства
   * @return значение
   */
  public String getObjectPropertyValue(UUID objectId, UUID primitiveId) {
    log.info("Request object {} properties by primitive {}", objectId, primitiveId);
    DTOProperties zifProperties = this.getObjectProperties(objectId, primitiveId);

    if (zifProperties.getContent().isEmpty())
      return "";

    DTOProperty zifProperty = zifProperties.getContent().get(0);
    log.info("Request property value: {}", zifProperty.getId());
    List<DTOPropertyValue> propertyValues = this.getPropertyValues(zifProperty.getId());

    return propertyValues.get(0).getValue();
  }

  @Getter
  @Setter
  @NoArgsConstructor
  public static final class DTOObjects {
    private List<DTOObject> content;
  }

  @Data
  @NoArgsConstructor
  public static final class DTOObject {
    private UUID id;
    private UUID parentid;
    private UUID classId;
    private String name;
  }

  @Getter
  @Setter
  @NoArgsConstructor
  public static final class DTOProperties {
    private List<DTOProperty> content;
  }

  @Data
  @NoArgsConstructor
  public static final class DTOProperty {
    private UUID id;
    private String name;
  }

  @Data
  @NoArgsConstructor
  public static final class DTOPropertyValue {
    private UUID id;
    private String name;
    private String value;
  }
}