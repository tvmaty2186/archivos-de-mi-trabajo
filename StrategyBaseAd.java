package com.cms.ad.sdk.strategy;

import com.cms.ad.sdk.api.AdapterResponseInfo;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.ad.TriggerAction;
import com.cms.ad.sdk.report.AdRevenuePriceResolver;
import com.cms.ad.sdk.report.GamReportFields;
import com.cms.ad.sdk.request.AdUnitState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\tJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH&J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u0003J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0018H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/cms/ad/sdk/strategy/StrategyBaseAd;", "Lcom/cms/ad/sdk/api/CmsAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "createAdTime", "", "getCreateAdTime", "()J", "setCreateAdTime", "(J)V", "triggerAction", "Lcom/cms/ad/sdk/api/ad/TriggerAction;", "getTriggerAction", "()Lcom/cms/ad/sdk/api/ad/TriggerAction;", "setTriggerAction", "(Lcom/cms/ad/sdk/api/ad/TriggerAction;)V", "isExpired", "", "getCreatedTime", "getAdChannel", "", "getBidType", "Lcom/cms/ad/sdk/api/Const$BiddingType;", "initPointInfo", "", "getStrategy", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StrategyBaseAd implements CmsAd {

    @NotNull
    private final AdUnitState adUnitState;
    private long createAdTime;

    @Nullable
    private TriggerAction triggerAction;

    public StrategyBaseAd(@NotNull AdUnitState adUnitState) {
        adUnitState.getClass();
        this.adUnitState = adUnitState;
        this.createAdTime = System.currentTimeMillis();
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdChannel() {
        return getAdUnitState().getUnitConfig().getChannelName();
    }

    @NotNull
    public AdUnitState getAdUnitState() {
        return this.adUnitState;
    }

    @NotNull
    public abstract Const.BiddingType getBidType();

    @Override // com.cms.ad.sdk.api.CmsAd
    public /* bridge */ double getComparablePrice() {
        return super.getComparablePrice();
    }

    public final long getCreateAdTime() {
        return this.createAdTime;
    }

    public final long getCreatedTime() {
        return this.createAdTime;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public String getStrategy() {
        return null;
    }

    @Nullable
    public final TriggerAction getTriggerAction() {
        return this.triggerAction;
    }

    public final void initPointInfo(@NotNull AdUnitState adUnitState) {
        String adSourceId;
        AdapterResponseInfo adapterResponseInfo;
        String adSourceName;
        AdapterResponseInfo adapterResponseInfo2;
        adUnitState.getClass();
        GamReportFields gamReportFieldsResolveGamReportFields = AdRevenuePriceResolver.INSTANCE.resolveGamReportFields(adUnitState);
        if (gamReportFieldsResolveGamReportFields != null) {
            adUnitState.setAdNetWorkId(gamReportFieldsResolveGamReportFields.getAdNetworkId());
            adUnitState.setAdNetWorkName(gamReportFieldsResolveGamReportFields.getAdNetworkName());
            adUnitState.setEcpm(gamReportFieldsResolveGamReportFields.getAdValue());
            adUnitState.setBidType(Const.BiddingType.BIDING);
            return;
        }
        ResponseInfo responseInfo = getResponseInfo();
        String str = "";
        if (responseInfo == null || (adapterResponseInfo2 = responseInfo.getAdapterResponseInfo()) == null || (adSourceId = adapterResponseInfo2.getAdSourceId()) == null) {
            adSourceId = "";
        }
        adUnitState.setAdNetWorkId(adSourceId);
        ResponseInfo responseInfo2 = getResponseInfo();
        if (responseInfo2 != null && (adapterResponseInfo = responseInfo2.getAdapterResponseInfo()) != null && (adSourceName = adapterResponseInfo.getAdSourceName()) != null) {
            str = adSourceName;
        }
        adUnitState.setAdNetWorkName(str);
        adUnitState.setEcpm(getEcpm());
        adUnitState.setBidType(getBidType());
    }

    public final boolean isExpired() {
        return System.currentTimeMillis() - this.createAdTime > getAdUnitState().getExpiredTime();
    }

    public final void setCreateAdTime(long j) {
        this.createAdTime = j;
    }

    public final void setTriggerAction(@Nullable TriggerAction triggerAction) {
        this.triggerAction = triggerAction;
    }
}
