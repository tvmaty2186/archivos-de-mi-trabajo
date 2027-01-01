package com.cms.ad.sdk.strategy.admob;

import android.os.Bundle;
import android.util.Log;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.device.DeviceManager;
import com.cms.ad.sdk.report.AdRevenuePriceResolver;
import com.cms.ad.sdk.report.GamReportFields;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.strategy.StrategyBaseAd;
import com.cms.ad.sdk.util.NumberExtensionsKt;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.ResponseInfo;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b&\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0014\u001a\u00020\u0013H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/cms/ad/sdk/strategy/admob/AdMobBase;", "Lcom/cms/ad/sdk/strategy/StrategyBaseAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getBidType", "Lcom/cms/ad/sdk/api/Const$BiddingType;", "getAdValue", "Lcom/cms/ad/sdk/api/AdValue;", "adValue", "Lcom/google/android/gms/ads/AdValue;", "getAdmobResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "responseInfo", "Lcom/google/android/gms/ads/ResponseInfo;", "getAdmobEcpm", "", "getComparablePrice", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AdMobBase extends StrategyBaseAd {

    @NotNull
    private static final String TAG = "AdMobBase";

    @NotNull
    private final AdUnitState adUnitState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMobBase(@NotNull AdUnitState adUnitState) {
        super(adUnitState);
        adUnitState.getClass();
        this.adUnitState = adUnitState;
    }

    @Override // com.cms.ad.sdk.strategy.StrategyBaseAd
    @NotNull
    public AdUnitState getAdUnitState() {
        return this.adUnitState;
    }

    @NotNull
    public final AdValue getAdValue(@NotNull com.google.android.gms.ads.AdValue adValue) {
        int estimated;
        adValue.getClass();
        int precisionType = adValue.getPrecisionType();
        if (precisionType == 1) {
            estimated = AdValue.INSTANCE.getESTIMATED();
        } else if (precisionType != 2) {
            estimated = precisionType != 3 ? AdValue.INSTANCE.getUNKONWN() : AdValue.INSTANCE.getPRECISE();
        } else {
            estimated = AdValue.INSTANCE.getPUBLISHER_PROVIDED();
        }
        String currencyCode = adValue.getCurrencyCode();
        currencyCode.getClass();
        return new AdValue(currencyCode, String.valueOf(estimated), NumberExtensionsKt.toPlainString(adValue.getValueMicros()));
    }

    public final double getAdmobEcpm(@Nullable ResponseInfo responseInfo) {
        String string;
        Double dH;
        String string2;
        Double dH2;
        Bundle responseExtras = null;
        if (responseInfo != null) {
            try {
                responseExtras = responseInfo.getResponseExtras();
            } catch (Exception unused) {
            }
        }
        if (responseExtras != null) {
            try {
                responseExtras.isEmpty();
            } catch (IllegalArgumentException | Exception unused2) {
            }
        }
        double d = Double.NaN;
        double dDoubleValue = 0.0d;
        try {
            if (responseExtras != null) {
                try {
                    d = responseExtras.getDouble("ad_value", Double.NaN);
                    if (!Double.isNaN(d) || d == 0.0d) {
                        if (responseExtras != null && (string2 = responseExtras.getString("ad_value_string")) != null && (dH2 = c.h(string2)) != null) {
                            dDoubleValue = dH2.doubleValue();
                        }
                        d = dDoubleValue;
                    }
                } catch (Exception unused3) {
                    if (responseExtras != null && (string = responseExtras.getString("ad_value_string")) != null && (dH = c.h(string)) != null) {
                        dDoubleValue = dH.doubleValue();
                    }
                }
            } else {
                if (!Double.isNaN(d)) {
                }
                if (responseExtras != null) {
                    dDoubleValue = dH2.doubleValue();
                }
                d = dDoubleValue;
            }
        } catch (Exception unused4) {
        }
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append(' ');
            sb.append("sdkPrice = " + d);
            Log.i("CmsAdSdk_CmsAdSdk_ECPM_price", sb.toString());
        }
        AdRevenuePriceResolver adRevenuePriceResolver = AdRevenuePriceResolver.INSTANCE;
        double dResolveBasePrice = adRevenuePriceResolver.resolveBasePrice(d, getAdUnitState());
        if (getAdUnitState().getUnitConfig().isGamDirect()) {
            double dResolveReportPrice = adRevenuePriceResolver.resolveReportPrice(dResolveBasePrice, getAdUnitState());
            if (AdSdkCoreKt.getDebugLog()) {
                StringBuilder sb2 = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "AD_VALUE_REPORT source=gam_config_price subSlotId=", sb2);
                sbK.append(getAdUnitState().getSubSlotState().getSubSlot().getSubSlotId());
                sbK.append(" unitId=");
                sbK.append(getAdUnitState().getAdUnitId());
                sbK.append(" sdkPrice=");
                sbK.append(d);
                sbK.append(" deliveryCpm=");
                sbK.append(dResolveReportPrice);
                sbK.append(" basePrice=");
                sbK.append(dResolveBasePrice);
                sbK.append(" reportPrice=");
                sbK.append(dResolveReportPrice);
                sb2.append(sbK.toString());
                Log.i("CmsAdSdk_AdMobBase", sb2.toString());
            }
        }
        return dResolveBasePrice;
    }

    @Nullable
    public final com.cms.ad.sdk.api.ResponseInfo getAdmobResponseInfo(@Nullable ResponseInfo responseInfo) {
        if (responseInfo == null) {
            return null;
        }
        AdapterResponseInfo loadedAdapterResponseInfo = responseInfo.getLoadedAdapterResponseInfo();
        com.cms.ad.sdk.api.AdapterResponseInfo adapterResponseInfo = loadedAdapterResponseInfo != null ? new com.cms.ad.sdk.api.AdapterResponseInfo(loadedAdapterResponseInfo.getAdSourceName(), loadedAdapterResponseInfo.getAdSourceId(), loadedAdapterResponseInfo.getAdSourceInstanceName(), loadedAdapterResponseInfo.getAdSourceId()) : null;
        AdRevenuePriceResolver adRevenuePriceResolver = AdRevenuePriceResolver.INSTANCE;
        GamReportFields gamReportFieldsResolveGamReportFields = adRevenuePriceResolver.resolveGamReportFields(getAdUnitState());
        if (gamReportFieldsResolveGamReportFields != null) {
            adapterResponseInfo = new com.cms.ad.sdk.api.AdapterResponseInfo(gamReportFieldsResolveGamReportFields.getAdNetworkName(), gamReportFieldsResolveGamReportFields.getAdNetworkId(), loadedAdapterResponseInfo != null ? loadedAdapterResponseInfo.getAdSourceInstanceName() : null, loadedAdapterResponseInfo != null ? loadedAdapterResponseInfo.getAdSourceId() : null);
        }
        com.cms.ad.sdk.api.AdapterResponseInfo adapterResponseInfo2 = adapterResponseInfo;
        double dResolveReportPrice = adRevenuePriceResolver.resolveReportPrice(getAdmobEcpm(responseInfo), getAdUnitState());
        String strValueOf = String.valueOf(responseInfo.getMediationAdapterClassName());
        String responseId = responseInfo.getResponseId();
        if (responseId == null) {
            responseId = "";
        }
        com.cms.ad.sdk.api.ResponseInfo responseInfo2 = new com.cms.ad.sdk.api.ResponseInfo(strValueOf, responseId, NumberExtensionsKt.toPlainString(dResolveReportPrice), adapterResponseInfo2, DeviceManager.INSTANCE.getCountry());
        if (gamReportFieldsResolveGamReportFields != null) {
            responseInfo2.setAdValuePrecisionType(gamReportFieldsResolveGamReportFields.getAdValuePrecision());
            responseInfo2.setAdValueCurrencyCode(gamReportFieldsResolveGamReportFields.getAdValueCurrency());
            responseInfo2.overrideAdSourceName$cms_ad_sdk_release(gamReportFieldsResolveGamReportFields.getAdSourceName());
        }
        return responseInfo2;
    }

    @Override // com.cms.ad.sdk.strategy.StrategyBaseAd
    @NotNull
    public Const.BiddingType getBidType() {
        if (getAdUnitState().getUnitConfig().isGamDirect()) {
            return Const.BiddingType.BIDING;
        }
        return (StringsKt.M(getAdUnitState().getAdNetWorkName(), "bidding", false) || StringsKt.M(getAdUnitState().getAdNetWorkName(), "AdMob Network", false)) ? Const.BiddingType.BIDING : Const.BiddingType.WATERFALL;
    }

    @Override // com.cms.ad.sdk.strategy.StrategyBaseAd, com.cms.ad.sdk.api.CmsAd
    public double getComparablePrice() {
        return getEcpm();
    }
}
