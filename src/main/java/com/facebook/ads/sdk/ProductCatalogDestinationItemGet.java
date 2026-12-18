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
public class ProductCatalogDestinationItemGet extends APINode {
  @SerializedName("address")
  private String mAddress = null;
  @SerializedName("applinks")
  private Object mApplinks = null;
  @SerializedName("capabilities")
  private List<EnumCapabilities> mCapabilities = null;
  @SerializedName("capabilities_disabled_by_user")
  private List<EnumCapabilitiesDisabledByUser> mCapabilitiesDisabledByUser = null;
  @SerializedName("capabilities_rendering_catalog_manager")
  private List<EnumCapabilitiesRenderingCatalogManager> mCapabilitiesRenderingCatalogManager = null;
  @SerializedName("catalog_item_overrides")
  private Object mCatalogItemOverrides = null;
  @SerializedName("channels_to_integrity_status")
  private Object mChannelsToIntegrityStatus = null;
  @SerializedName("currency")
  private String mCurrency = null;
  @SerializedName("custom_label_0")
  private String mCustomLabel0 = null;
  @SerializedName("custom_label_1")
  private String mCustomLabel1 = null;
  @SerializedName("custom_label_2")
  private String mCustomLabel2 = null;
  @SerializedName("custom_label_3")
  private String mCustomLabel3 = null;
  @SerializedName("custom_label_4")
  private String mCustomLabel4 = null;
  @SerializedName("custom_number_0")
  private Long mCustomNumber0 = null;
  @SerializedName("custom_number_1")
  private Long mCustomNumber1 = null;
  @SerializedName("custom_number_2")
  private Long mCustomNumber2 = null;
  @SerializedName("custom_number_3")
  private Long mCustomNumber3 = null;
  @SerializedName("custom_number_4")
  private Long mCustomNumber4 = null;
  @SerializedName("default_country")
  private String mDefaultCountry = null;
  @SerializedName("default_language_locale")
  private String mDefaultLanguageLocale = null;
  @SerializedName("description")
  private String mDescription = null;
  @SerializedName("destination_id")
  private String mDestinationId = null;
  @SerializedName("enabled_capability_to_review_status")
  private List<Object> mEnabledCapabilityToReviewStatus = null;
  @SerializedName("id")
  private Long mId = null;
  @SerializedName("image_fetch_status")
  private EnumImageFetchStatus mImageFetchStatus = null;
  @SerializedName("images")
  private List<String> mImages = null;
  @SerializedName("is_blackholed")
  private Boolean mIsBlackholed = null;
  @SerializedName("name")
  private String mName = null;
  @SerializedName("override_details")
  private Object mOverrideDetails = null;
  @SerializedName("price")
  private String mPrice = null;
  @SerializedName("price_change")
  private String mPriceChange = null;
  @SerializedName("product_feed")
  private Object mProductFeed = null;
  @SerializedName("sanitized_images")
  private List<String> mSanitizedImages = null;
  @SerializedName("sanitized_previews")
  private List<String> mSanitizedPreviews = null;
  @SerializedName("tags")
  private List<String> mTags = null;
  @SerializedName("target_radius_in_km")
  private Double mTargetRadiusInKm = null;
  @SerializedName("types")
  private List<String> mTypes = null;
  @SerializedName("unit_price")
  private Object mUnitPrice = null;
  @SerializedName("url")
  private String mUrl = null;
  @SerializedName("url_shimmed")
  private String mUrlShimmed = null;
  @SerializedName("validation_errors")
  private Object mValidationErrors = null;
  @SerializedName("videos_metadata")
  private Object mVideosMetadata = null;
  @SerializedName("visibility")
  private EnumVisibility mVisibility = null;
  protected static Gson gson = null;

  public ProductCatalogDestinationItemGet() {
  }

  public String getId() {
    return getFieldId().toString();
  }
  public static ProductCatalogDestinationItemGet loadJSON(String json, APIContext context, String header) {
    ProductCatalogDestinationItemGet productCatalogDestinationItemGet = getGson().fromJson(json, ProductCatalogDestinationItemGet.class);
    if (context.isDebug()) {
      JsonParser parser = new JsonParser();
      JsonElement o1 = parser.parse(json);
      JsonElement o2 = parser.parse(productCatalogDestinationItemGet.toString());
      if (o1.getAsJsonObject().get("__fb_trace_id__") != null) {
        o2.getAsJsonObject().add("__fb_trace_id__", o1.getAsJsonObject().get("__fb_trace_id__"));
      }
      if (!o1.equals(o2)) {
        context.log("[Warning] When parsing response, object is not consistent with JSON:");
        context.log("[JSON]" + o1);
        context.log("[Object]" + o2);
      }
    }
    productCatalogDestinationItemGet.context = context;
    productCatalogDestinationItemGet.rawValue = json;
    productCatalogDestinationItemGet.header = header;
    return productCatalogDestinationItemGet;
  }

  public static APINodeList<ProductCatalogDestinationItemGet> parseResponse(String json, APIContext context, APIRequest request, String header) throws MalformedResponseException {
    APINodeList<ProductCatalogDestinationItemGet> productCatalogDestinationItemGets = new APINodeList<ProductCatalogDestinationItemGet>(request, json, header);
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
          productCatalogDestinationItemGets.add(loadJSON(arr.get(i).getAsJsonObject().toString(), context, header));
        };
        return productCatalogDestinationItemGets;
      } else if (result.isJsonObject()) {
        obj = result.getAsJsonObject();
        if (obj.has("data")) {
          if (obj.has("paging")) {
            JsonObject paging = obj.get("paging").getAsJsonObject();
            if (paging.has("cursors")) {
                JsonObject cursors = paging.get("cursors").getAsJsonObject();
                String before = cursors.has("before") ? cursors.get("before").getAsString() : null;
                String after = cursors.has("after") ? cursors.get("after").getAsString() : null;
                productCatalogDestinationItemGets.setCursors(before, after);
            }
            String previous = paging.has("previous") ? paging.get("previous").getAsString() : null;
            String next = paging.has("next") ? paging.get("next").getAsString() : null;
            productCatalogDestinationItemGets.setPaging(previous, next);
            if (context.hasAppSecret()) {
              productCatalogDestinationItemGets.setAppSecret(context.getAppSecretProof());
            }
          }
          if (obj.get("data").isJsonArray()) {
            // Second, check if it's a JSON array with "data"
            arr = obj.get("data").getAsJsonArray();
            for (int i = 0; i < arr.size(); i++) {
              productCatalogDestinationItemGets.add(loadJSON(arr.get(i).getAsJsonObject().toString(), context, header));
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
                  productCatalogDestinationItemGets.add(loadJSON(entry.getValue().toString(), context, header));
                }
                break;
              }
            }
            if (!isRedownload) {
              productCatalogDestinationItemGets.add(loadJSON(obj.toString(), context, header));
            }
          }
          return productCatalogDestinationItemGets;
        } else if (obj.has("images")) {
          // Fourth, check if it's a map of image objects
          obj = obj.get("images").getAsJsonObject();
          for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
              productCatalogDestinationItemGets.add(loadJSON(entry.getValue().toString(), context, header));
          }
          return productCatalogDestinationItemGets;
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
              productCatalogDestinationItemGets.add(loadJSON(value.toString(), context, header));
            } else {
              isIdIndexedArray = false;
              break;
            }
          }
          if (isIdIndexedArray) {
            return productCatalogDestinationItemGets;
          }

          // Sixth, check if it's pure JsonObject
          productCatalogDestinationItemGets.clear();
          productCatalogDestinationItemGets.add(loadJSON(json, context, header));
          return productCatalogDestinationItemGets;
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


  public String getFieldAddress() {
    return mAddress;
  }

  public ProductCatalogDestinationItemGet setFieldAddress(String value) {
    this.mAddress = value;
    return this;
  }

  public Object getFieldApplinks() {
    return mApplinks;
  }

  public ProductCatalogDestinationItemGet setFieldApplinks(Object value) {
    this.mApplinks = value;
    return this;
  }

  public List<EnumCapabilities> getFieldCapabilities() {
    return mCapabilities;
  }

  public ProductCatalogDestinationItemGet setFieldCapabilities(List<EnumCapabilities> value) {
    this.mCapabilities = value;
    return this;
  }

  public List<EnumCapabilitiesDisabledByUser> getFieldCapabilitiesDisabledByUser() {
    return mCapabilitiesDisabledByUser;
  }

  public ProductCatalogDestinationItemGet setFieldCapabilitiesDisabledByUser(List<EnumCapabilitiesDisabledByUser> value) {
    this.mCapabilitiesDisabledByUser = value;
    return this;
  }

  public List<EnumCapabilitiesRenderingCatalogManager> getFieldCapabilitiesRenderingCatalogManager() {
    return mCapabilitiesRenderingCatalogManager;
  }

  public ProductCatalogDestinationItemGet setFieldCapabilitiesRenderingCatalogManager(List<EnumCapabilitiesRenderingCatalogManager> value) {
    this.mCapabilitiesRenderingCatalogManager = value;
    return this;
  }

  public Object getFieldCatalogItemOverrides() {
    return mCatalogItemOverrides;
  }

  public ProductCatalogDestinationItemGet setFieldCatalogItemOverrides(Object value) {
    this.mCatalogItemOverrides = value;
    return this;
  }

  public Object getFieldChannelsToIntegrityStatus() {
    return mChannelsToIntegrityStatus;
  }

  public ProductCatalogDestinationItemGet setFieldChannelsToIntegrityStatus(Object value) {
    this.mChannelsToIntegrityStatus = value;
    return this;
  }

  public String getFieldCurrency() {
    return mCurrency;
  }

  public ProductCatalogDestinationItemGet setFieldCurrency(String value) {
    this.mCurrency = value;
    return this;
  }

  public String getFieldCustomLabel0() {
    return mCustomLabel0;
  }

  public ProductCatalogDestinationItemGet setFieldCustomLabel0(String value) {
    this.mCustomLabel0 = value;
    return this;
  }

  public String getFieldCustomLabel1() {
    return mCustomLabel1;
  }

  public ProductCatalogDestinationItemGet setFieldCustomLabel1(String value) {
    this.mCustomLabel1 = value;
    return this;
  }

  public String getFieldCustomLabel2() {
    return mCustomLabel2;
  }

  public ProductCatalogDestinationItemGet setFieldCustomLabel2(String value) {
    this.mCustomLabel2 = value;
    return this;
  }

  public String getFieldCustomLabel3() {
    return mCustomLabel3;
  }

  public ProductCatalogDestinationItemGet setFieldCustomLabel3(String value) {
    this.mCustomLabel3 = value;
    return this;
  }

  public String getFieldCustomLabel4() {
    return mCustomLabel4;
  }

  public ProductCatalogDestinationItemGet setFieldCustomLabel4(String value) {
    this.mCustomLabel4 = value;
    return this;
  }

  public Long getFieldCustomNumber0() {
    return mCustomNumber0;
  }

  public ProductCatalogDestinationItemGet setFieldCustomNumber0(Long value) {
    this.mCustomNumber0 = value;
    return this;
  }

  public Long getFieldCustomNumber1() {
    return mCustomNumber1;
  }

  public ProductCatalogDestinationItemGet setFieldCustomNumber1(Long value) {
    this.mCustomNumber1 = value;
    return this;
  }

  public Long getFieldCustomNumber2() {
    return mCustomNumber2;
  }

  public ProductCatalogDestinationItemGet setFieldCustomNumber2(Long value) {
    this.mCustomNumber2 = value;
    return this;
  }

  public Long getFieldCustomNumber3() {
    return mCustomNumber3;
  }

  public ProductCatalogDestinationItemGet setFieldCustomNumber3(Long value) {
    this.mCustomNumber3 = value;
    return this;
  }

  public Long getFieldCustomNumber4() {
    return mCustomNumber4;
  }

  public ProductCatalogDestinationItemGet setFieldCustomNumber4(Long value) {
    this.mCustomNumber4 = value;
    return this;
  }

  public String getFieldDefaultCountry() {
    return mDefaultCountry;
  }

  public ProductCatalogDestinationItemGet setFieldDefaultCountry(String value) {
    this.mDefaultCountry = value;
    return this;
  }

  public String getFieldDefaultLanguageLocale() {
    return mDefaultLanguageLocale;
  }

  public ProductCatalogDestinationItemGet setFieldDefaultLanguageLocale(String value) {
    this.mDefaultLanguageLocale = value;
    return this;
  }

  public String getFieldDescription() {
    return mDescription;
  }

  public ProductCatalogDestinationItemGet setFieldDescription(String value) {
    this.mDescription = value;
    return this;
  }

  public String getFieldDestinationId() {
    return mDestinationId;
  }

  public ProductCatalogDestinationItemGet setFieldDestinationId(String value) {
    this.mDestinationId = value;
    return this;
  }

  public List<Object> getFieldEnabledCapabilityToReviewStatus() {
    return mEnabledCapabilityToReviewStatus;
  }

  public ProductCatalogDestinationItemGet setFieldEnabledCapabilityToReviewStatus(List<Object> value) {
    this.mEnabledCapabilityToReviewStatus = value;
    return this;
  }

  public Long getFieldId() {
    return mId;
  }

  public ProductCatalogDestinationItemGet setFieldId(Long value) {
    this.mId = value;
    return this;
  }

  public EnumImageFetchStatus getFieldImageFetchStatus() {
    return mImageFetchStatus;
  }

  public ProductCatalogDestinationItemGet setFieldImageFetchStatus(EnumImageFetchStatus value) {
    this.mImageFetchStatus = value;
    return this;
  }

  public List<String> getFieldImages() {
    return mImages;
  }

  public ProductCatalogDestinationItemGet setFieldImages(List<String> value) {
    this.mImages = value;
    return this;
  }

  public Boolean getFieldIsBlackholed() {
    return mIsBlackholed;
  }

  public ProductCatalogDestinationItemGet setFieldIsBlackholed(Boolean value) {
    this.mIsBlackholed = value;
    return this;
  }

  public String getFieldName() {
    return mName;
  }

  public ProductCatalogDestinationItemGet setFieldName(String value) {
    this.mName = value;
    return this;
  }

  public Object getFieldOverrideDetails() {
    return mOverrideDetails;
  }

  public ProductCatalogDestinationItemGet setFieldOverrideDetails(Object value) {
    this.mOverrideDetails = value;
    return this;
  }

  public String getFieldPrice() {
    return mPrice;
  }

  public ProductCatalogDestinationItemGet setFieldPrice(String value) {
    this.mPrice = value;
    return this;
  }

  public String getFieldPriceChange() {
    return mPriceChange;
  }

  public ProductCatalogDestinationItemGet setFieldPriceChange(String value) {
    this.mPriceChange = value;
    return this;
  }

  public Object getFieldProductFeed() {
    return mProductFeed;
  }

  public ProductCatalogDestinationItemGet setFieldProductFeed(Object value) {
    this.mProductFeed = value;
    return this;
  }

  public List<String> getFieldSanitizedImages() {
    return mSanitizedImages;
  }

  public ProductCatalogDestinationItemGet setFieldSanitizedImages(List<String> value) {
    this.mSanitizedImages = value;
    return this;
  }

  public List<String> getFieldSanitizedPreviews() {
    return mSanitizedPreviews;
  }

  public ProductCatalogDestinationItemGet setFieldSanitizedPreviews(List<String> value) {
    this.mSanitizedPreviews = value;
    return this;
  }

  public List<String> getFieldTags() {
    return mTags;
  }

  public ProductCatalogDestinationItemGet setFieldTags(List<String> value) {
    this.mTags = value;
    return this;
  }

  public Double getFieldTargetRadiusInKm() {
    return mTargetRadiusInKm;
  }

  public ProductCatalogDestinationItemGet setFieldTargetRadiusInKm(Double value) {
    this.mTargetRadiusInKm = value;
    return this;
  }

  public List<String> getFieldTypes() {
    return mTypes;
  }

  public ProductCatalogDestinationItemGet setFieldTypes(List<String> value) {
    this.mTypes = value;
    return this;
  }

  public Object getFieldUnitPrice() {
    return mUnitPrice;
  }

  public ProductCatalogDestinationItemGet setFieldUnitPrice(Object value) {
    this.mUnitPrice = value;
    return this;
  }

  public String getFieldUrl() {
    return mUrl;
  }

  public ProductCatalogDestinationItemGet setFieldUrl(String value) {
    this.mUrl = value;
    return this;
  }

  public String getFieldUrlShimmed() {
    return mUrlShimmed;
  }

  public ProductCatalogDestinationItemGet setFieldUrlShimmed(String value) {
    this.mUrlShimmed = value;
    return this;
  }

  public Object getFieldValidationErrors() {
    return mValidationErrors;
  }

  public ProductCatalogDestinationItemGet setFieldValidationErrors(Object value) {
    this.mValidationErrors = value;
    return this;
  }

  public Object getFieldVideosMetadata() {
    return mVideosMetadata;
  }

  public ProductCatalogDestinationItemGet setFieldVideosMetadata(Object value) {
    this.mVideosMetadata = value;
    return this;
  }

  public EnumVisibility getFieldVisibility() {
    return mVisibility;
  }

  public ProductCatalogDestinationItemGet setFieldVisibility(EnumVisibility value) {
    this.mVisibility = value;
    return this;
  }



  public static enum EnumCapabilities {
      @SerializedName("B2C_MARKETPLACE")
      VALUE_B2C_MARKETPLACE("B2C_MARKETPLACE"),
      @SerializedName("C2C_MARKETPLACE")
      VALUE_C2C_MARKETPLACE("C2C_MARKETPLACE"),
      @SerializedName("DA")
      VALUE_DA("DA"),
      @SerializedName("DAILY_DEALS")
      VALUE_DAILY_DEALS("DAILY_DEALS"),
      @SerializedName("DAILY_DEALS_LEGACY")
      VALUE_DAILY_DEALS_LEGACY("DAILY_DEALS_LEGACY"),
      @SerializedName("IG_PRODUCT_TAGGING")
      VALUE_IG_PRODUCT_TAGGING("IG_PRODUCT_TAGGING"),
      @SerializedName("MARKETPLACE")
      VALUE_MARKETPLACE("MARKETPLACE"),
      @SerializedName("MARKETPLACE_ADS_DEPRECATED")
      VALUE_MARKETPLACE_ADS_DEPRECATED("MARKETPLACE_ADS_DEPRECATED"),
      @SerializedName("MARKETPLACE_SHOPS")
      VALUE_MARKETPLACE_SHOPS("MARKETPLACE_SHOPS"),
      @SerializedName("MINI_SHOPS")
      VALUE_MINI_SHOPS("MINI_SHOPS"),
      @SerializedName("OFFLINE_CONVERSIONS")
      VALUE_OFFLINE_CONVERSIONS("OFFLINE_CONVERSIONS"),
      @SerializedName("SHOPS")
      VALUE_SHOPS("SHOPS"),
      @SerializedName("UNIVERSAL_CHECKOUT")
      VALUE_UNIVERSAL_CHECKOUT("UNIVERSAL_CHECKOUT"),
      @SerializedName("WHATSAPP")
      VALUE_WHATSAPP("WHATSAPP"),
      ;

      private String value;

      private EnumCapabilities(String value) {
        this.value = value;
      }

      @Override
      public String toString() {
        return value;
      }
  }

  public static enum EnumCapabilitiesDisabledByUser {
      @SerializedName("B2C_MARKETPLACE")
      VALUE_B2C_MARKETPLACE("B2C_MARKETPLACE"),
      @SerializedName("BIZ_MSG_AI_AGENT")
      VALUE_BIZ_MSG_AI_AGENT("BIZ_MSG_AI_AGENT"),
      @SerializedName("BUSINESS_INBOX_IN_MESSENGER")
      VALUE_BUSINESS_INBOX_IN_MESSENGER("BUSINESS_INBOX_IN_MESSENGER"),
      @SerializedName("BUY_ON_FACEBOOK")
      VALUE_BUY_ON_FACEBOOK("BUY_ON_FACEBOOK"),
      @SerializedName("C2C_MARKETPLACE")
      VALUE_C2C_MARKETPLACE("C2C_MARKETPLACE"),
      @SerializedName("CPAS_PARENT_CATALOG")
      VALUE_CPAS_PARENT_CATALOG("CPAS_PARENT_CATALOG"),
      @SerializedName("DA")
      VALUE_DA("DA"),
      @SerializedName("DAILY_DEALS")
      VALUE_DAILY_DEALS("DAILY_DEALS"),
      @SerializedName("DAILY_DEALS_LEGACY")
      VALUE_DAILY_DEALS_LEGACY("DAILY_DEALS_LEGACY"),
      @SerializedName("EVENT")
      VALUE_EVENT("EVENT"),
      @SerializedName("EVENT_DEPRECATED")
      VALUE_EVENT_DEPRECATED("EVENT_DEPRECATED"),
      @SerializedName("GROUPS")
      VALUE_GROUPS("GROUPS"),
      @SerializedName("IG_ONSITE_SHOPPING")
      VALUE_IG_ONSITE_SHOPPING("IG_ONSITE_SHOPPING"),
      @SerializedName("IG_PRODUCT_TAGGING")
      VALUE_IG_PRODUCT_TAGGING("IG_PRODUCT_TAGGING"),
      @SerializedName("LDP")
      VALUE_LDP("LDP"),
      @SerializedName("MARKETPLACE")
      VALUE_MARKETPLACE("MARKETPLACE"),
      @SerializedName("MARKETPLACE_ADS_DEPRECATED")
      VALUE_MARKETPLACE_ADS_DEPRECATED("MARKETPLACE_ADS_DEPRECATED"),
      @SerializedName("MARKETPLACE_HOME_RENTALS")
      VALUE_MARKETPLACE_HOME_RENTALS("MARKETPLACE_HOME_RENTALS"),
      @SerializedName("MARKETPLACE_HOME_SALES")
      VALUE_MARKETPLACE_HOME_SALES("MARKETPLACE_HOME_SALES"),
      @SerializedName("MARKETPLACE_MOTORS")
      VALUE_MARKETPLACE_MOTORS("MARKETPLACE_MOTORS"),
      @SerializedName("MARKETPLACE_SHOPS")
      VALUE_MARKETPLACE_SHOPS("MARKETPLACE_SHOPS"),
      @SerializedName("MINI_SHOPS")
      VALUE_MINI_SHOPS("MINI_SHOPS"),
      @SerializedName("NEIGHBORHOODS")
      VALUE_NEIGHBORHOODS("NEIGHBORHOODS"),
      @SerializedName("OFFLINE_CONVERSIONS")
      VALUE_OFFLINE_CONVERSIONS("OFFLINE_CONVERSIONS"),
      @SerializedName("ORGANIC_DISCOVERY")
      VALUE_ORGANIC_DISCOVERY("ORGANIC_DISCOVERY"),
      @SerializedName("PROFILE")
      VALUE_PROFILE("PROFILE"),
      @SerializedName("SERVICE")
      VALUE_SERVICE("SERVICE"),
      @SerializedName("SHOPS")
      VALUE_SHOPS("SHOPS"),
      @SerializedName("TEST_CAPABILITY")
      VALUE_TEST_CAPABILITY("TEST_CAPABILITY"),
      @SerializedName("UNIVERSAL_CHECKOUT")
      VALUE_UNIVERSAL_CHECKOUT("UNIVERSAL_CHECKOUT"),
      @SerializedName("US_MARKETPLACE")
      VALUE_US_MARKETPLACE("US_MARKETPLACE"),
      @SerializedName("WHATSAPP")
      VALUE_WHATSAPP("WHATSAPP"),
      @SerializedName("WHATSAPP_MARKETING_MESSAGE")
      VALUE_WHATSAPP_MARKETING_MESSAGE("WHATSAPP_MARKETING_MESSAGE"),
      ;

      private String value;

      private EnumCapabilitiesDisabledByUser(String value) {
        this.value = value;
      }

      @Override
      public String toString() {
        return value;
      }
  }

  public static enum EnumCapabilitiesRenderingCatalogManager {
      @SerializedName("B2C_MARKETPLACE")
      VALUE_B2C_MARKETPLACE("B2C_MARKETPLACE"),
      @SerializedName("C2C_MARKETPLACE")
      VALUE_C2C_MARKETPLACE("C2C_MARKETPLACE"),
      @SerializedName("DA")
      VALUE_DA("DA"),
      @SerializedName("DAILY_DEALS")
      VALUE_DAILY_DEALS("DAILY_DEALS"),
      @SerializedName("DAILY_DEALS_LEGACY")
      VALUE_DAILY_DEALS_LEGACY("DAILY_DEALS_LEGACY"),
      @SerializedName("IG_PRODUCT_TAGGING")
      VALUE_IG_PRODUCT_TAGGING("IG_PRODUCT_TAGGING"),
      @SerializedName("MARKETPLACE")
      VALUE_MARKETPLACE("MARKETPLACE"),
      @SerializedName("MARKETPLACE_ADS_DEPRECATED")
      VALUE_MARKETPLACE_ADS_DEPRECATED("MARKETPLACE_ADS_DEPRECATED"),
      @SerializedName("MARKETPLACE_SHOPS")
      VALUE_MARKETPLACE_SHOPS("MARKETPLACE_SHOPS"),
      @SerializedName("MINI_SHOPS")
      VALUE_MINI_SHOPS("MINI_SHOPS"),
      @SerializedName("OFFLINE_CONVERSIONS")
      VALUE_OFFLINE_CONVERSIONS("OFFLINE_CONVERSIONS"),
      @SerializedName("SHOPS")
      VALUE_SHOPS("SHOPS"),
      @SerializedName("UNIVERSAL_CHECKOUT")
      VALUE_UNIVERSAL_CHECKOUT("UNIVERSAL_CHECKOUT"),
      @SerializedName("WHATSAPP")
      VALUE_WHATSAPP("WHATSAPP"),
      ;

      private String value;

      private EnumCapabilitiesRenderingCatalogManager(String value) {
        this.value = value;
      }

      @Override
      public String toString() {
        return value;
      }
  }

  public static enum EnumDisplayFormat {
      @SerializedName("CAROUSEL_AD")
      VALUE_CAROUSEL_AD("CAROUSEL_AD"),
      @SerializedName("SHOPS_PDP")
      VALUE_SHOPS_PDP("SHOPS_PDP"),
      @SerializedName("SINGLE_AD")
      VALUE_SINGLE_AD("SINGLE_AD"),
      ;

      private String value;

      private EnumDisplayFormat(String value) {
        this.value = value;
      }

      @Override
      public String toString() {
        return value;
      }
  }

  public static enum EnumImageFetchStatus {
      @SerializedName("DIRECT_UPLOAD")
      VALUE_DIRECT_UPLOAD("DIRECT_UPLOAD"),
      @SerializedName("FETCHED")
      VALUE_FETCHED("FETCHED"),
      @SerializedName("FETCH_FAILED")
      VALUE_FETCH_FAILED("FETCH_FAILED"),
      @SerializedName("NO_STATUS")
      VALUE_NO_STATUS("NO_STATUS"),
      @SerializedName("OUTDATED")
      VALUE_OUTDATED("OUTDATED"),
      @SerializedName("PARTIAL_FETCH")
      VALUE_PARTIAL_FETCH("PARTIAL_FETCH"),
      ;

      private String value;

      private EnumImageFetchStatus(String value) {
        this.value = value;
      }

      @Override
      public String toString() {
        return value;
      }
  }

  public static enum EnumVisibility {
      @SerializedName("ACTIVE")
      VALUE_ACTIVE("ACTIVE"),
      @SerializedName("ARCHIVED")
      VALUE_ARCHIVED("ARCHIVED"),
      @SerializedName("HIDDEN")
      VALUE_HIDDEN("HIDDEN"),
      @SerializedName("LEGACY_PUBLIC")
      VALUE_LEGACY_PUBLIC("LEGACY_PUBLIC"),
      @SerializedName("PUBLISHED")
      VALUE_PUBLISHED("PUBLISHED"),
      @SerializedName("STAGING")
      VALUE_STAGING("STAGING"),
      @SerializedName("VISIBLE_ONLY_WITH_OVERRIDES")
      VALUE_VISIBLE_ONLY_WITH_OVERRIDES("VISIBLE_ONLY_WITH_OVERRIDES"),
      @SerializedName("WHITELIST_ONLY")
      VALUE_WHITELIST_ONLY("WHITELIST_ONLY"),
      ;

      private String value;

      private EnumVisibility(String value) {
        this.value = value;
      }

      @Override
      public String toString() {
        return value;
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

  public ProductCatalogDestinationItemGet copyFrom(ProductCatalogDestinationItemGet instance) {
    this.mAddress = instance.mAddress;
    this.mApplinks = instance.mApplinks;
    this.mCapabilities = instance.mCapabilities;
    this.mCapabilitiesDisabledByUser = instance.mCapabilitiesDisabledByUser;
    this.mCapabilitiesRenderingCatalogManager = instance.mCapabilitiesRenderingCatalogManager;
    this.mCatalogItemOverrides = instance.mCatalogItemOverrides;
    this.mChannelsToIntegrityStatus = instance.mChannelsToIntegrityStatus;
    this.mCurrency = instance.mCurrency;
    this.mCustomLabel0 = instance.mCustomLabel0;
    this.mCustomLabel1 = instance.mCustomLabel1;
    this.mCustomLabel2 = instance.mCustomLabel2;
    this.mCustomLabel3 = instance.mCustomLabel3;
    this.mCustomLabel4 = instance.mCustomLabel4;
    this.mCustomNumber0 = instance.mCustomNumber0;
    this.mCustomNumber1 = instance.mCustomNumber1;
    this.mCustomNumber2 = instance.mCustomNumber2;
    this.mCustomNumber3 = instance.mCustomNumber3;
    this.mCustomNumber4 = instance.mCustomNumber4;
    this.mDefaultCountry = instance.mDefaultCountry;
    this.mDefaultLanguageLocale = instance.mDefaultLanguageLocale;
    this.mDescription = instance.mDescription;
    this.mDestinationId = instance.mDestinationId;
    this.mEnabledCapabilityToReviewStatus = instance.mEnabledCapabilityToReviewStatus;
    this.mId = instance.mId;
    this.mImageFetchStatus = instance.mImageFetchStatus;
    this.mImages = instance.mImages;
    this.mIsBlackholed = instance.mIsBlackholed;
    this.mName = instance.mName;
    this.mOverrideDetails = instance.mOverrideDetails;
    this.mPrice = instance.mPrice;
    this.mPriceChange = instance.mPriceChange;
    this.mProductFeed = instance.mProductFeed;
    this.mSanitizedImages = instance.mSanitizedImages;
    this.mSanitizedPreviews = instance.mSanitizedPreviews;
    this.mTags = instance.mTags;
    this.mTargetRadiusInKm = instance.mTargetRadiusInKm;
    this.mTypes = instance.mTypes;
    this.mUnitPrice = instance.mUnitPrice;
    this.mUrl = instance.mUrl;
    this.mUrlShimmed = instance.mUrlShimmed;
    this.mValidationErrors = instance.mValidationErrors;
    this.mVideosMetadata = instance.mVideosMetadata;
    this.mVisibility = instance.mVisibility;
    this.context = instance.context;
    this.rawValue = instance.rawValue;
    return this;
  }

  public static APIRequest.ResponseParser<ProductCatalogDestinationItemGet> getParser() {
    return new APIRequest.ResponseParser<ProductCatalogDestinationItemGet>() {
      public APINodeList<ProductCatalogDestinationItemGet> parseResponse(String response, APIContext context, APIRequest<ProductCatalogDestinationItemGet> request, String header) throws MalformedResponseException {
        return ProductCatalogDestinationItemGet.parseResponse(response, context, request, header);
      }
    };
  }
}
