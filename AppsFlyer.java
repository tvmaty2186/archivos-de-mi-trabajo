package com.cms.ad.sdk.report;

import android.app.Application;
import android.util.Log;
import com.applovin.sdk.AppLovinMediationProvider;
import com.appsflyer.AFAdRevenueData;
import com.appsflyer.AdRevenueScheme;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.MediationNetwork;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.AdapterResponseInfo;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.lifecycle.AppLifecycleMonitor;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.util.NumberExtensionsKt;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import com.tapjoy.TJAdUnitConstants;
import defpackage.jl5;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002JH\u0010\u0017\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0019J*\u0010\u001a\u001a\u00020\t2\u0016\u0010\u001b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001c2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/cms/ad/sdk/report/AppsFlyer;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "logAdRevenue", "", "adValue", "Lcom/cms/ad/sdk/api/AdValue;", "responseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "ecpm", "", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "getMediationNetwork", "Lcom/appsflyer/MediationNetwork;", "getMediationName", "logEventWatchVideo", "inputMap", "", "applyGamReportFields", TJAdUnitConstants.String.BEACON_PARAMS, "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppsFlyer {

    @NotNull
    public static final AppsFlyer INSTANCE = new AppsFlyer();

    @NotNull
    private static final String TAG = MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APPSFLYER;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediationNetwork.values().length];
            try {
                iArr[MediationNetwork.APPLOVIN_MAX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediationNetwork.CUSTOM_MEDIATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AppsFlyer() {
    }

    private final void applyGamReportFields(Map<String, Object> params, AdUnitState adUnitState) {
        GamReportFields gamReportFieldsResolveGamReportFields = AdRevenuePriceResolver.INSTANCE.resolveGamReportFields(adUnitState);
        if (gamReportFieldsResolveGamReportFields == null) {
            return;
        }
        params.put("ad_value", NumberExtensionsKt.toPlainString(gamReportFieldsResolveGamReportFields.getAdValue()));
        params.put(ReportManager.KEY_AD_VALUE_CURRENCY_CODE, gamReportFieldsResolveGamReportFields.getAdValueCurrency());
        params.put(ReportManager.KEY_AD_VALUE_PRECISION_TYPE, gamReportFieldsResolveGamReportFields.getAdValuePrecision());
        params.put("bid_type", gamReportFieldsResolveGamReportFields.getBidType());
        params.put(ReportManager.KEY_AD_NETWORK_ID, gamReportFieldsResolveGamReportFields.getAdNetworkId());
        params.put(ReportManager.KEY_AD_NETWORK_NAME, gamReportFieldsResolveGamReportFields.getAdNetworkName());
        params.put(ReportManager.KEY_AD_SOURCE_NAME, gamReportFieldsResolveGamReportFields.getAdSourceName());
    }

    private final String getMediationName(AdUnitState adUnitState) {
        UnitConfig unitConfig;
        UnitConfig unitConfig2;
        if (adUnitState != null && (unitConfig2 = adUnitState.getUnitConfig()) != null && unitConfig2.isGamDirect()) {
            return Const.ADMOB_GAM;
        }
        if (adUnitState != null && (unitConfig = adUnitState.getUnitConfig()) != null && unitConfig.isMetaS2s()) {
            return Const.META_S2S;
        }
        Const.ChannelType sdkChannel = CmsAdSdk.INSTANCE.getSdkChannel();
        if (sdkChannel != null) {
            return sdkChannel.getValue();
        }
        return null;
    }

    private final MediationNetwork getMediationNetwork(AdUnitState adUnitState) {
        UnitConfig unitConfig;
        UnitConfig unitConfig2;
        if (adUnitState != null && (unitConfig2 = adUnitState.getUnitConfig()) != null && unitConfig2.isGamDirect()) {
            return MediationNetwork.GOOGLE_ADMOB;
        }
        if (adUnitState == null || (unitConfig = adUnitState.getUnitConfig()) == null || !unitConfig.isMetaS2s()) {
            return CmsAdSdk.INSTANCE.getSdkChannel() == Const.ChannelType.MAX ? MediationNetwork.APPLOVIN_MAX : MediationNetwork.GOOGLE_ADMOB;
        }
        return MediationNetwork.CUSTOM_MEDIATION;
    }

    @NotNull
    public final String getTAG() {
        return TAG;
    }

    public final void logAdRevenue(@Nullable AdValue adValue, @Nullable ResponseInfo responseInfo, double ecpm, @Nullable AdUnitState adUnitState, @NotNull AdLinkInfo adLinkInfo) {
        String adSourceName;
        String adUnitId;
        String adSourceId;
        String adSourceName2;
        String country;
        AdapterResponseInfo adapterResponseInfo;
        AdapterResponseInfo adapterResponseInfo2;
        AdapterResponseInfo adapterResponseInfo3;
        adLinkInfo.getClass();
        AdRevenuePriceResolver adRevenuePriceResolver = AdRevenuePriceResolver.INSTANCE;
        double dResolveReportPrice = adRevenuePriceResolver.resolveReportPrice(ecpm, adUnitState);
        String strResolveCurrencyCode = adRevenuePriceResolver.resolveCurrencyCode(adValue != null ? adValue.getCurrencyCode() : null, adUnitState);
        if (responseInfo == null || (adapterResponseInfo3 = responseInfo.getAdapterResponseInfo()) == null || (adSourceName = adapterResponseInfo3.getAdSourceName()) == null) {
            adSourceName = "";
        }
        if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
            adUnitId = "";
        }
        Const.AdType subSlotAdType = adLinkInfo.getSubSlotAdType();
        if (responseInfo == null || (adapterResponseInfo2 = responseInfo.getAdapterResponseInfo()) == null || (adSourceId = adapterResponseInfo2.getAdSourceId()) == null) {
            adSourceId = "";
        }
        if (responseInfo == null || (adapterResponseInfo = responseInfo.getAdapterResponseInfo()) == null || (adSourceName2 = adapterResponseInfo.getAdSourceName()) == null) {
            adSourceName2 = "";
        }
        if (responseInfo == null || (country = responseInfo.getCountry()) == null) {
            country = "";
        }
        AdRevenueInfo adRevenueInfo = new AdRevenueInfo(adSourceName, dResolveReportPrice, adUnitId, subSlotAdType, strResolveCurrencyCode, adSourceId, adSourceName2, country);
        String mediationNetwork = adRevenueInfo.getMediationNetwork();
        if (mediationNetwork.length() == 0) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[INSTANCE.getMediationNetwork(adUnitState).ordinal()];
            if (i2 != 1) {
                mediationNetwork = i2 != 2 ? AppLovinMediationProvider.ADMOB : Const.META_S2S;
            } else {
                mediationNetwork = "applovin";
            }
        }
        AFAdRevenueData aFAdRevenueData = new AFAdRevenueData(mediationNetwork, getMediationNetwork(adUnitState), strResolveCurrencyCode, adRevenueInfo.getValueDouble());
        HashMap map = new HashMap();
        map.put("ad_value", adRevenueInfo.getValue());
        map.put(ReportManager.KEY_AD_VALUE_CURRENCY_CODE, adRevenueInfo.getCurrencyCode());
        String mediationName = getMediationName(adUnitState);
        if (mediationName != null) {
            map.put(ReportManager.KEY_SLOT_CHANNEL_NAME, mediationName);
        }
        map.put("ad_type", Integer.valueOf(adRevenueInfo.getAdType().getValue()));
        map.put("unit_id", adRevenueInfo.getAdUnitId());
        map.put("ad_data_source", "maple_ad_sdk");
        map.put(ReportManager.KEY_AD_NETWORK_ID, adRevenueInfo.getAdnetworkId());
        map.put(ReportManager.KEY_AD_NETWORK_NAME, adRevenueInfo.getMediationNetwork());
        map.put(AdRevenueScheme.COUNTRY, adRevenueInfo.getCountry());
        applyGamReportFields(map, adUnitState);
        Logger.Companion companion = Logger.INSTANCE;
        String str = TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append(' ');
            sb.append("AD_VALUE_REPORT channel=appsflyer event=ad_revenue sourceAdValue=" + adValue + " fallbackPrice=" + ecpm + " resolvedPrice=" + dResolveReportPrice + " adRevenueData=" + aFAdRevenueData + " additionalParameters=" + map);
            Log.i(strH, sb.toString());
        }
        AppsFlyerLib.getInstance().logAdRevenue(aFAdRevenueData, map);
    }

    public final void logEventWatchVideo(@Nullable AdValue adValue, @Nullable ResponseInfo responseInfo, double ecpm, @Nullable AdUnitState adUnitState, @NotNull AdLinkInfo adLinkInfo, @NotNull Map<String, String> inputMap) {
        String adSourceName;
        String adUnitId;
        String adSourceId;
        String adSourceName2;
        String country;
        AdapterResponseInfo adapterResponseInfo;
        AdapterResponseInfo adapterResponseInfo2;
        AdapterResponseInfo adapterResponseInfo3;
        adLinkInfo.getClass();
        inputMap.getClass();
        AdRevenuePriceResolver adRevenuePriceResolver = AdRevenuePriceResolver.INSTANCE;
        double dResolveReportPrice = adRevenuePriceResolver.resolveReportPrice(ecpm, adUnitState);
        String strResolveCurrencyCode = adRevenuePriceResolver.resolveCurrencyCode(adValue != null ? adValue.getCurrencyCode() : null, adUnitState);
        if (responseInfo == null || (adapterResponseInfo3 = responseInfo.getAdapterResponseInfo()) == null || (adSourceName = adapterResponseInfo3.getAdSourceName()) == null) {
            adSourceName = "";
        }
        if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
            adUnitId = "";
        }
        Const.AdType subSlotAdType = adLinkInfo.getSubSlotAdType();
        if (responseInfo == null || (adapterResponseInfo2 = responseInfo.getAdapterResponseInfo()) == null || (adSourceId = adapterResponseInfo2.getAdSourceId()) == null) {
            adSourceId = "";
        }
        if (responseInfo == null || (adapterResponseInfo = responseInfo.getAdapterResponseInfo()) == null || (adSourceName2 = adapterResponseInfo.getAdSourceName()) == null) {
            adSourceName2 = "";
        }
        if (responseInfo == null || (country = responseInfo.getCountry()) == null) {
            country = "";
        }
        AdRevenueInfo adRevenueInfo = new AdRevenueInfo(adSourceName, dResolveReportPrice, adUnitId, subSlotAdType, strResolveCurrencyCode, adSourceId, adSourceName2, country);
        HashMap map = new HashMap();
        map.put("ad_value", NumberExtensionsKt.toPlainString(adRevenueInfo.getValueDouble()));
        map.put(ReportManager.KEY_AD_VALUE_CURRENCY_CODE, adRevenueInfo.getCurrencyCode());
        String mediationName = getMediationName(adUnitState);
        if (mediationName != null) {
            map.put(ReportManager.KEY_SLOT_CHANNEL_NAME, mediationName);
        }
        map.put("ad_type", Integer.valueOf(adRevenueInfo.getAdType().getValue()));
        map.put("unit_id", adRevenueInfo.getAdUnitId());
        map.put("ad_data_source", "maple_ad_sdk");
        map.put(AdRevenueScheme.COUNTRY, adRevenueInfo.getCountry());
        map.putAll(inputMap);
        applyGamReportFields(map, adUnitState);
        Application application = AppLifecycleMonitor.INSTANCE.getInstance().getApplication();
        if (application != null) {
            Logger.Companion companion = Logger.INSTANCE;
            String str = TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str);
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("AD_VALUE_REPORT channel=appsflyer event=watch_video sourceAdValue=" + adValue + " fallbackPrice=" + ecpm + " resolvedPrice=" + dResolveReportPrice + " param=" + map);
                Log.i(strH, sb.toString());
            }
            AppsFlyerLib.getInstance().logEvent(application, "watch_video", map);
        }
    }
}
