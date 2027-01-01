package com.cms.ad.sdk.request;

import androidx.core.app.NotificationCompat;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.core.AdUnitLifecycle;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.util.NumberExtensionsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010/J\u0006\u00100\u001a\u00020\rJ\u0006\u00101\u001a\u000202J\u0006\u00103\u001a\u00020\u0017J\u0006\u00104\u001a\u00020\rJ\u0006\u00105\u001a\u000206J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\u001d\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010>\u001a\u00020\u00172\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010@\u001a\u000202HÖ\u0081\u0004J\n\u0010A\u001a\u00020\rHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0011\u00107\u001a\u000208¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:¨\u0006B"}, d2 = {"Lcom/cms/ad/sdk/request/AdUnitState;", "", "subSlotState", "Lcom/cms/ad/sdk/request/SubSlotState;", "unitConfig", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "<init>", "(Lcom/cms/ad/sdk/request/SubSlotState;Lcom/cms/ad/sdk/serviceconfig/UnitConfig;)V", "getSubSlotState", "()Lcom/cms/ad/sdk/request/SubSlotState;", "getUnitConfig", "()Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "TAG", "", "getTAG", "()Ljava/lang/String;", "loadState", "Lcom/cms/ad/sdk/api/Const$LoadType;", "getLoadState", "()Lcom/cms/ad/sdk/api/Const$LoadType;", "setLoadState", "(Lcom/cms/ad/sdk/api/Const$LoadType;)V", "isRetry", "", "()Z", "setRetry", "(Z)V", "adNetWorkId", "getAdNetWorkId", "setAdNetWorkId", "(Ljava/lang/String;)V", "adNetWorkName", "getAdNetWorkName", "setAdNetWorkName", "ecpm", "", "getEcpm", "()D", "setEcpm", "(D)V", "bidType", "Lcom/cms/ad/sdk/api/Const$BiddingType;", "getBidType", "()Lcom/cms/ad/sdk/api/Const$BiddingType;", "setBidType", "(Lcom/cms/ad/sdk/api/Const$BiddingType;)V", "getParam", "", "getAdUnitId", "getPreloadSize", "", "isPreloadAd", "getUnitChannel", "getExpiredTime", "", "adUnitLifecycle", "Lcom/cms/ad/sdk/core/AdUnitLifecycle;", "getAdUnitLifecycle", "()Lcom/cms/ad/sdk/core/AdUnitLifecycle;", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdUnitState {

    @NotNull
    private final String TAG;

    @NotNull
    private String adNetWorkId;

    @NotNull
    private String adNetWorkName;

    @NotNull
    private final AdUnitLifecycle adUnitLifecycle;

    @NotNull
    private Const.BiddingType bidType;
    private double ecpm;
    private boolean isRetry;

    @NotNull
    private Const.LoadType loadState;

    @NotNull
    private final SubSlotState subSlotState;

    @NotNull
    private final UnitConfig unitConfig;

    public AdUnitState(@NotNull SubSlotState subSlotState, @NotNull UnitConfig unitConfig) {
        subSlotState.getClass();
        unitConfig.getClass();
        this.subSlotState = subSlotState;
        this.unitConfig = unitConfig;
        this.TAG = "AdUnitState";
        this.loadState = Const.LoadType.IDLE;
        this.adNetWorkId = "";
        this.adNetWorkName = "";
        this.bidType = Const.BiddingType.WATERFALL;
        this.adUnitLifecycle = new AdUnitLifecycle() { // from class: com.cms.ad.sdk.request.AdUnitState$adUnitLifecycle$1
            private long startTime;

            @Override // com.cms.ad.sdk.core.AdUnitLifecycle
            public void adnUnitAction(String eventName, JSONObject json) {
                eventName.getClass();
                json.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(getUnitCommonParams());
                linkedHashMap.putAll(this.this$0.getSubSlotState().getParam());
                linkedHashMap.put("action_data", json);
                ReportManager.Companion.getInstance().addPoint(eventName, linkedHashMap);
            }

            @Override // com.cms.ad.sdk.core.AdUnitLifecycle
            public void endRequestAdUnit(long endTime, boolean success, AdError adError, Map<String, String> data) {
                data.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(data);
                if (!success) {
                    linkedHashMap.putAll(getUnitCommonParams());
                    linkedHashMap.putAll(this.this$0.getSubSlotState().getParam());
                    linkedHashMap.put("code", String.valueOf(adError != null ? Integer.valueOf(adError.getCode()) : null));
                    linkedHashMap.put(NotificationCompat.CATEGORY_MESSAGE, String.valueOf(adError != null ? adError.getMessage() : null));
                    linkedHashMap.put("duration", String.valueOf(endTime - this.startTime));
                    ReportManager.Companion.getInstance().addPoint(ReportManager.EVENT_SDK_C_AD_UNIT_REQUEST_FAIL, linkedHashMap);
                    return;
                }
                linkedHashMap.putAll(getUnitCommonParams());
                linkedHashMap.putAll(this.this$0.getSubSlotState().getParam());
                linkedHashMap.put("code", "200");
                linkedHashMap.put("duration", String.valueOf(endTime - this.startTime));
                linkedHashMap.put(ReportManager.KEY_AD_NETWORK_ID, this.this$0.getAdNetWorkId());
                linkedHashMap.put(ReportManager.KEY_AD_NETWORK_NAME, this.this$0.getAdNetWorkName());
                linkedHashMap.put(ReportManager.KEY_AD_ECPM, NumberExtensionsKt.toPlainString(this.this$0.getEcpm()));
                ReportManager.Companion.getInstance().addPoint(ReportManager.EVENT_SDK_C_AD_UNIT_REQUEST_SUCCESS, linkedHashMap);
            }

            @Override // com.cms.ad.sdk.core.AdUnitLifecycle
            public Map<String, Object> getUnitCommonParams() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("unit_id", this.this$0.getUnitConfig().getAdUnitId());
                linkedHashMap.put(ReportManager.KEY_CACHE_TYPE, this.this$0.getUnitConfig().getCacheType().toString());
                linkedHashMap.put("cache_number", String.valueOf(this.this$0.getUnitConfig().getCacheNumber()));
                linkedHashMap.put("is_retry", String.valueOf(this.this$0.getIsRetry() ? 2 : 1));
                linkedHashMap.put("unit_usergroup_id", this.this$0.getUnitConfig().getUnitCrowId());
                linkedHashMap.put("unit_abtgroup_id", this.this$0.getUnitConfig().getUnitTestGroupId());
                linkedHashMap.put("unit_abt_id", this.this$0.getUnitConfig().getUnitTestId());
                linkedHashMap.put("unit_abtusergroup_id", this.this$0.getUnitConfig().getUnitTestCrowId());
                linkedHashMap.put("bid_type", this.this$0.getUnitConfig().isGamDirect() ? Const.BiddingType.BIDING.getValue() : this.this$0.getBidType().getValue());
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("ad_unit", linkedHashMap);
                return linkedHashMap2;
            }

            @Override // com.cms.ad.sdk.core.AdUnitLifecycle
            public void startRequestAdUnit(long startTime, boolean isAdUnitLoading) {
                this.startTime = startTime;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("is_real_unit_request", Integer.valueOf(!isAdUnitLoading ? 1 : 0));
                linkedHashMap.putAll(getUnitCommonParams());
                linkedHashMap.putAll(this.this$0.getSubSlotState().getParam());
                ReportManager.Companion.getInstance().addPoint(ReportManager.EVENT_SDK_C_AD_UNIT_REQUEST_START, linkedHashMap);
            }
        };
    }

    public static /* synthetic */ AdUnitState copy$default(AdUnitState adUnitState, SubSlotState subSlotState, UnitConfig unitConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            subSlotState = adUnitState.subSlotState;
        }
        if ((i2 & 2) != 0) {
            unitConfig = adUnitState.unitConfig;
        }
        return adUnitState.copy(subSlotState, unitConfig);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SubSlotState getSubSlotState() {
        return this.subSlotState;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UnitConfig getUnitConfig() {
        return this.unitConfig;
    }

    @NotNull
    public final AdUnitState copy(@NotNull SubSlotState subSlotState, @NotNull UnitConfig unitConfig) {
        subSlotState.getClass();
        unitConfig.getClass();
        return new AdUnitState(subSlotState, unitConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdUnitState)) {
            return false;
        }
        AdUnitState adUnitState = (AdUnitState) other;
        return Intrinsics.b(this.subSlotState, adUnitState.subSlotState) && Intrinsics.b(this.unitConfig, adUnitState.unitConfig);
    }

    @NotNull
    public final String getAdNetWorkId() {
        return this.adNetWorkId;
    }

    @NotNull
    public final String getAdNetWorkName() {
        return this.adNetWorkName;
    }

    @NotNull
    public final String getAdUnitId() {
        return this.unitConfig.getAdUnitId();
    }

    @NotNull
    public final AdUnitLifecycle getAdUnitLifecycle() {
        return this.adUnitLifecycle;
    }

    @NotNull
    public final Const.BiddingType getBidType() {
        return this.bidType;
    }

    public final double getEcpm() {
        return this.ecpm;
    }

    public final long getExpiredTime() {
        return this.unitConfig.getExpiredTime();
    }

    @NotNull
    public final Const.LoadType getLoadState() {
        return this.loadState;
    }

    @NotNull
    public final Map<String, Object> getParam() {
        return this.adUnitLifecycle.getUnitCommonParams();
    }

    public final int getPreloadSize() {
        return this.unitConfig.getCacheNumber();
    }

    @NotNull
    public final SubSlotState getSubSlotState() {
        return this.subSlotState;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @NotNull
    public final String getUnitChannel() {
        return this.unitConfig.getUnitChannel();
    }

    @NotNull
    public final UnitConfig getUnitConfig() {
        return this.unitConfig;
    }

    public int hashCode() {
        return this.unitConfig.hashCode() + (this.subSlotState.hashCode() * 31);
    }

    public final boolean isPreloadAd() {
        return this.unitConfig.isPreload();
    }

    /* JADX INFO: renamed from: isRetry, reason: from getter */
    public final boolean getIsRetry() {
        return this.isRetry;
    }

    public final void setAdNetWorkId(@NotNull String str) {
        str.getClass();
        this.adNetWorkId = str;
    }

    public final void setAdNetWorkName(@NotNull String str) {
        str.getClass();
        this.adNetWorkName = str;
    }

    public final void setBidType(@NotNull Const.BiddingType biddingType) {
        biddingType.getClass();
        this.bidType = biddingType;
    }

    public final void setEcpm(double d) {
        this.ecpm = d;
    }

    public final void setLoadState(@NotNull Const.LoadType loadType) {
        loadType.getClass();
        this.loadState = loadType;
    }

    public final void setRetry(boolean z) {
        this.isRetry = z;
    }

    @NotNull
    public String toString() {
        return "AdUnitState(subSlotState=" + this.subSlotState + ", unitConfig=" + this.unitConfig + ')';
    }
}
