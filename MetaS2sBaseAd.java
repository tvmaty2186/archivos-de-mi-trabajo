package com.cms.ad.sdk.strategy.metas2s;

import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.AdapterResponseInfo;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.strategy.StrategyBaseAd;
import com.cms.ad.sdk.util.NumberExtensionsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000 +2\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u000e\u0010\u001a\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\u0016\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u001dJ\u0006\u0010$\u001a\u00020\u0017J\b\u0010%\u001a\u00020\u0017H\u0004J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u001dH\u0002J\u0018\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)2\u0006\u0010#\u001a\u00020\u001dH\u0002J\u0010\u0010*\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u001dH\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sBaseAd;", "Lcom/cms/ad/sdk/strategy/StrategyBaseAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "creative", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getCreative", "()Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "paidNotified", "", "winNotified", "lossNotified", "billableNotified", "getAdUnitId", "", "getPlaceId", "setOnPaidEventListener", "", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "isReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEcpm", "", "getComparablePrice", "getBidType", "Lcom/cms/ad/sdk/api/Const$BiddingType;", "onAuctionResult", "winner", "clearingPrice", "notifyLoadFailedLoss", "notifyPaidOnce", "notifyWinOnce", "notifyLossOnce", "lossCode", "", "notifyBillableOnce", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MetaS2sBaseAd extends StrategyBaseAd {
    private static final int LOSS_CODE_AD_LOAD_FAIL = 1;
    private static final int LOSS_CODE_LOST_TO_HIGHER_BID = 102;
    private static final int LOSS_CODE_WIN = 0;

    @NotNull
    private final AdUnitState adUnitState;
    private boolean billableNotified;

    @NotNull
    private final MetaS2sCreative creative;
    private boolean lossNotified;

    @Nullable
    private OnPaidEventListener onPaidEventListener;
    private boolean paidNotified;
    private boolean winNotified;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaS2sBaseAd(@NotNull AdUnitState adUnitState, @NotNull MetaS2sCreative metaS2sCreative) {
        super(adUnitState);
        adUnitState.getClass();
        metaS2sCreative.getClass();
        this.adUnitState = adUnitState;
        this.creative = metaS2sCreative;
        initPointInfo(getAdUnitState());
    }

    public static /* synthetic */ Object isReady$suspendImpl(MetaS2sBaseAd metaS2sBaseAd, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(!metaS2sBaseAd.isExpired());
    }

    private final void notifyBillableOnce(double clearingPrice) {
        if (this.billableNotified) {
            return;
        }
        this.billableNotified = true;
        MetaS2sNoticeTracker.INSTANCE.report(this.creative.getAuctionId(), "display", MetaS2sNoticeTracker.RESULT_WIN, clearingPrice, 0);
    }

    private final void notifyLossOnce(int lossCode, double clearingPrice) {
        if (this.winNotified || this.lossNotified) {
            return;
        }
        this.lossNotified = true;
        MetaS2sNoticeTracker.INSTANCE.report(this.creative.getAuctionId(), MetaS2sNoticeTracker.PHASE_AUCTION, MetaS2sNoticeTracker.RESULT_LOSS, clearingPrice, lossCode);
    }

    private final void notifyWinOnce(double clearingPrice) {
        if (this.winNotified || this.lossNotified) {
            return;
        }
        this.winNotified = true;
        MetaS2sNoticeTracker.INSTANCE.report(this.creative.getAuctionId(), MetaS2sNoticeTracker.PHASE_AUCTION, MetaS2sNoticeTracker.RESULT_WIN, clearingPrice, 0);
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdUnitId() {
        return getAdUnitState().getAdUnitId();
    }

    @Override // com.cms.ad.sdk.strategy.StrategyBaseAd
    @NotNull
    public AdUnitState getAdUnitState() {
        return this.adUnitState;
    }

    @Override // com.cms.ad.sdk.strategy.StrategyBaseAd
    @NotNull
    public Const.BiddingType getBidType() {
        return Const.BiddingType.BIDING;
    }

    @Override // com.cms.ad.sdk.strategy.StrategyBaseAd, com.cms.ad.sdk.api.CmsAd
    public double getComparablePrice() {
        return getEcpm();
    }

    @NotNull
    public final MetaS2sCreative getCreative() {
        return this.creative;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public double getEcpm() {
        return this.creative.getEcpm() / 1000.0d;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getPlaceId() {
        return this.creative.getPlacementId();
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public ResponseInfo getResponseInfo() {
        ResponseInfo responseInfo = new ResponseInfo(Const.META_S2S, this.creative.getAuctionId(), NumberExtensionsKt.toPlainString(getEcpm()), new AdapterResponseInfo(Const.META_S2S, this.creative.getPlacementId(), Const.META_S2S, this.creative.getPlacementId()), "");
        responseInfo.setAdValueCurrencyCode(this.creative.getCurrency());
        responseInfo.setAdValuePrecisionType(String.valueOf(AdValue.INSTANCE.getPRECISE()));
        return responseInfo;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        return isReady$suspendImpl(this, continuation);
    }

    public final void notifyLoadFailedLoss() {
        notifyLossOnce(1, this.creative.getEcpm());
    }

    public final void notifyPaidOnce() {
        if (this.paidNotified) {
            return;
        }
        this.paidNotified = true;
        notifyBillableOnce(this.creative.getEcpm());
        OnPaidEventListener onPaidEventListener = this.onPaidEventListener;
        if (onPaidEventListener != null) {
            onPaidEventListener.onPaidEvent(new AdValue(this.creative.getCurrency(), String.valueOf(AdValue.INSTANCE.getPRECISE()), NumberExtensionsKt.toPlainString(getEcpm())));
        }
    }

    public final void onAuctionResult(boolean winner, double clearingPrice) {
        if (winner) {
            notifyWinOnce(clearingPrice);
        } else {
            notifyLossOnce(102, clearingPrice);
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this.onPaidEventListener = onPaidEventListener;
    }
}
