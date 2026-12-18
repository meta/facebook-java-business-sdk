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
public class AdCampaignGet extends APINode {
  @SerializedName("account_id")
  private Long mAccountId = null;
  @SerializedName("activities")
  private Object mActivities = null;
  @SerializedName("ad_set_goal")
  private Object mAdSetGoal = null;
  @SerializedName("adlabels")
  private List<Object> mAdlabels = null;
  @SerializedName("adset_schedule")
  private List<Object> mAdsetSchedule = null;
  @SerializedName("anchor_event_attribution_window_days")
  private Long mAnchorEventAttributionWindowDays = null;
  @SerializedName("asset_feed_id")
  private Long mAssetFeedId = null;
  @SerializedName("attribution_count_type")
  private String mAttributionCountType = null;
  @SerializedName("attribution_spec")
  private List<Object> mAttributionSpec = null;
  @SerializedName("automatic_manual_state")
  private String mAutomaticManualState = null;
  @SerializedName("bid_adjustments")
  private Object mBidAdjustments = null;
  @SerializedName("bid_amount")
  private Long mBidAmount = null;
  @SerializedName("bid_constraints")
  private Object mBidConstraints = null;
  @SerializedName("bid_info")
  private Map<Long, Long> mBidInfo = null;
  @SerializedName("bid_schedules")
  private List<Object> mBidSchedules = null;
  @SerializedName("bid_strategy")
  private String mBidStrategy = null;
  @SerializedName("billing_event")
  private String mBillingEvent = null;
  @SerializedName("brand_safety_config")
  private Object mBrandSafetyConfig = null;
  @SerializedName("budget_remaining")
  private String mBudgetRemaining = null;
  @SerializedName("campaign")
  private Object mCampaign = null;
  @SerializedName("campaign_actions")
  private Object mCampaignActions = null;
  @SerializedName("campaign_active_time")
  private String mCampaignActiveTime = null;
  @SerializedName("campaign_attribution")
  private String mCampaignAttribution = null;
  @SerializedName("campaign_goal")
  private Object mCampaignGoal = null;
  @SerializedName("campaign_id")
  private Long mCampaignId = null;
  @SerializedName("configured_status")
  private String mConfiguredStatus = null;
  @SerializedName("contextual_bundling_spec")
  private Object mContextualBundlingSpec = null;
  @SerializedName("conversion_pixel_id")
  private Long mConversionPixelId = null;
  @SerializedName("created_time")
  private Object mCreatedTime = null;
  @SerializedName("creative_sequence")
  private List<String> mCreativeSequence = null;
  @SerializedName("creative_sequence_repetition_pattern")
  private String mCreativeSequenceRepetitionPattern = null;
  @SerializedName("daily_budget")
  private String mDailyBudget = null;
  @SerializedName("daily_min_spend_target")
  private String mDailyMinSpendTarget = null;
  @SerializedName("daily_spend_cap")
  private String mDailySpendCap = null;
  @SerializedName("delivery_estimate")
  private Object mDeliveryEstimate = null;
  @SerializedName("destination_type")
  private String mDestinationType = null;
  @SerializedName("dsa_beneficiary")
  private String mDsaBeneficiary = null;
  @SerializedName("dsa_payor")
  private String mDsaPayor = null;
  @SerializedName("effective_status")
  private String mEffectiveStatus = null;
  @SerializedName("end_time")
  private Object mEndTime = null;
  @SerializedName("existing_customer_budget_percentage")
  private Long mExistingCustomerBudgetPercentage = null;
  @SerializedName("frequency_control_specs")
  private List<Object> mFrequencyControlSpecs = null;
  @SerializedName("has_active_aco_autoflow_ad")
  private Boolean mHasActiveAcoAutoflowAd = null;
  @SerializedName("has_active_da_aco_ad")
  private Boolean mHasActiveDaAcoAd = null;
  @SerializedName("has_bid_schedules_enabled")
  private Boolean mHasBidSchedulesEnabled = null;
  @SerializedName("id")
  private Long mId = null;
  @SerializedName("instagram_user_id")
  private Long mInstagramUserId = null;
  @SerializedName("is_autobid")
  private Boolean mIsAutobid = null;
  @SerializedName("is_average_price_pacing")
  private Boolean mIsAveragePricePacing = null;
  @SerializedName("is_ba_skip_delayed_eligible")
  private Boolean mIsBaSkipDelayedEligible = null;
  @SerializedName("is_budget_schedule_enabled")
  private Boolean mIsBudgetScheduleEnabled = null;
  @SerializedName("is_dc_follow_optimized")
  private Boolean mIsDcFollowOptimized = null;
  @SerializedName("is_dynamic_creative")
  private Boolean mIsDynamicCreative = null;
  @SerializedName("is_dynamic_creative_format_automation")
  private Boolean mIsDynamicCreativeFormatAutomation = null;
  @SerializedName("is_dynamic_creative_optimization")
  private Boolean mIsDynamicCreativeOptimization = null;
  @SerializedName("is_incremental_attribution_enabled")
  private Boolean mIsIncrementalAttributionEnabled = null;
  @SerializedName("is_organic_ad_joint_optimized")
  private Boolean mIsOrganicAdJointOptimized = null;
  @SerializedName("is_sequenced_conversion_creation")
  private Boolean mIsSequencedConversionCreation = null;
  @SerializedName("issues_info")
  private List<Object> mIssuesInfo = null;
  @SerializedName("learning_stage_info")
  private Object mLearningStageInfo = null;
  @SerializedName("lifetime_budget")
  private String mLifetimeBudget = null;
  @SerializedName("lifetime_imps")
  private Long mLifetimeImps = null;
  @SerializedName("lifetime_min_spend_target")
  private String mLifetimeMinSpendTarget = null;
  @SerializedName("lifetime_spend_cap")
  private String mLifetimeSpendCap = null;
  @SerializedName("lifetime_target_spend")
  private Object mLifetimeTargetSpend = null;
  @SerializedName("live_video_ad_campaign_config")
  private Object mLiveVideoAdCampaignConfig = null;
  @SerializedName("max_budget_spend_percentage")
  private String mMaxBudgetSpendPercentage = null;
  @SerializedName("min_budget_spend_percentage")
  private String mMinBudgetSpendPercentage = null;
  @SerializedName("minimum_budget_required")
  private Long mMinimumBudgetRequired = null;
  @SerializedName("multi_event_conversion_attribution_window_seconds")
  private Long mMultiEventConversionAttributionWindowSeconds = null;
  @SerializedName("multi_optimization_goal_weight")
  private String mMultiOptimizationGoalWeight = null;
  @SerializedName("name")
  private String mName = null;
  @SerializedName("neko_has_mixed_promoted_objects")
  private Boolean mNekoHasMixedPromotedObjects = null;
  @SerializedName("neko_promoted_object_id")
  private Long mNekoPromotedObjectId = null;
  @SerializedName("neko_promoted_object_url")
  private String mNekoPromotedObjectUrl = null;
  @SerializedName("optimization_goal")
  private String mOptimizationGoal = null;
  @SerializedName("optimization_path")
  private List<Object> mOptimizationPath = null;
  @SerializedName("optimization_sub_event")
  private String mOptimizationSubEvent = null;
  @SerializedName("pacing_type")
  private List<String> mPacingType = null;
  @SerializedName("placement_soft_opt_out")
  private Object mPlacementSoftOptOut = null;
  @SerializedName("product_delivery_preference")
  private Object mProductDeliveryPreference = null;
  @SerializedName("promoted_object")
  private Object mPromotedObject = null;
  @SerializedName("recommendations")
  private List<Object> mRecommendations = null;
  @SerializedName("recurring_budget_semantics")
  private Boolean mRecurringBudgetSemantics = null;
  @SerializedName("regional_regulated_categories")
  private List<String> mRegionalRegulatedCategories = null;
  @SerializedName("regional_regulation_identities")
  private Object mRegionalRegulationIdentities = null;
  @SerializedName("review_feedback")
  private String mReviewFeedback = null;
  @SerializedName("rf_prediction_id")
  private String mRfPredictionId = null;
  @SerializedName("source_adset_id")
  private String mSourceAdsetId = null;
  @SerializedName("special_ad_categories")
  private List<String> mSpecialAdCategories = null;
  @SerializedName("start_time")
  private Object mStartTime = null;
  @SerializedName("status")
  private String mStatus = null;
  @SerializedName("targeting")
  private Object mTargeting = null;
  @SerializedName("targeting_optimization_types")
  private List<Object> mTargetingOptimizationTypes = null;
  @SerializedName("targetingsentencelines")
  private Object mTargetingsentencelines = null;
  @SerializedName("time_based_ad_rotation_id_blocks")
  private List<List<Long>> mTimeBasedAdRotationIdBlocks = null;
  @SerializedName("time_based_ad_rotation_intervals")
  private List<Long> mTimeBasedAdRotationIntervals = null;
  @SerializedName("top_observations")
  private List<String> mTopObservations = null;
  @SerializedName("updated_time")
  private Object mUpdatedTime = null;
  @SerializedName("use_new_app_click")
  private Boolean mUseNewAppClick = null;
  @SerializedName("use_upstream_event")
  private Boolean mUseUpstreamEvent = null;
  @SerializedName("value_rule_set_id")
  private Long mValueRuleSetId = null;
  @SerializedName("value_rules_applied")
  private Boolean mValueRulesApplied = null;
  protected static Gson gson = null;

  public AdCampaignGet() {
  }

  public String getId() {
    return getFieldId().toString();
  }
  public static AdCampaignGet loadJSON(String json, APIContext context, String header) {
    AdCampaignGet adCampaignGet = getGson().fromJson(json, AdCampaignGet.class);
    if (context.isDebug()) {
      JsonParser parser = new JsonParser();
      JsonElement o1 = parser.parse(json);
      JsonElement o2 = parser.parse(adCampaignGet.toString());
      if (o1.getAsJsonObject().get("__fb_trace_id__") != null) {
        o2.getAsJsonObject().add("__fb_trace_id__", o1.getAsJsonObject().get("__fb_trace_id__"));
      }
      if (!o1.equals(o2)) {
        context.log("[Warning] When parsing response, object is not consistent with JSON:");
        context.log("[JSON]" + o1);
        context.log("[Object]" + o2);
      }
    }
    adCampaignGet.context = context;
    adCampaignGet.rawValue = json;
    adCampaignGet.header = header;
    return adCampaignGet;
  }

  public static APINodeList<AdCampaignGet> parseResponse(String json, APIContext context, APIRequest request, String header) throws MalformedResponseException {
    APINodeList<AdCampaignGet> adCampaignGets = new APINodeList<AdCampaignGet>(request, json, header);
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
          adCampaignGets.add(loadJSON(arr.get(i).getAsJsonObject().toString(), context, header));
        };
        return adCampaignGets;
      } else if (result.isJsonObject()) {
        obj = result.getAsJsonObject();
        if (obj.has("data")) {
          if (obj.has("paging")) {
            JsonObject paging = obj.get("paging").getAsJsonObject();
            if (paging.has("cursors")) {
                JsonObject cursors = paging.get("cursors").getAsJsonObject();
                String before = cursors.has("before") ? cursors.get("before").getAsString() : null;
                String after = cursors.has("after") ? cursors.get("after").getAsString() : null;
                adCampaignGets.setCursors(before, after);
            }
            String previous = paging.has("previous") ? paging.get("previous").getAsString() : null;
            String next = paging.has("next") ? paging.get("next").getAsString() : null;
            adCampaignGets.setPaging(previous, next);
            if (context.hasAppSecret()) {
              adCampaignGets.setAppSecret(context.getAppSecretProof());
            }
          }
          if (obj.get("data").isJsonArray()) {
            // Second, check if it's a JSON array with "data"
            arr = obj.get("data").getAsJsonArray();
            for (int i = 0; i < arr.size(); i++) {
              adCampaignGets.add(loadJSON(arr.get(i).getAsJsonObject().toString(), context, header));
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
                  adCampaignGets.add(loadJSON(entry.getValue().toString(), context, header));
                }
                break;
              }
            }
            if (!isRedownload) {
              adCampaignGets.add(loadJSON(obj.toString(), context, header));
            }
          }
          return adCampaignGets;
        } else if (obj.has("images")) {
          // Fourth, check if it's a map of image objects
          obj = obj.get("images").getAsJsonObject();
          for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
              adCampaignGets.add(loadJSON(entry.getValue().toString(), context, header));
          }
          return adCampaignGets;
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
              adCampaignGets.add(loadJSON(value.toString(), context, header));
            } else {
              isIdIndexedArray = false;
              break;
            }
          }
          if (isIdIndexedArray) {
            return adCampaignGets;
          }

          // Sixth, check if it's pure JsonObject
          adCampaignGets.clear();
          adCampaignGets.add(loadJSON(json, context, header));
          return adCampaignGets;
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


  public Long getFieldAccountId() {
    return mAccountId;
  }

  public AdCampaignGet setFieldAccountId(Long value) {
    this.mAccountId = value;
    return this;
  }

  public Object getFieldActivities() {
    return mActivities;
  }

  public AdCampaignGet setFieldActivities(Object value) {
    this.mActivities = value;
    return this;
  }

  public Object getFieldAdSetGoal() {
    return mAdSetGoal;
  }

  public AdCampaignGet setFieldAdSetGoal(Object value) {
    this.mAdSetGoal = value;
    return this;
  }

  public List<Object> getFieldAdlabels() {
    return mAdlabels;
  }

  public AdCampaignGet setFieldAdlabels(List<Object> value) {
    this.mAdlabels = value;
    return this;
  }

  public List<Object> getFieldAdsetSchedule() {
    return mAdsetSchedule;
  }

  public AdCampaignGet setFieldAdsetSchedule(List<Object> value) {
    this.mAdsetSchedule = value;
    return this;
  }

  public Long getFieldAnchorEventAttributionWindowDays() {
    return mAnchorEventAttributionWindowDays;
  }

  public AdCampaignGet setFieldAnchorEventAttributionWindowDays(Long value) {
    this.mAnchorEventAttributionWindowDays = value;
    return this;
  }

  public Long getFieldAssetFeedId() {
    return mAssetFeedId;
  }

  public AdCampaignGet setFieldAssetFeedId(Long value) {
    this.mAssetFeedId = value;
    return this;
  }

  public String getFieldAttributionCountType() {
    return mAttributionCountType;
  }

  public AdCampaignGet setFieldAttributionCountType(String value) {
    this.mAttributionCountType = value;
    return this;
  }

  public List<Object> getFieldAttributionSpec() {
    return mAttributionSpec;
  }

  public AdCampaignGet setFieldAttributionSpec(List<Object> value) {
    this.mAttributionSpec = value;
    return this;
  }

  public String getFieldAutomaticManualState() {
    return mAutomaticManualState;
  }

  public AdCampaignGet setFieldAutomaticManualState(String value) {
    this.mAutomaticManualState = value;
    return this;
  }

  public Object getFieldBidAdjustments() {
    return mBidAdjustments;
  }

  public AdCampaignGet setFieldBidAdjustments(Object value) {
    this.mBidAdjustments = value;
    return this;
  }

  public Long getFieldBidAmount() {
    return mBidAmount;
  }

  public AdCampaignGet setFieldBidAmount(Long value) {
    this.mBidAmount = value;
    return this;
  }

  public Object getFieldBidConstraints() {
    return mBidConstraints;
  }

  public AdCampaignGet setFieldBidConstraints(Object value) {
    this.mBidConstraints = value;
    return this;
  }

  public Map<Long, Long> getFieldBidInfo() {
    return mBidInfo;
  }

  public AdCampaignGet setFieldBidInfo(Map<Long, Long> value) {
    this.mBidInfo = value;
    return this;
  }

  public List<Object> getFieldBidSchedules() {
    return mBidSchedules;
  }

  public AdCampaignGet setFieldBidSchedules(List<Object> value) {
    this.mBidSchedules = value;
    return this;
  }

  public String getFieldBidStrategy() {
    return mBidStrategy;
  }

  public AdCampaignGet setFieldBidStrategy(String value) {
    this.mBidStrategy = value;
    return this;
  }

  public String getFieldBillingEvent() {
    return mBillingEvent;
  }

  public AdCampaignGet setFieldBillingEvent(String value) {
    this.mBillingEvent = value;
    return this;
  }

  public Object getFieldBrandSafetyConfig() {
    return mBrandSafetyConfig;
  }

  public AdCampaignGet setFieldBrandSafetyConfig(Object value) {
    this.mBrandSafetyConfig = value;
    return this;
  }

  public String getFieldBudgetRemaining() {
    return mBudgetRemaining;
  }

  public AdCampaignGet setFieldBudgetRemaining(String value) {
    this.mBudgetRemaining = value;
    return this;
  }

  public Object getFieldCampaign() {
    return mCampaign;
  }

  public AdCampaignGet setFieldCampaign(Object value) {
    this.mCampaign = value;
    return this;
  }

  public Object getFieldCampaignActions() {
    return mCampaignActions;
  }

  public AdCampaignGet setFieldCampaignActions(Object value) {
    this.mCampaignActions = value;
    return this;
  }

  public String getFieldCampaignActiveTime() {
    return mCampaignActiveTime;
  }

  public AdCampaignGet setFieldCampaignActiveTime(String value) {
    this.mCampaignActiveTime = value;
    return this;
  }

  public String getFieldCampaignAttribution() {
    return mCampaignAttribution;
  }

  public AdCampaignGet setFieldCampaignAttribution(String value) {
    this.mCampaignAttribution = value;
    return this;
  }

  public Object getFieldCampaignGoal() {
    return mCampaignGoal;
  }

  public AdCampaignGet setFieldCampaignGoal(Object value) {
    this.mCampaignGoal = value;
    return this;
  }

  public Long getFieldCampaignId() {
    return mCampaignId;
  }

  public AdCampaignGet setFieldCampaignId(Long value) {
    this.mCampaignId = value;
    return this;
  }

  public String getFieldConfiguredStatus() {
    return mConfiguredStatus;
  }

  public AdCampaignGet setFieldConfiguredStatus(String value) {
    this.mConfiguredStatus = value;
    return this;
  }

  public Object getFieldContextualBundlingSpec() {
    return mContextualBundlingSpec;
  }

  public AdCampaignGet setFieldContextualBundlingSpec(Object value) {
    this.mContextualBundlingSpec = value;
    return this;
  }

  public Long getFieldConversionPixelId() {
    return mConversionPixelId;
  }

  public AdCampaignGet setFieldConversionPixelId(Long value) {
    this.mConversionPixelId = value;
    return this;
  }

  public Object getFieldCreatedTime() {
    return mCreatedTime;
  }

  public AdCampaignGet setFieldCreatedTime(Object value) {
    this.mCreatedTime = value;
    return this;
  }

  public List<String> getFieldCreativeSequence() {
    return mCreativeSequence;
  }

  public AdCampaignGet setFieldCreativeSequence(List<String> value) {
    this.mCreativeSequence = value;
    return this;
  }

  public String getFieldCreativeSequenceRepetitionPattern() {
    return mCreativeSequenceRepetitionPattern;
  }

  public AdCampaignGet setFieldCreativeSequenceRepetitionPattern(String value) {
    this.mCreativeSequenceRepetitionPattern = value;
    return this;
  }

  public String getFieldDailyBudget() {
    return mDailyBudget;
  }

  public AdCampaignGet setFieldDailyBudget(String value) {
    this.mDailyBudget = value;
    return this;
  }

  public String getFieldDailyMinSpendTarget() {
    return mDailyMinSpendTarget;
  }

  public AdCampaignGet setFieldDailyMinSpendTarget(String value) {
    this.mDailyMinSpendTarget = value;
    return this;
  }

  public String getFieldDailySpendCap() {
    return mDailySpendCap;
  }

  public AdCampaignGet setFieldDailySpendCap(String value) {
    this.mDailySpendCap = value;
    return this;
  }

  public Object getFieldDeliveryEstimate() {
    return mDeliveryEstimate;
  }

  public AdCampaignGet setFieldDeliveryEstimate(Object value) {
    this.mDeliveryEstimate = value;
    return this;
  }

  public String getFieldDestinationType() {
    return mDestinationType;
  }

  public AdCampaignGet setFieldDestinationType(String value) {
    this.mDestinationType = value;
    return this;
  }

  public String getFieldDsaBeneficiary() {
    return mDsaBeneficiary;
  }

  public AdCampaignGet setFieldDsaBeneficiary(String value) {
    this.mDsaBeneficiary = value;
    return this;
  }

  public String getFieldDsaPayor() {
    return mDsaPayor;
  }

  public AdCampaignGet setFieldDsaPayor(String value) {
    this.mDsaPayor = value;
    return this;
  }

  public String getFieldEffectiveStatus() {
    return mEffectiveStatus;
  }

  public AdCampaignGet setFieldEffectiveStatus(String value) {
    this.mEffectiveStatus = value;
    return this;
  }

  public Object getFieldEndTime() {
    return mEndTime;
  }

  public AdCampaignGet setFieldEndTime(Object value) {
    this.mEndTime = value;
    return this;
  }

  public Long getFieldExistingCustomerBudgetPercentage() {
    return mExistingCustomerBudgetPercentage;
  }

  public AdCampaignGet setFieldExistingCustomerBudgetPercentage(Long value) {
    this.mExistingCustomerBudgetPercentage = value;
    return this;
  }

  public List<Object> getFieldFrequencyControlSpecs() {
    return mFrequencyControlSpecs;
  }

  public AdCampaignGet setFieldFrequencyControlSpecs(List<Object> value) {
    this.mFrequencyControlSpecs = value;
    return this;
  }

  public Boolean getFieldHasActiveAcoAutoflowAd() {
    return mHasActiveAcoAutoflowAd;
  }

  public AdCampaignGet setFieldHasActiveAcoAutoflowAd(Boolean value) {
    this.mHasActiveAcoAutoflowAd = value;
    return this;
  }

  public Boolean getFieldHasActiveDaAcoAd() {
    return mHasActiveDaAcoAd;
  }

  public AdCampaignGet setFieldHasActiveDaAcoAd(Boolean value) {
    this.mHasActiveDaAcoAd = value;
    return this;
  }

  public Boolean getFieldHasBidSchedulesEnabled() {
    return mHasBidSchedulesEnabled;
  }

  public AdCampaignGet setFieldHasBidSchedulesEnabled(Boolean value) {
    this.mHasBidSchedulesEnabled = value;
    return this;
  }

  public Long getFieldId() {
    return mId;
  }

  public AdCampaignGet setFieldId(Long value) {
    this.mId = value;
    return this;
  }

  public Long getFieldInstagramUserId() {
    return mInstagramUserId;
  }

  public AdCampaignGet setFieldInstagramUserId(Long value) {
    this.mInstagramUserId = value;
    return this;
  }

  public Boolean getFieldIsAutobid() {
    return mIsAutobid;
  }

  public AdCampaignGet setFieldIsAutobid(Boolean value) {
    this.mIsAutobid = value;
    return this;
  }

  public Boolean getFieldIsAveragePricePacing() {
    return mIsAveragePricePacing;
  }

  public AdCampaignGet setFieldIsAveragePricePacing(Boolean value) {
    this.mIsAveragePricePacing = value;
    return this;
  }

  public Boolean getFieldIsBaSkipDelayedEligible() {
    return mIsBaSkipDelayedEligible;
  }

  public AdCampaignGet setFieldIsBaSkipDelayedEligible(Boolean value) {
    this.mIsBaSkipDelayedEligible = value;
    return this;
  }

  public Boolean getFieldIsBudgetScheduleEnabled() {
    return mIsBudgetScheduleEnabled;
  }

  public AdCampaignGet setFieldIsBudgetScheduleEnabled(Boolean value) {
    this.mIsBudgetScheduleEnabled = value;
    return this;
  }

  public Boolean getFieldIsDcFollowOptimized() {
    return mIsDcFollowOptimized;
  }

  public AdCampaignGet setFieldIsDcFollowOptimized(Boolean value) {
    this.mIsDcFollowOptimized = value;
    return this;
  }

  public Boolean getFieldIsDynamicCreative() {
    return mIsDynamicCreative;
  }

  public AdCampaignGet setFieldIsDynamicCreative(Boolean value) {
    this.mIsDynamicCreative = value;
    return this;
  }

  public Boolean getFieldIsDynamicCreativeFormatAutomation() {
    return mIsDynamicCreativeFormatAutomation;
  }

  public AdCampaignGet setFieldIsDynamicCreativeFormatAutomation(Boolean value) {
    this.mIsDynamicCreativeFormatAutomation = value;
    return this;
  }

  public Boolean getFieldIsDynamicCreativeOptimization() {
    return mIsDynamicCreativeOptimization;
  }

  public AdCampaignGet setFieldIsDynamicCreativeOptimization(Boolean value) {
    this.mIsDynamicCreativeOptimization = value;
    return this;
  }

  public Boolean getFieldIsIncrementalAttributionEnabled() {
    return mIsIncrementalAttributionEnabled;
  }

  public AdCampaignGet setFieldIsIncrementalAttributionEnabled(Boolean value) {
    this.mIsIncrementalAttributionEnabled = value;
    return this;
  }

  public Boolean getFieldIsOrganicAdJointOptimized() {
    return mIsOrganicAdJointOptimized;
  }

  public AdCampaignGet setFieldIsOrganicAdJointOptimized(Boolean value) {
    this.mIsOrganicAdJointOptimized = value;
    return this;
  }

  public Boolean getFieldIsSequencedConversionCreation() {
    return mIsSequencedConversionCreation;
  }

  public AdCampaignGet setFieldIsSequencedConversionCreation(Boolean value) {
    this.mIsSequencedConversionCreation = value;
    return this;
  }

  public List<Object> getFieldIssuesInfo() {
    return mIssuesInfo;
  }

  public AdCampaignGet setFieldIssuesInfo(List<Object> value) {
    this.mIssuesInfo = value;
    return this;
  }

  public Object getFieldLearningStageInfo() {
    return mLearningStageInfo;
  }

  public AdCampaignGet setFieldLearningStageInfo(Object value) {
    this.mLearningStageInfo = value;
    return this;
  }

  public String getFieldLifetimeBudget() {
    return mLifetimeBudget;
  }

  public AdCampaignGet setFieldLifetimeBudget(String value) {
    this.mLifetimeBudget = value;
    return this;
  }

  public Long getFieldLifetimeImps() {
    return mLifetimeImps;
  }

  public AdCampaignGet setFieldLifetimeImps(Long value) {
    this.mLifetimeImps = value;
    return this;
  }

  public String getFieldLifetimeMinSpendTarget() {
    return mLifetimeMinSpendTarget;
  }

  public AdCampaignGet setFieldLifetimeMinSpendTarget(String value) {
    this.mLifetimeMinSpendTarget = value;
    return this;
  }

  public String getFieldLifetimeSpendCap() {
    return mLifetimeSpendCap;
  }

  public AdCampaignGet setFieldLifetimeSpendCap(String value) {
    this.mLifetimeSpendCap = value;
    return this;
  }

  public Object getFieldLifetimeTargetSpend() {
    return mLifetimeTargetSpend;
  }

  public AdCampaignGet setFieldLifetimeTargetSpend(Object value) {
    this.mLifetimeTargetSpend = value;
    return this;
  }

  public Object getFieldLiveVideoAdCampaignConfig() {
    return mLiveVideoAdCampaignConfig;
  }

  public AdCampaignGet setFieldLiveVideoAdCampaignConfig(Object value) {
    this.mLiveVideoAdCampaignConfig = value;
    return this;
  }

  public String getFieldMaxBudgetSpendPercentage() {
    return mMaxBudgetSpendPercentage;
  }

  public AdCampaignGet setFieldMaxBudgetSpendPercentage(String value) {
    this.mMaxBudgetSpendPercentage = value;
    return this;
  }

  public String getFieldMinBudgetSpendPercentage() {
    return mMinBudgetSpendPercentage;
  }

  public AdCampaignGet setFieldMinBudgetSpendPercentage(String value) {
    this.mMinBudgetSpendPercentage = value;
    return this;
  }

  public Long getFieldMinimumBudgetRequired() {
    return mMinimumBudgetRequired;
  }

  public AdCampaignGet setFieldMinimumBudgetRequired(Long value) {
    this.mMinimumBudgetRequired = value;
    return this;
  }

  public Long getFieldMultiEventConversionAttributionWindowSeconds() {
    return mMultiEventConversionAttributionWindowSeconds;
  }

  public AdCampaignGet setFieldMultiEventConversionAttributionWindowSeconds(Long value) {
    this.mMultiEventConversionAttributionWindowSeconds = value;
    return this;
  }

  public String getFieldMultiOptimizationGoalWeight() {
    return mMultiOptimizationGoalWeight;
  }

  public AdCampaignGet setFieldMultiOptimizationGoalWeight(String value) {
    this.mMultiOptimizationGoalWeight = value;
    return this;
  }

  public String getFieldName() {
    return mName;
  }

  public AdCampaignGet setFieldName(String value) {
    this.mName = value;
    return this;
  }

  public Boolean getFieldNekoHasMixedPromotedObjects() {
    return mNekoHasMixedPromotedObjects;
  }

  public AdCampaignGet setFieldNekoHasMixedPromotedObjects(Boolean value) {
    this.mNekoHasMixedPromotedObjects = value;
    return this;
  }

  public Long getFieldNekoPromotedObjectId() {
    return mNekoPromotedObjectId;
  }

  public AdCampaignGet setFieldNekoPromotedObjectId(Long value) {
    this.mNekoPromotedObjectId = value;
    return this;
  }

  public String getFieldNekoPromotedObjectUrl() {
    return mNekoPromotedObjectUrl;
  }

  public AdCampaignGet setFieldNekoPromotedObjectUrl(String value) {
    this.mNekoPromotedObjectUrl = value;
    return this;
  }

  public String getFieldOptimizationGoal() {
    return mOptimizationGoal;
  }

  public AdCampaignGet setFieldOptimizationGoal(String value) {
    this.mOptimizationGoal = value;
    return this;
  }

  public List<Object> getFieldOptimizationPath() {
    return mOptimizationPath;
  }

  public AdCampaignGet setFieldOptimizationPath(List<Object> value) {
    this.mOptimizationPath = value;
    return this;
  }

  public String getFieldOptimizationSubEvent() {
    return mOptimizationSubEvent;
  }

  public AdCampaignGet setFieldOptimizationSubEvent(String value) {
    this.mOptimizationSubEvent = value;
    return this;
  }

  public List<String> getFieldPacingType() {
    return mPacingType;
  }

  public AdCampaignGet setFieldPacingType(List<String> value) {
    this.mPacingType = value;
    return this;
  }

  public Object getFieldPlacementSoftOptOut() {
    return mPlacementSoftOptOut;
  }

  public AdCampaignGet setFieldPlacementSoftOptOut(Object value) {
    this.mPlacementSoftOptOut = value;
    return this;
  }

  public Object getFieldProductDeliveryPreference() {
    return mProductDeliveryPreference;
  }

  public AdCampaignGet setFieldProductDeliveryPreference(Object value) {
    this.mProductDeliveryPreference = value;
    return this;
  }

  public Object getFieldPromotedObject() {
    return mPromotedObject;
  }

  public AdCampaignGet setFieldPromotedObject(Object value) {
    this.mPromotedObject = value;
    return this;
  }

  public List<Object> getFieldRecommendations() {
    return mRecommendations;
  }

  public AdCampaignGet setFieldRecommendations(List<Object> value) {
    this.mRecommendations = value;
    return this;
  }

  public Boolean getFieldRecurringBudgetSemantics() {
    return mRecurringBudgetSemantics;
  }

  public AdCampaignGet setFieldRecurringBudgetSemantics(Boolean value) {
    this.mRecurringBudgetSemantics = value;
    return this;
  }

  public List<String> getFieldRegionalRegulatedCategories() {
    return mRegionalRegulatedCategories;
  }

  public AdCampaignGet setFieldRegionalRegulatedCategories(List<String> value) {
    this.mRegionalRegulatedCategories = value;
    return this;
  }

  public Object getFieldRegionalRegulationIdentities() {
    return mRegionalRegulationIdentities;
  }

  public AdCampaignGet setFieldRegionalRegulationIdentities(Object value) {
    this.mRegionalRegulationIdentities = value;
    return this;
  }

  public String getFieldReviewFeedback() {
    return mReviewFeedback;
  }

  public AdCampaignGet setFieldReviewFeedback(String value) {
    this.mReviewFeedback = value;
    return this;
  }

  public String getFieldRfPredictionId() {
    return mRfPredictionId;
  }

  public AdCampaignGet setFieldRfPredictionId(String value) {
    this.mRfPredictionId = value;
    return this;
  }

  public String getFieldSourceAdsetId() {
    return mSourceAdsetId;
  }

  public AdCampaignGet setFieldSourceAdsetId(String value) {
    this.mSourceAdsetId = value;
    return this;
  }

  public List<String> getFieldSpecialAdCategories() {
    return mSpecialAdCategories;
  }

  public AdCampaignGet setFieldSpecialAdCategories(List<String> value) {
    this.mSpecialAdCategories = value;
    return this;
  }

  public Object getFieldStartTime() {
    return mStartTime;
  }

  public AdCampaignGet setFieldStartTime(Object value) {
    this.mStartTime = value;
    return this;
  }

  public String getFieldStatus() {
    return mStatus;
  }

  public AdCampaignGet setFieldStatus(String value) {
    this.mStatus = value;
    return this;
  }

  public Object getFieldTargeting() {
    return mTargeting;
  }

  public AdCampaignGet setFieldTargeting(Object value) {
    this.mTargeting = value;
    return this;
  }

  public List<Object> getFieldTargetingOptimizationTypes() {
    return mTargetingOptimizationTypes;
  }

  public AdCampaignGet setFieldTargetingOptimizationTypes(List<Object> value) {
    this.mTargetingOptimizationTypes = value;
    return this;
  }

  public Object getFieldTargetingsentencelines() {
    return mTargetingsentencelines;
  }

  public AdCampaignGet setFieldTargetingsentencelines(Object value) {
    this.mTargetingsentencelines = value;
    return this;
  }

  public List<List<Long>> getFieldTimeBasedAdRotationIdBlocks() {
    return mTimeBasedAdRotationIdBlocks;
  }

  public AdCampaignGet setFieldTimeBasedAdRotationIdBlocks(List<List<Long>> value) {
    this.mTimeBasedAdRotationIdBlocks = value;
    return this;
  }

  public List<Long> getFieldTimeBasedAdRotationIntervals() {
    return mTimeBasedAdRotationIntervals;
  }

  public AdCampaignGet setFieldTimeBasedAdRotationIntervals(List<Long> value) {
    this.mTimeBasedAdRotationIntervals = value;
    return this;
  }

  public List<String> getFieldTopObservations() {
    return mTopObservations;
  }

  public AdCampaignGet setFieldTopObservations(List<String> value) {
    this.mTopObservations = value;
    return this;
  }

  public Object getFieldUpdatedTime() {
    return mUpdatedTime;
  }

  public AdCampaignGet setFieldUpdatedTime(Object value) {
    this.mUpdatedTime = value;
    return this;
  }

  public Boolean getFieldUseNewAppClick() {
    return mUseNewAppClick;
  }

  public AdCampaignGet setFieldUseNewAppClick(Boolean value) {
    this.mUseNewAppClick = value;
    return this;
  }

  public Boolean getFieldUseUpstreamEvent() {
    return mUseUpstreamEvent;
  }

  public AdCampaignGet setFieldUseUpstreamEvent(Boolean value) {
    this.mUseUpstreamEvent = value;
    return this;
  }

  public Long getFieldValueRuleSetId() {
    return mValueRuleSetId;
  }

  public AdCampaignGet setFieldValueRuleSetId(Long value) {
    this.mValueRuleSetId = value;
    return this;
  }

  public Boolean getFieldValueRulesApplied() {
    return mValueRulesApplied;
  }

  public AdCampaignGet setFieldValueRulesApplied(Boolean value) {
    this.mValueRulesApplied = value;
    return this;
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

  public AdCampaignGet copyFrom(AdCampaignGet instance) {
    this.mAccountId = instance.mAccountId;
    this.mActivities = instance.mActivities;
    this.mAdSetGoal = instance.mAdSetGoal;
    this.mAdlabels = instance.mAdlabels;
    this.mAdsetSchedule = instance.mAdsetSchedule;
    this.mAnchorEventAttributionWindowDays = instance.mAnchorEventAttributionWindowDays;
    this.mAssetFeedId = instance.mAssetFeedId;
    this.mAttributionCountType = instance.mAttributionCountType;
    this.mAttributionSpec = instance.mAttributionSpec;
    this.mAutomaticManualState = instance.mAutomaticManualState;
    this.mBidAdjustments = instance.mBidAdjustments;
    this.mBidAmount = instance.mBidAmount;
    this.mBidConstraints = instance.mBidConstraints;
    this.mBidInfo = instance.mBidInfo;
    this.mBidSchedules = instance.mBidSchedules;
    this.mBidStrategy = instance.mBidStrategy;
    this.mBillingEvent = instance.mBillingEvent;
    this.mBrandSafetyConfig = instance.mBrandSafetyConfig;
    this.mBudgetRemaining = instance.mBudgetRemaining;
    this.mCampaign = instance.mCampaign;
    this.mCampaignActions = instance.mCampaignActions;
    this.mCampaignActiveTime = instance.mCampaignActiveTime;
    this.mCampaignAttribution = instance.mCampaignAttribution;
    this.mCampaignGoal = instance.mCampaignGoal;
    this.mCampaignId = instance.mCampaignId;
    this.mConfiguredStatus = instance.mConfiguredStatus;
    this.mContextualBundlingSpec = instance.mContextualBundlingSpec;
    this.mConversionPixelId = instance.mConversionPixelId;
    this.mCreatedTime = instance.mCreatedTime;
    this.mCreativeSequence = instance.mCreativeSequence;
    this.mCreativeSequenceRepetitionPattern = instance.mCreativeSequenceRepetitionPattern;
    this.mDailyBudget = instance.mDailyBudget;
    this.mDailyMinSpendTarget = instance.mDailyMinSpendTarget;
    this.mDailySpendCap = instance.mDailySpendCap;
    this.mDeliveryEstimate = instance.mDeliveryEstimate;
    this.mDestinationType = instance.mDestinationType;
    this.mDsaBeneficiary = instance.mDsaBeneficiary;
    this.mDsaPayor = instance.mDsaPayor;
    this.mEffectiveStatus = instance.mEffectiveStatus;
    this.mEndTime = instance.mEndTime;
    this.mExistingCustomerBudgetPercentage = instance.mExistingCustomerBudgetPercentage;
    this.mFrequencyControlSpecs = instance.mFrequencyControlSpecs;
    this.mHasActiveAcoAutoflowAd = instance.mHasActiveAcoAutoflowAd;
    this.mHasActiveDaAcoAd = instance.mHasActiveDaAcoAd;
    this.mHasBidSchedulesEnabled = instance.mHasBidSchedulesEnabled;
    this.mId = instance.mId;
    this.mInstagramUserId = instance.mInstagramUserId;
    this.mIsAutobid = instance.mIsAutobid;
    this.mIsAveragePricePacing = instance.mIsAveragePricePacing;
    this.mIsBaSkipDelayedEligible = instance.mIsBaSkipDelayedEligible;
    this.mIsBudgetScheduleEnabled = instance.mIsBudgetScheduleEnabled;
    this.mIsDcFollowOptimized = instance.mIsDcFollowOptimized;
    this.mIsDynamicCreative = instance.mIsDynamicCreative;
    this.mIsDynamicCreativeFormatAutomation = instance.mIsDynamicCreativeFormatAutomation;
    this.mIsDynamicCreativeOptimization = instance.mIsDynamicCreativeOptimization;
    this.mIsIncrementalAttributionEnabled = instance.mIsIncrementalAttributionEnabled;
    this.mIsOrganicAdJointOptimized = instance.mIsOrganicAdJointOptimized;
    this.mIsSequencedConversionCreation = instance.mIsSequencedConversionCreation;
    this.mIssuesInfo = instance.mIssuesInfo;
    this.mLearningStageInfo = instance.mLearningStageInfo;
    this.mLifetimeBudget = instance.mLifetimeBudget;
    this.mLifetimeImps = instance.mLifetimeImps;
    this.mLifetimeMinSpendTarget = instance.mLifetimeMinSpendTarget;
    this.mLifetimeSpendCap = instance.mLifetimeSpendCap;
    this.mLifetimeTargetSpend = instance.mLifetimeTargetSpend;
    this.mLiveVideoAdCampaignConfig = instance.mLiveVideoAdCampaignConfig;
    this.mMaxBudgetSpendPercentage = instance.mMaxBudgetSpendPercentage;
    this.mMinBudgetSpendPercentage = instance.mMinBudgetSpendPercentage;
    this.mMinimumBudgetRequired = instance.mMinimumBudgetRequired;
    this.mMultiEventConversionAttributionWindowSeconds = instance.mMultiEventConversionAttributionWindowSeconds;
    this.mMultiOptimizationGoalWeight = instance.mMultiOptimizationGoalWeight;
    this.mName = instance.mName;
    this.mNekoHasMixedPromotedObjects = instance.mNekoHasMixedPromotedObjects;
    this.mNekoPromotedObjectId = instance.mNekoPromotedObjectId;
    this.mNekoPromotedObjectUrl = instance.mNekoPromotedObjectUrl;
    this.mOptimizationGoal = instance.mOptimizationGoal;
    this.mOptimizationPath = instance.mOptimizationPath;
    this.mOptimizationSubEvent = instance.mOptimizationSubEvent;
    this.mPacingType = instance.mPacingType;
    this.mPlacementSoftOptOut = instance.mPlacementSoftOptOut;
    this.mProductDeliveryPreference = instance.mProductDeliveryPreference;
    this.mPromotedObject = instance.mPromotedObject;
    this.mRecommendations = instance.mRecommendations;
    this.mRecurringBudgetSemantics = instance.mRecurringBudgetSemantics;
    this.mRegionalRegulatedCategories = instance.mRegionalRegulatedCategories;
    this.mRegionalRegulationIdentities = instance.mRegionalRegulationIdentities;
    this.mReviewFeedback = instance.mReviewFeedback;
    this.mRfPredictionId = instance.mRfPredictionId;
    this.mSourceAdsetId = instance.mSourceAdsetId;
    this.mSpecialAdCategories = instance.mSpecialAdCategories;
    this.mStartTime = instance.mStartTime;
    this.mStatus = instance.mStatus;
    this.mTargeting = instance.mTargeting;
    this.mTargetingOptimizationTypes = instance.mTargetingOptimizationTypes;
    this.mTargetingsentencelines = instance.mTargetingsentencelines;
    this.mTimeBasedAdRotationIdBlocks = instance.mTimeBasedAdRotationIdBlocks;
    this.mTimeBasedAdRotationIntervals = instance.mTimeBasedAdRotationIntervals;
    this.mTopObservations = instance.mTopObservations;
    this.mUpdatedTime = instance.mUpdatedTime;
    this.mUseNewAppClick = instance.mUseNewAppClick;
    this.mUseUpstreamEvent = instance.mUseUpstreamEvent;
    this.mValueRuleSetId = instance.mValueRuleSetId;
    this.mValueRulesApplied = instance.mValueRulesApplied;
    this.context = instance.context;
    this.rawValue = instance.rawValue;
    return this;
  }

  public static APIRequest.ResponseParser<AdCampaignGet> getParser() {
    return new APIRequest.ResponseParser<AdCampaignGet>() {
      public APINodeList<AdCampaignGet> parseResponse(String response, APIContext context, APIRequest<AdCampaignGet> request, String header) throws MalformedResponseException {
        return AdCampaignGet.parseResponse(response, context, request, header);
      }
    };
  }
}
