/*
 * Copyright (c) Meta Platforms, Inc. and affiliates.
 * All rights reserved.
 *
 * This source code is licensed under the license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.facebook.ads.sdk;

import java.io.File;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.common.base.Function;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import com.facebook.ads.sdk.APIException.MalformedResponseException;

/**
 * This class is auto-generated.
 *
 * For any issues or feature requests related to this class, please let us know
 * on github and we'll fix in our codegen framework. We'll not be able to accept
 * pull request for this class.
 *
 */
public class ProductCatalogFlightItem extends APINode {
  @SerializedName("id")
  private String mId = null;
  protected static Gson gson = null;

  public ProductCatalogFlightItem() {
  }

  public String getId() {
    return getFieldId().toString();
  }
  public static ProductCatalogFlightItem loadJSON(String json, APIContext context, String header) {
    ProductCatalogFlightItem productCatalogFlightItem = getGson().fromJson(json, ProductCatalogFlightItem.class);
    if (context.isDebug()) {
      JsonParser parser = new JsonParser();
      JsonElement o1 = parser.parse(json);
      JsonElement o2 = parser.parse(productCatalogFlightItem.toString());
      if (o1.getAsJsonObject().get("__fb_trace_id__") != null) {
        o2.getAsJsonObject().add("__fb_trace_id__", o1.getAsJsonObject().get("__fb_trace_id__"));
      }
      if (!o1.equals(o2)) {
        context.log("[Warning] When parsing response, object is not consistent with JSON:");
        context.log("[JSON]" + o1);
        context.log("[Object]" + o2);
      }
    }
    productCatalogFlightItem.context = context;
    productCatalogFlightItem.rawValue = json;
    productCatalogFlightItem.header = header;
    return productCatalogFlightItem;
  }

  public static APINodeList<ProductCatalogFlightItem> parseResponse(String json, APIContext context, APIRequest request, String header) throws MalformedResponseException {
    APINodeList<ProductCatalogFlightItem> productCatalogFlightItems = new APINodeList<ProductCatalogFlightItem>(request, json, header);
    JsonArray arr;
    JsonObject obj;
    JsonParser parser = new JsonParser();
    Exception exception = null;
    try{
      JsonElement result = parser.parse(json);
      if (result.isJsonArray()) {
        // First, check if it's a pure JSON Array
        arr = result.getAsJsonArray();
        for (int i = 0; i < arr.size(); i++) {
          productCatalogFlightItems.add(loadJSON(arr.get(i).getAsJsonObject().toString(), context, header));
        };
        return productCatalogFlightItems;
      } else if (result.isJsonObject()) {
        obj = result.getAsJsonObject();
        if (obj.has("data")) {
          if (obj.has("paging")) {
            JsonObject paging = obj.get("paging").getAsJsonObject();
            if (paging.has("cursors")) {
                JsonObject cursors = paging.get("cursors").getAsJsonObject();
                String before = cursors.has("before") ? cursors.get("before").getAsString() : null;
                String after = cursors.has("after") ? cursors.get("after").getAsString() : null;
                productCatalogFlightItems.setCursors(before, after);
            }
            String previous = paging.has("previous") ? paging.get("previous").getAsString() : null;
            String next = paging.has("next") ? paging.get("next").getAsString() : null;
            productCatalogFlightItems.setPaging(previous, next);
            if (context.hasAppSecret()) {
              productCatalogFlightItems.setAppSecret(context.getAppSecretProof());
            }
          }
          if (obj.get("data").isJsonArray()) {
            // Second, check if it's a JSON array with "data"
            arr = obj.get("data").getAsJsonArray();
            for (int i = 0; i < arr.size(); i++) {
              productCatalogFlightItems.add(loadJSON(arr.get(i).getAsJsonObject().toString(), context, header));
            };
          } else if (obj.get("data").isJsonObject()) {
            // Third, check if it's a JSON object with "data"
            obj = obj.get("data").getAsJsonObject();
            boolean isRedownload = false;
            for (String s : new String[]{"campaigns", "adsets", "ads"}) {
              if (obj.has(s)) {
                isRedownload = true;
                obj = obj.getAsJsonObject(s);
                for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
                  productCatalogFlightItems.add(loadJSON(entry.getValue().toString(), context, header));
                }
                break;
              }
            }
            if (!isRedownload) {
              productCatalogFlightItems.add(loadJSON(obj.toString(), context, header));
            }
          }
          return productCatalogFlightItems;
        } else if (obj.has("images")) {
          // Fourth, check if it's a map of image objects
          obj = obj.get("images").getAsJsonObject();
          for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
              productCatalogFlightItems.add(loadJSON(entry.getValue().toString(), context, header));
          }
          return productCatalogFlightItems;
        } else {
          // Fifth, check if it's an array of objects indexed by id
          boolean isIdIndexedArray = true;
          for (Map.Entry entry : obj.entrySet()) {
            String key = (String) entry.getKey();
            if (key.equals("__fb_trace_id__")) {
              continue;
            }
            JsonElement value = (JsonElement) entry.getValue();
            if (
              value != null &&
              value.isJsonObject() &&
              value.getAsJsonObject().has("id") &&
              value.getAsJsonObject().get("id") != null &&
              value.getAsJsonObject().get("id").getAsString().equals(key)
            ) {
              productCatalogFlightItems.add(loadJSON(value.toString(), context, header));
            } else {
              isIdIndexedArray = false;
              break;
            }
          }
          if (isIdIndexedArray) {
            return productCatalogFlightItems;
          }

          // Sixth, check if it's pure JsonObject
          productCatalogFlightItems.clear();
          productCatalogFlightItems.add(loadJSON(json, context, header));
          return productCatalogFlightItems;
        }
      }
    } catch (Exception e) {
      exception = e;
    }
    throw new MalformedResponseException(
      "Invalid response string: " + json,
      exception
    );
  }

  @Override
  public APIContext getContext() {
    return context;
  }

  @Override
  public void setContext(APIContext context) {
    this.context = context;
  }

  @Override
  public String toString() {
    return getGson().toJson(this);
  }

  public APIRequestGenget genget() {
    return new APIRequestGenget(this.getId(), context);
  }


  public String getFieldId() {
    return mId;
  }

  public ProductCatalogFlightItem setFieldId(String value) {
    this.mId = value;
    return this;
  }



  public static class APIRequestGenget extends APIRequest<ProductCatalogFlightItemGet> {

    APINodeList<ProductCatalogFlightItemGet> lastResponse = null;
    @Override
    public APINodeList<ProductCatalogFlightItemGet> getLastResponse() {
      return lastResponse;
    }
    public static final String[] PARAMS = {
      "display_format",
    };

    public static final String[] FIELDS = {
      "applinks",
      "capabilities",
      "capabilities_disabled_by_user",
      "capabilities_rendering_catalog_manager",
      "catalog_item_overrides",
      "channels_to_integrity_status",
      "currency",
      "custom_label_0",
      "custom_label_1",
      "custom_label_2",
      "custom_label_3",
      "custom_label_4",
      "custom_number_0",
      "custom_number_1",
      "custom_number_2",
      "custom_number_3",
      "custom_number_4",
      "default_country",
      "default_language_locale",
      "description",
      "destination_airport",
      "destination_city",
      "enabled_capability_to_review_status",
      "flight_id",
      "id",
      "image_fetch_status",
      "images",
      "is_blackholed",
      "oneway_currency",
      "oneway_price",
      "origin_airport",
      "origin_city",
      "override_details",
      "price",
      "priority",
      "product_feed",
      "product_priority_0",
      "product_priority_1",
      "product_priority_2",
      "product_priority_3",
      "product_priority_4",
      "sanitized_images",
      "sanitized_previews",
      "tags",
      "unit_price",
      "url",
      "url_shimmed",
      "validation_errors",
      "videos_metadata",
      "visibility",
    };

    @Override
    public APINodeList<ProductCatalogFlightItemGet> parseResponse(String response, String header) throws APIException {
      return ProductCatalogFlightItemGet.parseResponse(response, getContext(), this, header);
    }

    @Override
    public APINodeList<ProductCatalogFlightItemGet> execute() throws APIException {
      return execute(new HashMap<String, Object>());
    }

    @Override
    public APINodeList<ProductCatalogFlightItemGet> execute(Map<String, Object> extraParams) throws APIException {
      ResponseWrapper rw = executeInternal(extraParams);
      lastResponse = parseResponse(rw.getBody(),rw.getHeader());
      return lastResponse;
    }

    public ListenableFuture<APINodeList<ProductCatalogFlightItemGet>> executeAsync() throws APIException {
      return executeAsync(new HashMap<String, Object>());
    };

    public ListenableFuture<APINodeList<ProductCatalogFlightItemGet>> executeAsync(Map<String, Object> extraParams) throws APIException {
      return Futures.transform(
        executeAsyncInternal(extraParams),
        new Function<ResponseWrapper, APINodeList<ProductCatalogFlightItemGet>>() {
           public APINodeList<ProductCatalogFlightItemGet> apply(ResponseWrapper result) {
             try {
               return APIRequestGenget.this.parseResponse(result.getBody(), result.getHeader());
             } catch (Exception e) {
               throw new RuntimeException(e);
             }
           }
         },
         MoreExecutors.directExecutor()
      );
    };

    public APIRequestGenget(String nodeId, APIContext context) {
      super(context, nodeId, "/", "GET", Arrays.asList(PARAMS));
    }

    @Override
    public APIRequestGenget setParam(String param, Object value) {
      setParamInternal(param, value);
      return this;
    }

    @Override
    public APIRequestGenget setParams(Map<String, Object> params) {
      setParamsInternal(params);
      return this;
    }


    public APIRequestGenget setDisplayFormat (ProductCatalogFlightItemGet.EnumDisplayFormat displayFormat) {
      this.setParam("display_format", displayFormat);
      return this;
    }
    public APIRequestGenget setDisplayFormat (String displayFormat) {
      this.setParam("display_format", displayFormat);
      return this;
    }

    public APIRequestGenget requestAllFields () {
      return this.requestAllFields(true);
    }

    public APIRequestGenget requestAllFields (boolean value) {
      for (String field : FIELDS) {
        this.requestField(field, value);
      }
      return this;
    }

    @Override
    public APIRequestGenget requestFields (List<String> fields) {
      return this.requestFields(fields, true);
    }

    @Override
    public APIRequestGenget requestFields (List<String> fields, boolean value) {
      for (String field : fields) {
        this.requestField(field, value);
      }
      return this;
    }

    @Override
    public APIRequestGenget requestField (String field) {
      this.requestField(field, true);
      return this;
    }

    @Override
    public APIRequestGenget requestField (String field, boolean value) {
      this.requestFieldInternal(field, value);
      return this;
    }

    public APIRequestGenget requestApplinksField () {
      return this.requestApplinksField(true);
    }
    public APIRequestGenget requestApplinksField (boolean value) {
      this.requestField("applinks", value);
      return this;
    }
    public APIRequestGenget requestCapabilitiesField () {
      return this.requestCapabilitiesField(true);
    }
    public APIRequestGenget requestCapabilitiesField (boolean value) {
      this.requestField("capabilities", value);
      return this;
    }
    public APIRequestGenget requestCapabilitiesDisabledByUserField () {
      return this.requestCapabilitiesDisabledByUserField(true);
    }
    public APIRequestGenget requestCapabilitiesDisabledByUserField (boolean value) {
      this.requestField("capabilities_disabled_by_user", value);
      return this;
    }
    public APIRequestGenget requestCapabilitiesRenderingCatalogManagerField () {
      return this.requestCapabilitiesRenderingCatalogManagerField(true);
    }
    public APIRequestGenget requestCapabilitiesRenderingCatalogManagerField (boolean value) {
      this.requestField("capabilities_rendering_catalog_manager", value);
      return this;
    }
    public APIRequestGenget requestCatalogItemOverridesField () {
      return this.requestCatalogItemOverridesField(true);
    }
    public APIRequestGenget requestCatalogItemOverridesField (boolean value) {
      this.requestField("catalog_item_overrides", value);
      return this;
    }
    public APIRequestGenget requestChannelsToIntegrityStatusField () {
      return this.requestChannelsToIntegrityStatusField(true);
    }
    public APIRequestGenget requestChannelsToIntegrityStatusField (boolean value) {
      this.requestField("channels_to_integrity_status", value);
      return this;
    }
    public APIRequestGenget requestCurrencyField () {
      return this.requestCurrencyField(true);
    }
    public APIRequestGenget requestCurrencyField (boolean value) {
      this.requestField("currency", value);
      return this;
    }
    public APIRequestGenget requestCustomLabel0Field () {
      return this.requestCustomLabel0Field(true);
    }
    public APIRequestGenget requestCustomLabel0Field (boolean value) {
      this.requestField("custom_label_0", value);
      return this;
    }
    public APIRequestGenget requestCustomLabel1Field () {
      return this.requestCustomLabel1Field(true);
    }
    public APIRequestGenget requestCustomLabel1Field (boolean value) {
      this.requestField("custom_label_1", value);
      return this;
    }
    public APIRequestGenget requestCustomLabel2Field () {
      return this.requestCustomLabel2Field(true);
    }
    public APIRequestGenget requestCustomLabel2Field (boolean value) {
      this.requestField("custom_label_2", value);
      return this;
    }
    public APIRequestGenget requestCustomLabel3Field () {
      return this.requestCustomLabel3Field(true);
    }
    public APIRequestGenget requestCustomLabel3Field (boolean value) {
      this.requestField("custom_label_3", value);
      return this;
    }
    public APIRequestGenget requestCustomLabel4Field () {
      return this.requestCustomLabel4Field(true);
    }
    public APIRequestGenget requestCustomLabel4Field (boolean value) {
      this.requestField("custom_label_4", value);
      return this;
    }
    public APIRequestGenget requestCustomNumber0Field () {
      return this.requestCustomNumber0Field(true);
    }
    public APIRequestGenget requestCustomNumber0Field (boolean value) {
      this.requestField("custom_number_0", value);
      return this;
    }
    public APIRequestGenget requestCustomNumber1Field () {
      return this.requestCustomNumber1Field(true);
    }
    public APIRequestGenget requestCustomNumber1Field (boolean value) {
      this.requestField("custom_number_1", value);
      return this;
    }
    public APIRequestGenget requestCustomNumber2Field () {
      return this.requestCustomNumber2Field(true);
    }
    public APIRequestGenget requestCustomNumber2Field (boolean value) {
      this.requestField("custom_number_2", value);
      return this;
    }
    public APIRequestGenget requestCustomNumber3Field () {
      return this.requestCustomNumber3Field(true);
    }
    public APIRequestGenget requestCustomNumber3Field (boolean value) {
      this.requestField("custom_number_3", value);
      return this;
    }
    public APIRequestGenget requestCustomNumber4Field () {
      return this.requestCustomNumber4Field(true);
    }
    public APIRequestGenget requestCustomNumber4Field (boolean value) {
      this.requestField("custom_number_4", value);
      return this;
    }
    public APIRequestGenget requestDefaultCountryField () {
      return this.requestDefaultCountryField(true);
    }
    public APIRequestGenget requestDefaultCountryField (boolean value) {
      this.requestField("default_country", value);
      return this;
    }
    public APIRequestGenget requestDefaultLanguageLocaleField () {
      return this.requestDefaultLanguageLocaleField(true);
    }
    public APIRequestGenget requestDefaultLanguageLocaleField (boolean value) {
      this.requestField("default_language_locale", value);
      return this;
    }
    public APIRequestGenget requestDescriptionField () {
      return this.requestDescriptionField(true);
    }
    public APIRequestGenget requestDescriptionField (boolean value) {
      this.requestField("description", value);
      return this;
    }
    public APIRequestGenget requestDestinationAirportField () {
      return this.requestDestinationAirportField(true);
    }
    public APIRequestGenget requestDestinationAirportField (boolean value) {
      this.requestField("destination_airport", value);
      return this;
    }
    public APIRequestGenget requestDestinationCityField () {
      return this.requestDestinationCityField(true);
    }
    public APIRequestGenget requestDestinationCityField (boolean value) {
      this.requestField("destination_city", value);
      return this;
    }
    public APIRequestGenget requestEnabledCapabilityToReviewStatusField () {
      return this.requestEnabledCapabilityToReviewStatusField(true);
    }
    public APIRequestGenget requestEnabledCapabilityToReviewStatusField (boolean value) {
      this.requestField("enabled_capability_to_review_status", value);
      return this;
    }
    public APIRequestGenget requestFlightIdField () {
      return this.requestFlightIdField(true);
    }
    public APIRequestGenget requestFlightIdField (boolean value) {
      this.requestField("flight_id", value);
      return this;
    }
    public APIRequestGenget requestIdField () {
      return this.requestIdField(true);
    }
    public APIRequestGenget requestIdField (boolean value) {
      this.requestField("id", value);
      return this;
    }
    public APIRequestGenget requestImageFetchStatusField () {
      return this.requestImageFetchStatusField(true);
    }
    public APIRequestGenget requestImageFetchStatusField (boolean value) {
      this.requestField("image_fetch_status", value);
      return this;
    }
    public APIRequestGenget requestImagesField () {
      return this.requestImagesField(true);
    }
    public APIRequestGenget requestImagesField (boolean value) {
      this.requestField("images", value);
      return this;
    }
    public APIRequestGenget requestIsBlackholedField () {
      return this.requestIsBlackholedField(true);
    }
    public APIRequestGenget requestIsBlackholedField (boolean value) {
      this.requestField("is_blackholed", value);
      return this;
    }
    public APIRequestGenget requestOnewayCurrencyField () {
      return this.requestOnewayCurrencyField(true);
    }
    public APIRequestGenget requestOnewayCurrencyField (boolean value) {
      this.requestField("oneway_currency", value);
      return this;
    }
    public APIRequestGenget requestOnewayPriceField () {
      return this.requestOnewayPriceField(true);
    }
    public APIRequestGenget requestOnewayPriceField (boolean value) {
      this.requestField("oneway_price", value);
      return this;
    }
    public APIRequestGenget requestOriginAirportField () {
      return this.requestOriginAirportField(true);
    }
    public APIRequestGenget requestOriginAirportField (boolean value) {
      this.requestField("origin_airport", value);
      return this;
    }
    public APIRequestGenget requestOriginCityField () {
      return this.requestOriginCityField(true);
    }
    public APIRequestGenget requestOriginCityField (boolean value) {
      this.requestField("origin_city", value);
      return this;
    }
    public APIRequestGenget requestOverrideDetailsField () {
      return this.requestOverrideDetailsField(true);
    }
    public APIRequestGenget requestOverrideDetailsField (boolean value) {
      this.requestField("override_details", value);
      return this;
    }
    public APIRequestGenget requestPriceField () {
      return this.requestPriceField(true);
    }
    public APIRequestGenget requestPriceField (boolean value) {
      this.requestField("price", value);
      return this;
    }
    public APIRequestGenget requestPriorityField () {
      return this.requestPriorityField(true);
    }
    public APIRequestGenget requestPriorityField (boolean value) {
      this.requestField("priority", value);
      return this;
    }
    public APIRequestGenget requestProductFeedField () {
      return this.requestProductFeedField(true);
    }
    public APIRequestGenget requestProductFeedField (boolean value) {
      this.requestField("product_feed", value);
      return this;
    }
    public APIRequestGenget requestProductPriority0Field () {
      return this.requestProductPriority0Field(true);
    }
    public APIRequestGenget requestProductPriority0Field (boolean value) {
      this.requestField("product_priority_0", value);
      return this;
    }
    public APIRequestGenget requestProductPriority1Field () {
      return this.requestProductPriority1Field(true);
    }
    public APIRequestGenget requestProductPriority1Field (boolean value) {
      this.requestField("product_priority_1", value);
      return this;
    }
    public APIRequestGenget requestProductPriority2Field () {
      return this.requestProductPriority2Field(true);
    }
    public APIRequestGenget requestProductPriority2Field (boolean value) {
      this.requestField("product_priority_2", value);
      return this;
    }
    public APIRequestGenget requestProductPriority3Field () {
      return this.requestProductPriority3Field(true);
    }
    public APIRequestGenget requestProductPriority3Field (boolean value) {
      this.requestField("product_priority_3", value);
      return this;
    }
    public APIRequestGenget requestProductPriority4Field () {
      return this.requestProductPriority4Field(true);
    }
    public APIRequestGenget requestProductPriority4Field (boolean value) {
      this.requestField("product_priority_4", value);
      return this;
    }
    public APIRequestGenget requestSanitizedImagesField () {
      return this.requestSanitizedImagesField(true);
    }
    public APIRequestGenget requestSanitizedImagesField (boolean value) {
      this.requestField("sanitized_images", value);
      return this;
    }
    public APIRequestGenget requestSanitizedPreviewsField () {
      return this.requestSanitizedPreviewsField(true);
    }
    public APIRequestGenget requestSanitizedPreviewsField (boolean value) {
      this.requestField("sanitized_previews", value);
      return this;
    }
    public APIRequestGenget requestTagsField () {
      return this.requestTagsField(true);
    }
    public APIRequestGenget requestTagsField (boolean value) {
      this.requestField("tags", value);
      return this;
    }
    public APIRequestGenget requestUnitPriceField () {
      return this.requestUnitPriceField(true);
    }
    public APIRequestGenget requestUnitPriceField (boolean value) {
      this.requestField("unit_price", value);
      return this;
    }
    public APIRequestGenget requestUrlField () {
      return this.requestUrlField(true);
    }
    public APIRequestGenget requestUrlField (boolean value) {
      this.requestField("url", value);
      return this;
    }
    public APIRequestGenget requestUrlShimmedField () {
      return this.requestUrlShimmedField(true);
    }
    public APIRequestGenget requestUrlShimmedField (boolean value) {
      this.requestField("url_shimmed", value);
      return this;
    }
    public APIRequestGenget requestValidationErrorsField () {
      return this.requestValidationErrorsField(true);
    }
    public APIRequestGenget requestValidationErrorsField (boolean value) {
      this.requestField("validation_errors", value);
      return this;
    }
    public APIRequestGenget requestVideosMetadataField () {
      return this.requestVideosMetadataField(true);
    }
    public APIRequestGenget requestVideosMetadataField (boolean value) {
      this.requestField("videos_metadata", value);
      return this;
    }
    public APIRequestGenget requestVisibilityField () {
      return this.requestVisibilityField(true);
    }
    public APIRequestGenget requestVisibilityField (boolean value) {
      this.requestField("visibility", value);
      return this;
    }
  }


  synchronized /*package*/ static Gson getGson() {
    if (gson != null) {
      return gson;
    } else {
      gson = new GsonBuilder()
        .excludeFieldsWithModifiers(Modifier.STATIC)
        .excludeFieldsWithModifiers(Modifier.PROTECTED)
        .disableHtmlEscaping()
        .create();
    }
    return gson;
  }

  public ProductCatalogFlightItem copyFrom(ProductCatalogFlightItem instance) {
    this.mId = instance.mId;
    this.context = instance.context;
    this.rawValue = instance.rawValue;
    return this;
  }

  public static APIRequest.ResponseParser<ProductCatalogFlightItem> getParser() {
    return new APIRequest.ResponseParser<ProductCatalogFlightItem>() {
      public APINodeList<ProductCatalogFlightItem> parseResponse(String response, APIContext context, APIRequest<ProductCatalogFlightItem> request, String header) throws MalformedResponseException {
        return ProductCatalogFlightItem.parseResponse(response, context, request, header);
      }
    };
  }
}
