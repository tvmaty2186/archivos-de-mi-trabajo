package com.cms.ad.sdk.strategy.max;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.sdk.AppLovinSdk;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.AdapterResponseInfo;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.strategy.StrategyBaseAd;
import com.cms.ad.sdk.util.NumberExtensionsKt;
import com.facebook.AccessToken;
import com.newleaf.app.android.victor.config.AppConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u0011J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/cms/ad/sdk/strategy/max/MaxBase;", "Lcom/cms/ad/sdk/strategy/StrategyBaseAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "maxAd", "Lcom/applovin/mediation/MaxAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/applovin/mediation/MaxAd;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getMaxAd", "()Lcom/applovin/mediation/MaxAd;", "mMaxAdWaterfallInfo", "Lcom/applovin/mediation/MaxAdWaterfallInfo;", "getBidType", "Lcom/cms/ad/sdk/api/Const$BiddingType;", "getAdValue", "Lcom/cms/ad/sdk/api/AdValue;", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "getComparablePrice", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MaxBase extends StrategyBaseAd {

    @NotNull
    private final AdUnitState adUnitState;

    @Nullable
    private MaxAdWaterfallInfo mMaxAdWaterfallInfo;

    @NotNull
    private final MaxAd maxAd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxBase(@NotNull AdUnitState adUnitState, @NotNull MaxAd maxAd) {
        super(adUnitState);
        adUnitState.getClass();
        maxAd.getClass();
        this.adUnitState = adUnitState;
        this.maxAd = maxAd;
    }

    @Override // com.cms.ad.sdk.strategy.StrategyBaseAd
    @NotNull
    public AdUnitState getAdUnitState() {
        return this.adUnitState;
    }

    @NotNull
    public final AdValue getAdValue() {
        this.mMaxAdWaterfallInfo = this.maxAd.getWaterfall();
        String revenuePrecision = this.maxAd.getRevenuePrecision();
        revenuePrecision.getClass();
        return new AdValue(AppConstants.CURRENCY_TYPE, revenuePrecision, NumberExtensionsKt.toPlainString(this.maxAd.getRevenue()));
    }

    @Override // com.cms.ad.sdk.strategy.StrategyBaseAd
    @NotNull
    public Const.BiddingType getBidType() {
        String revenuePrecision = this.maxAd.getRevenuePrecision();
        if (Intrinsics.b(revenuePrecision, "exact")) {
            return Const.BiddingType.BIDING;
        }
        if (!Intrinsics.b(revenuePrecision, "estimated")) {
            return Const.BiddingType.WATERFALL;
        }
        String networkName = this.maxAd.getNetworkName();
        networkName.getClass();
        if (!StringsKt.M(networkName, "meta", false)) {
            String networkName2 = this.maxAd.getNetworkName();
            networkName2.getClass();
            if (!StringsKt.M(networkName2, "fb", false)) {
                String networkName3 = this.maxAd.getNetworkName();
                networkName3.getClass();
                if (!StringsKt.M(networkName3, AccessToken.DEFAULT_GRAPH_DOMAIN, false)) {
                    return Const.BiddingType.WATERFALL;
                }
            }
        }
        return Const.BiddingType.BIDING;
    }

    @Override // com.cms.ad.sdk.strategy.StrategyBaseAd, com.cms.ad.sdk.api.CmsAd
    public double getComparablePrice() {
        return getEcpm();
    }

    @NotNull
    public final MaxAd getMaxAd() {
        return this.maxAd;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public ResponseInfo getResponseInfo() {
        AdapterResponseInfo adapterResponseInfo = new AdapterResponseInfo(this.maxAd.getNetworkName(), this.maxAd.getAdUnitId(), "", "");
        String creativeId = this.maxAd.getCreativeId();
        String str = creativeId != null ? creativeId : "";
        String plainString = NumberExtensionsKt.toPlainString(this.maxAd.getRevenue());
        String countryCode = AppLovinSdk.getInstance(AdSdkCoreKt.getApplicationContext()).getConfiguration().getCountryCode();
        countryCode.getClass();
        return new ResponseInfo("", str, plainString, adapterResponseInfo, countryCode);
    }
}
