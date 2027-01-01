package com.cms.ad.sdk.request;

import androidx.core.app.NotificationCompat;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.UserInfo;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSlotPoint;
import com.cms.ad.sdk.core.SubDisplayPointLifecycle;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.SubSlot;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.util.UniqueIdGenerator;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dd1;
import defpackage.t76;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0017J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\rJ\u0006\u0010\u001d\u001a\u00020\rJ\u0006\u0010\u001e\u001a\u00020\u001fJ\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180%J\u0010\u0010&\u001a\u0004\u0018\u00010\u00182\u0006\u0010'\u001a\u00020\rJ\u0015\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u0003H\u0000¢\u0006\u0002\b*J\u0006\u0010+\u001a\u00020\u001fJ\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020-J\u0006\u0010/\u001a\u00020\u001fJ\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u001f\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u00103\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020-HÖ\u0081\u0004J\n\u00106\u001a\u00020\rHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00067"}, d2 = {"Lcom/cms/ad/sdk/request/SubSlotState;", "", "adServiceConfig", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "subSlot", "Lcom/cms/ad/sdk/serviceconfig/SubSlot;", "<init>", "(Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;Lcom/cms/ad/sdk/serviceconfig/SubSlot;)V", "getAdServiceConfig", "()Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "getSubSlot", "()Lcom/cms/ad/sdk/serviceconfig/SubSlot;", "TAG", "", "getTAG", "()Ljava/lang/String;", "loadState", "Lcom/cms/ad/sdk/api/Const$LoadType;", "getLoadState", "()Lcom/cms/ad/sdk/api/Const$LoadType;", "setLoadState", "(Lcom/cms/ad/sdk/api/Const$LoadType;)V", "adUnitStateMap", "", "Lcom/cms/ad/sdk/request/AdUnitState;", "linkId", "getParam", "setLinkId", "", "getLinkId", "isLoading", "", "subDisplayPointLifecycle", "Lcom/cms/ad/sdk/core/SubDisplayPointLifecycle;", "getSubDisplayPointLifecycle", "()Lcom/cms/ad/sdk/core/SubDisplayPointLifecycle;", "getAdUnitList", "", "getAdUnitState", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "updateGamDeliveryCpmFrom", "newConfig", "updateGamDeliveryCpmFrom$cms_ad_sdk_release", "isAdUnitAllLoadFail", "getFailAdSize", "", "getSuccessAdSize", "isAdUnitAllLoaded", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubSlotState {

    @NotNull
    private final String TAG;

    @Nullable
    private final AdServiceConfig adServiceConfig;

    @NotNull
    private Map<String, AdUnitState> adUnitStateMap;

    @NotNull
    private String linkId;

    @NotNull
    private Const.LoadType loadState;

    @NotNull
    private final SubDisplayPointLifecycle subDisplayPointLifecycle;

    @NotNull
    private final SubSlot subSlot;

    public SubSlotState(@Nullable AdServiceConfig adServiceConfig, @NotNull SubSlot subSlot) {
        subSlot.getClass();
        this.adServiceConfig = adServiceConfig;
        this.subSlot = subSlot;
        this.TAG = "SubDisplayPointState";
        this.loadState = Const.LoadType.IDLE;
        List<UnitConfig> requestableUnits$cms_ad_sdk_release = adServiceConfig != null ? adServiceConfig.getRequestableUnits$cms_ad_sdk_release(subSlot) : null;
        List<UnitConfig> list = requestableUnits$cms_ad_sdk_release == null ? EmptyList.INSTANCE : requestableUnits$cms_ad_sdk_release;
        int iB = t76.b(dd1.o(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB < 16 ? 16 : iB);
        for (Object obj : list) {
            linkedHashMap.put(((UnitConfig) obj).getAdUnitId(), obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(t76.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), new AdUnitState(this, (UnitConfig) entry.getValue()));
        }
        this.adUnitStateMap = linkedHashMap2;
        this.linkId = UniqueIdGenerator.generateIdWithPrefix$default(UniqueIdGenerator.INSTANCE, "link", false, 2, null);
        this.subDisplayPointLifecycle = new SubDisplayPointLifecycle() { // from class: com.cms.ad.sdk.request.SubSlotState$subDisplayPointLifecycle$1
            private long canShowStart;
            private long firstClickTime;
            private boolean isUploadClickTime;
            private long showStart;
            private long startRequestSubDisplayPointAd;

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void canShowEnd(long endTime, boolean success, AdError adError, AdUnitState adnUnitState, ResponseInfo responseInfo, boolean isInnerCall, Map<String, String> mapForPoint) {
                String message;
                adnUnitState.getClass();
                mapForPoint.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("duration", String.valueOf(endTime - this.canShowStart));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                linkedHashMap3.putAll(getSlotCommonParams(linkedHashMap4));
                linkedHashMap3.putAll(adnUnitState.getParam());
                linkedHashMap3.putAll(mapForPoint);
                linkedHashMap3.put("start_type", (isInnerCall ? Const.CanShowStartType.SDK : Const.CanShowStartType.APP).getValue());
                if (success) {
                    linkedHashMap3.put("code", "200");
                    ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_CAN_SHOW_END, linkedHashMap3);
                    return;
                }
                linkedHashMap3.put("code", String.valueOf(adError != null ? adError.getCode() : 0));
                if (adError == null || (message = adError.getMessage()) == null) {
                    message = "";
                }
                linkedHashMap3.put(NotificationCompat.CATEGORY_MESSAGE, message);
                ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_CAN_SHOW_END, linkedHashMap3);
            }

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void canShowStart(long startTime, AdUnitState adnUnitState, ResponseInfo responseInfo, boolean isInnerCall, Map<String, String> mapForPoint) {
                adnUnitState.getClass();
                mapForPoint.getClass();
                this.canShowStart = startTime;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                linkedHashMap3.putAll(getSlotCommonParams(linkedHashMap4));
                linkedHashMap3.putAll(adnUnitState.getParam());
                linkedHashMap3.putAll(mapForPoint);
                linkedHashMap3.put("start_type", (isInnerCall ? Const.CanShowStartType.SDK : Const.CanShowStartType.APP).getValue());
                ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_CAN_SHOW_START, linkedHashMap3);
            }

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void click(AdUnitState adnUnitState, ResponseInfo responseInfo, Map<String, String> mapForPoint) {
                adnUnitState.getClass();
                mapForPoint.getClass();
                this.firstClickTime = System.currentTimeMillis();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                linkedHashMap3.putAll(getSlotCommonParams(linkedHashMap4));
                linkedHashMap3.putAll(adnUnitState.getParam());
                linkedHashMap3.putAll(mapForPoint);
                if (!this.isUploadClickTime) {
                    this.isUploadClickTime = true;
                    linkedHashMap3.put("showtofirstclick_duration", String.valueOf(this.firstClickTime - this.canShowStart));
                }
                ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_CLICK, linkedHashMap3);
            }

            /* JADX WARN: Code duplicated, block: B:16:0x002c A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:6:0x0019, B:8:0x001f, B:17:0x0030, B:16:0x002c), top: B:26:0x0019 }] */
            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void close(AdUnitState adnUnitState, ResponseInfo responseInfo, Map<String, String> mapForPoint) {
                String reportAdSourceName$cms_ad_sdk_release;
                adnUnitState.getClass();
                mapForPoint.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                if (responseInfo != null) {
                    try {
                        reportAdSourceName$cms_ad_sdk_release = responseInfo.getReportAdSourceName$cms_ad_sdk_release();
                        if (reportAdSourceName$cms_ad_sdk_release == null) {
                            reportAdSourceName$cms_ad_sdk_release = adnUnitState.getAdNetWorkName();
                        } else {
                            if (StringsKt.V(reportAdSourceName$cms_ad_sdk_release)) {
                                reportAdSourceName$cms_ad_sdk_release = null;
                            }
                            if (reportAdSourceName$cms_ad_sdk_release == null) {
                                reportAdSourceName$cms_ad_sdk_release = adnUnitState.getAdNetWorkName();
                            }
                        }
                        linkedHashMap4.put(ReportManager.KEY_AD_SOURCE_NAME, reportAdSourceName$cms_ad_sdk_release);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    reportAdSourceName$cms_ad_sdk_release = adnUnitState.getAdNetWorkName();
                    linkedHashMap4.put(ReportManager.KEY_AD_SOURCE_NAME, reportAdSourceName$cms_ad_sdk_release);
                }
                linkedHashMap3.putAll(getSlotCommonParams(linkedHashMap4));
                linkedHashMap3.putAll(adnUnitState.getParam());
                linkedHashMap3.putAll(mapForPoint);
                if (this.firstClickTime != 0) {
                    linkedHashMap3.put("firstclicktoclose_duration", String.valueOf(System.currentTimeMillis() - this.firstClickTime));
                } else {
                    linkedHashMap3.put("firstclicktoclose_duration", "");
                }
                linkedHashMap3.put("showtoclose_duration", String.valueOf(System.currentTimeMillis() - this.showStart));
                ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_CLOSE, linkedHashMap3);
            }

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void earnMoney(AdUnitState adnUnitState, ResponseInfo responseInfo, Map<String, String> mapForPoint) {
                adnUnitState.getClass();
                mapForPoint.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                linkedHashMap3.putAll(getSlotCommonParams(linkedHashMap4));
                linkedHashMap3.putAll(adnUnitState.getParam());
                linkedHashMap3.putAll(mapForPoint);
                ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_EARN_MONEY, linkedHashMap3);
            }

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void endRequestSubDisplayPoint(long endTime, boolean success, AdError adError, AdSlotPoint adnSlotPoint, AdUnitState adnUnitState, ResponseInfo responseInfo) {
                Map<String, Object> mapD;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                linkedHashMap3.putAll(getSlotCommonParams(linkedHashMap4));
                linkedHashMap3.put("duration", String.valueOf(endTime - this.startRequestSubDisplayPointAd));
                if (!success) {
                    linkedHashMap3.put("code", String.valueOf(adError != null ? Integer.valueOf(adError.getCode()) : null));
                    linkedHashMap3.put(NotificationCompat.CATEGORY_MESSAGE, String.valueOf(adError != null ? adError.getMessage() : null));
                    ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_REQUEST_FAIL, linkedHashMap3);
                } else {
                    linkedHashMap3.put("code", "200");
                    if (adnUnitState == null || (mapD = adnUnitState.getParam()) == null) {
                        mapD = b.d();
                    }
                    linkedHashMap3.putAll(mapD);
                    ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_REQUEST_SUCCESS, linkedHashMap3);
                }
            }

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void endRequestSubDisplayPointForEndPoint(long endTime, boolean success, AdError adError, AdSlotPoint adnSlotPoint, AdUnitState adnUnitState, ResponseInfo responseInfo, boolean needCheckAllAdUnitState) {
                SubSlotState subSlotState;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                linkedHashMap3.putAll(getSlotCommonParams(linkedHashMap4));
                linkedHashMap3.put("duration", String.valueOf(endTime - this.startRequestSubDisplayPointAd));
                if (!needCheckAllAdUnitState) {
                    linkedHashMap3.put("code", String.valueOf(adError != null ? Integer.valueOf(adError.getCode()) : null));
                    linkedHashMap3.put(NotificationCompat.CATEGORY_MESSAGE, String.valueOf(adError != null ? adError.getMessage() : null));
                    ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_REQUEST_END, linkedHashMap3);
                } else {
                    if (adnUnitState == null || (subSlotState = adnUnitState.getSubSlotState()) == null || !subSlotState.isAdUnitAllLoaded()) {
                        return;
                    }
                    if (adnUnitState.getSubSlotState().getSuccessAdSize() != 0) {
                        linkedHashMap3.put("code", "200");
                    }
                    ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_REQUEST_END, linkedHashMap3);
                }
            }

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public Map<String, Object> getSlotCommonParams(Map<String, ? extends Object> inputMap) {
                String channelNameEnable;
                String channelNameEnable2;
                UserInfo userInfo;
                Const.UserType userType;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put(ReportManager.KEY_SUB_SLOT_ID, this.this$0.getSubSlot().getSubSlotId());
                linkedHashMap3.put("subdp_name", this.this$0.getSubSlot().getSubSlotName());
                linkedHashMap3.put(ReportManager.KEY_SUB_SLOT_LINK_ID, this.this$0.linkId);
                linkedHashMap3.put("dp_id", this.this$0.getSubSlot().getSlotId());
                linkedHashMap3.put("dp_name", this.this$0.getSubSlot().getSlotName());
                AdServiceConfig adServiceConfig2 = this.this$0.getAdServiceConfig();
                Object objValueOf = "";
                if (adServiceConfig2 == null || (channelNameEnable = adServiceConfig2.getChannelNameEnable()) == null) {
                    channelNameEnable = "";
                }
                linkedHashMap3.put(ReportManager.KEY_SLOT_CHANNEL_NAME, channelNameEnable);
                linkedHashMap3.put("ad_type", String.valueOf(this.this$0.getSubSlot().getAdType().getValue()));
                linkedHashMap3.put("strategy_id", this.this$0.getSubSlot().getStrategyId());
                AdServiceConfig adServiceConfig3 = this.this$0.getAdServiceConfig();
                linkedHashMap3.put("setbottom_mediation", String.valueOf(adServiceConfig3 != null ? Integer.valueOf(adServiceConfig3.getFallbackChannel()) : null));
                AdServiceConfig adServiceConfig4 = this.this$0.getAdServiceConfig();
                if (adServiceConfig4 == null || (channelNameEnable2 = adServiceConfig4.getChannelNameEnable()) == null) {
                    channelNameEnable2 = "";
                }
                linkedHashMap3.put("set_mediation", channelNameEnable2);
                linkedHashMap3.put("strategy_usergroup_id", this.this$0.getSubSlot().getCrowId());
                linkedHashMap3.put("strategy_abtgroup_id", this.this$0.getSubSlot().getTestGroupId());
                linkedHashMap3.put("strategy_abt_id", this.this$0.getSubSlot().getTestId());
                linkedHashMap3.put("strategy_abtusergroup_id", this.this$0.getSubSlot().getTestCrowdId());
                linkedHashMap3.put("strategy_template_name", this.this$0.getSubSlot().getTemplateType());
                linkedHashMap3.put("is_ads_vip", this.this$0.getSubSlot().getUserType());
                linkedHashMap3.put("is_abt", Integer.valueOf((this.this$0.getSubSlot().getTestId().length() == 0 ? 1 : 0) ^ 1));
                linkedHashMap3.put("is_compare_prices", Integer.valueOf(this.this$0.getSubSlot().getComparePrice()));
                linkedHashMap3.put("strategy_user_type", this.this$0.getSubSlot().getUserType());
                CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
                if (cmsSdkConfig != null && (userInfo = cmsSdkConfig.getUserInfo()) != null && (userType = userInfo.getUserType()) != null) {
                    objValueOf = Integer.valueOf(userType.getValue());
                }
                linkedHashMap3.put("app_user_type", objValueOf);
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (inputMap != null) {
                    linkedHashMap3.putAll(inputMap);
                }
                linkedHashMap4.put(ReportManager.KEY_SLOT, linkedHashMap3);
                return linkedHashMap4;
            }

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void receiveShowRequest(AdUnitState adnUnitState, ResponseInfo responseInfo, Map<String, String> mapForPoint) {
                adnUnitState.getClass();
                mapForPoint.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                linkedHashMap3.putAll(getSlotCommonParams(linkedHashMap4));
                linkedHashMap3.putAll(adnUnitState.getParam());
                linkedHashMap3.putAll(mapForPoint);
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_RECEIVE_SHOW_REQUEST, linkedHashMap3);
            }

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void showEnd(long endTime, AdUnitState adnUnitState, boolean success, AdError adError, AdSlotPoint adnSlotPoint, ResponseInfo responseInfo, Map<String, String> mapForPoint) {
                String secondEcpm;
                String ecpm;
                String adnName;
                adnUnitState.getClass();
                mapForPoint.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                linkedHashMap3.putAll(getSlotCommonParams(linkedHashMap4));
                linkedHashMap3.putAll(adnUnitState.getParam());
                linkedHashMap3.putAll(mapForPoint);
                linkedHashMap3.put("duration", Long.valueOf(System.currentTimeMillis() - this.showStart));
                if (adnSlotPoint != null && (adnName = adnSlotPoint.getAdnName()) != null) {
                    linkedHashMap3.put("adn_name", adnName);
                }
                if (adnSlotPoint != null && (ecpm = adnSlotPoint.getEcpm()) != null) {
                    linkedHashMap3.put("ecpm", ecpm);
                }
                if (adnSlotPoint != null && (secondEcpm = adnSlotPoint.getSecondEcpm()) != null) {
                    linkedHashMap3.put("second_ecpm", secondEcpm);
                }
                if (success) {
                    linkedHashMap3.put("code", "200");
                    ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_SHOW_LISTEN_SUCCESS, linkedHashMap3);
                } else {
                    linkedHashMap3.put("code", String.valueOf(adError != null ? Integer.valueOf(adError.getCode()) : null));
                    linkedHashMap3.put(NotificationCompat.CATEGORY_MESSAGE, String.valueOf(adError != null ? adError.getMessage() : null));
                    ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_SHOW_LISTEN_FAIL, linkedHashMap3);
                }
            }

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void showStart(long startTime, AdUnitState adnUnitState, ResponseInfo responseInfo, Map<String, String> mapForPoint) {
                adnUnitState.getClass();
                mapForPoint.getClass();
                this.showStart = System.currentTimeMillis();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (responseInfo != null) {
                    ResponseInfo.INSTANCE.fillPointMap(linkedHashMap4, responseInfo);
                }
                linkedHashMap3.putAll(getSlotCommonParams(linkedHashMap4));
                linkedHashMap3.putAll(adnUnitState.getParam());
                linkedHashMap3.putAll(mapForPoint);
                ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_SHOW, linkedHashMap3);
            }

            @Override // com.cms.ad.sdk.core.SubDisplayPointLifecycle
            public void startRequestSubDisplayPoint(long startTime, Const.RequestType requestType) {
                requestType.getClass();
                this.startRequestSubDisplayPointAd = startTime;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.putAll(SubDisplayPointLifecycle.getSlotCommonParams$default(this, null, 1, null));
                linkedHashMap3.put("request_type", requestType.getValue());
                ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_SLOT_REQUEST, linkedHashMap3);
            }
        };
    }

    public static /* synthetic */ SubSlotState copy$default(SubSlotState subSlotState, AdServiceConfig adServiceConfig, SubSlot subSlot, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            adServiceConfig = subSlotState.adServiceConfig;
        }
        if ((i2 & 2) != 0) {
            subSlot = subSlotState.subSlot;
        }
        return subSlotState.copy(adServiceConfig, subSlot);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdServiceConfig getAdServiceConfig() {
        return this.adServiceConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SubSlot getSubSlot() {
        return this.subSlot;
    }

    @NotNull
    public final SubSlotState copy(@Nullable AdServiceConfig adServiceConfig, @NotNull SubSlot subSlot) {
        subSlot.getClass();
        return new SubSlotState(adServiceConfig, subSlot);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubSlotState)) {
            return false;
        }
        SubSlotState subSlotState = (SubSlotState) other;
        return Intrinsics.b(this.adServiceConfig, subSlotState.adServiceConfig) && Intrinsics.b(this.subSlot, subSlotState.subSlot);
    }

    @Nullable
    public final AdServiceConfig getAdServiceConfig() {
        return this.adServiceConfig;
    }

    @NotNull
    public final List<AdUnitState> getAdUnitList() {
        return CollectionsKt.q0(this.adUnitStateMap.values());
    }

    @Nullable
    public final AdUnitState getAdUnitState(@NotNull String adUnitId) {
        adUnitId.getClass();
        List<AdUnitState> adUnitList = getAdUnitList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : adUnitList) {
            if (Intrinsics.b(((AdUnitState) obj).getAdUnitId(), adUnitId)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (AdUnitState) arrayList.get(0);
    }

    public final int getFailAdSize() {
        Map<String, AdUnitState> map = this.adUnitStateMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, AdUnitState> entry : map.entrySet()) {
            if (entry.getValue().getLoadState() == Const.LoadType.FAIL) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.size();
    }

    @NotNull
    public final String getLinkId() {
        return this.linkId;
    }

    @NotNull
    public final Const.LoadType getLoadState() {
        return this.loadState;
    }

    @NotNull
    public final Map<String, Object> getParam() {
        return SubDisplayPointLifecycle.getSlotCommonParams$default(this.subDisplayPointLifecycle, null, 1, null);
    }

    @NotNull
    public final SubDisplayPointLifecycle getSubDisplayPointLifecycle() {
        return this.subDisplayPointLifecycle;
    }

    @NotNull
    public final SubSlot getSubSlot() {
        return this.subSlot;
    }

    public final int getSuccessAdSize() {
        Map<String, AdUnitState> map = this.adUnitStateMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, AdUnitState> entry : map.entrySet()) {
            if (entry.getValue().getLoadState() == Const.LoadType.SUCCESS) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.size();
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    public int hashCode() {
        AdServiceConfig adServiceConfig = this.adServiceConfig;
        return this.subSlot.hashCode() + ((adServiceConfig == null ? 0 : adServiceConfig.hashCode()) * 31);
    }

    public final boolean isAdUnitAllLoadFail() {
        int size = this.adUnitStateMap.size();
        Map<String, AdUnitState> map = this.adUnitStateMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, AdUnitState> entry : map.entrySet()) {
            if (entry.getValue().getLoadState() == Const.LoadType.FAIL) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return size == linkedHashMap.size();
    }

    public final boolean isAdUnitAllLoaded() {
        return this.adUnitStateMap.size() == getSuccessAdSize() + getFailAdSize();
    }

    public final boolean isLoading() {
        return this.loadState == Const.LoadType.LOADING;
    }

    public final void setLinkId(@NotNull String linkId) {
        linkId.getClass();
        this.linkId = linkId;
    }

    public final void setLoadState(@NotNull Const.LoadType loadType) {
        loadType.getClass();
        this.loadState = loadType;
    }

    @NotNull
    public String toString() {
        return "SubSlotState(adServiceConfig=" + this.adServiceConfig + ", subSlot=" + this.subSlot + ')';
    }

    public final void updateGamDeliveryCpmFrom$cms_ad_sdk_release(@NotNull AdServiceConfig newConfig) {
        newConfig.getClass();
        SubSlot subSlot = this.subSlot;
        subSlot.updateGamDeliveryCpmFrom$cms_ad_sdk_release(newConfig.getSubSlot(subSlot.getSubSlotId()));
    }
}
