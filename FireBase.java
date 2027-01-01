package com.cms.ad.sdk.report;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import com.appsflyer.AdRevenueScheme;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.AdapterResponseInfo;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.UserInfo;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.lifecycle.AppLifecycleMonitor;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.facebook.AccessToken;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tapjoy.TJAdUnitConstants;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002JH\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050!J*\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020\u0005H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001bH\u0002J@\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050!2\b\u0010/\u001a\u0004\u0018\u00010\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u001a\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u00020&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/cms/ad/sdk/report/FireBase;", "", "<init>", "()V", "TAG", "", "AD_VALUE_KEY", "AD_IMPRESSION_REVENUE_KEY", "TOTAL_ADS_REVENUE_0005_KEY", "TOTAL_ADS_REVENUE_001_KEY", "TOTAL_ADS_REVENUE_005_KEY", "KEY_AD_VALUE_TOTAL", "PREFS_NAME", "lock", "firebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "prefs", "Landroid/content/SharedPreferences;", "getFirebaseAnalytics", "getPrefs", "logAdRevenue", "", "adValue", "Lcom/cms/ad/sdk/api/AdValue;", "responseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "ecpm", "", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "inputMap", "", "reportEvent", "analytics", "eventName", TJAdUnitConstants.String.BEACON_PARAMS, "Landroid/os/Bundle;", "priceDetail", "thresholdLevel", "", "total", "buildImpressionBundle", "adRevenueInfo", "Lcom/cms/ad/sdk/report/AdRevenueInfo;", "value", "mediationName", "applyGamReportFields", TJAdUnitConstants.String.BUNDLE, "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FireBase {

    @NotNull
    private static final String AD_IMPRESSION_REVENUE_KEY = "Ad_Impression_Revenue";

    @NotNull
    private static final String AD_VALUE_KEY = "ad_value";

    @NotNull
    private static final String KEY_AD_VALUE_TOTAL = "ad_value_total";

    @NotNull
    private static final String PREFS_NAME = "firebase_ad_revenue";

    @NotNull
    private static final String TAG = "FireBase";

    @NotNull
    private static final String TOTAL_ADS_REVENUE_0005_KEY = "Total_Ads_Revenue_0005";

    @NotNull
    private static final String TOTAL_ADS_REVENUE_001_KEY = "Total_Ads_Revenue_001";

    @NotNull
    private static final String TOTAL_ADS_REVENUE_005_KEY = "Total_Ads_Revenue_005";

    @Nullable
    private static FirebaseAnalytics firebaseAnalytics;

    @Nullable
    private static SharedPreferences prefs;

    @NotNull
    public static final FireBase INSTANCE = new FireBase();

    @NotNull
    private static final Object lock = new Object();

    /* JADX INFO: renamed from: com.cms.ad.sdk.report.FireBase$logAdRevenue$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.report.FireBase$logAdRevenue$1", f = "FireBase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdLinkInfo $adLinkInfo;
        final /* synthetic */ AdUnitState $adUnitState;
        final /* synthetic */ AdValue $adValue;
        final /* synthetic */ FirebaseAnalytics $analytics;
        final /* synthetic */ double $ecpm;
        final /* synthetic */ Map<String, String> $inputMap;
        final /* synthetic */ String $mediationName;
        final /* synthetic */ ResponseInfo $responseInfo;
        final /* synthetic */ SharedPreferences $sharedPrefs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(double d, AdUnitState adUnitState, AdValue adValue, ResponseInfo responseInfo, AdLinkInfo adLinkInfo, Map<String, String> map, String str, FirebaseAnalytics firebaseAnalytics, SharedPreferences sharedPreferences, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ecpm = d;
            this.$adUnitState = adUnitState;
            this.$adValue = adValue;
            this.$responseInfo = responseInfo;
            this.$adLinkInfo = adLinkInfo;
            this.$inputMap = map;
            this.$mediationName = str;
            this.$analytics = firebaseAnalytics;
            this.$sharedPrefs = sharedPreferences;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ecpm, this.$adUnitState, this.$adValue, this.$responseInfo, this.$adLinkInfo, this.$inputMap, this.$mediationName, this.$analytics, this.$sharedPrefs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String adSourceName;
            String adUnitId;
            String adSourceId;
            String adSourceName2;
            String country;
            Pair pair;
            AdapterResponseInfo adapterResponseInfo;
            AdapterResponseInfo adapterResponseInfo2;
            AdapterResponseInfo adapterResponseInfo3;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            AdRevenuePriceResolver adRevenuePriceResolver = AdRevenuePriceResolver.INSTANCE;
            double dResolveReportPrice = adRevenuePriceResolver.resolveReportPrice(this.$ecpm, this.$adUnitState);
            AdValue adValue = this.$adValue;
            String strResolveCurrencyCode = adRevenuePriceResolver.resolveCurrencyCode(adValue != null ? adValue.getCurrencyCode() : null, this.$adUnitState);
            ResponseInfo responseInfo = this.$responseInfo;
            if (responseInfo == null || (adapterResponseInfo3 = responseInfo.getAdapterResponseInfo()) == null || (adSourceName = adapterResponseInfo3.getAdSourceName()) == null) {
                adSourceName = "";
            }
            String str = adSourceName;
            AdUnitState adUnitState = this.$adUnitState;
            if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                adUnitId = "";
            }
            String str2 = adUnitId;
            Const.AdType subSlotAdType = this.$adLinkInfo.getSubSlotAdType();
            ResponseInfo responseInfo2 = this.$responseInfo;
            if (responseInfo2 == null || (adapterResponseInfo2 = responseInfo2.getAdapterResponseInfo()) == null || (adSourceId = adapterResponseInfo2.getAdSourceId()) == null) {
                adSourceId = "";
            }
            String str3 = adSourceId;
            ResponseInfo responseInfo3 = this.$responseInfo;
            if (responseInfo3 == null || (adapterResponseInfo = responseInfo3.getAdapterResponseInfo()) == null || (adSourceName2 = adapterResponseInfo.getAdSourceName()) == null) {
                adSourceName2 = "";
            }
            String str4 = adSourceName2;
            ResponseInfo responseInfo4 = this.$responseInfo;
            if (responseInfo4 == null || (country = responseInfo4.getCountry()) == null) {
                country = "";
            }
            AdRevenueInfo adRevenueInfo = new AdRevenueInfo(str, dResolveReportPrice, str2, subSlotAdType, strResolveCurrencyCode, str3, str4, country);
            double valueDouble = adRevenueInfo.getValueDouble();
            FireBase fireBase = FireBase.INSTANCE;
            Bundle bundleBuildImpressionBundle = fireBase.buildImpressionBundle(adRevenueInfo, valueDouble, this.$inputMap, this.$mediationName, this.$adUnitState);
            fireBase.reportEvent(this.$analytics, FireBase.AD_IMPRESSION_REVENUE_KEY, bundleBuildImpressionBundle, "sourceAdValue=" + this.$adValue + " fallbackPrice=" + this.$ecpm + " resolvedPrice=" + dResolveReportPrice);
            Object obj2 = FireBase.lock;
            SharedPreferences sharedPreferences = this.$sharedPrefs;
            synchronized (obj2) {
                try {
                    double dLongBitsToDouble = Double.longBitsToDouble(sharedPreferences.getLong(FireBase.KEY_AD_VALUE_TOTAL, Double.doubleToLongBits(0.0d))) + valueDouble;
                    int iThresholdLevel = fireBase.thresholdLevel(dLongBitsToDouble);
                    if (iThresholdLevel == 3) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putLong(FireBase.KEY_AD_VALUE_TOTAL, Double.doubleToLongBits(0.0d));
                        editorEdit.apply();
                    } else {
                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                        editorEdit2.putLong(FireBase.KEY_AD_VALUE_TOTAL, Double.doubleToLongBits(dLongBitsToDouble));
                        editorEdit2.apply();
                    }
                    pair = new Pair(Boxing.boxDouble(dLongBitsToDouble), Boxing.boxInt(iThresholdLevel));
                } catch (Throwable th) {
                    throw th;
                }
            }
            double dDoubleValue = ((Number) pair.component1()).doubleValue();
            int iIntValue = ((Number) pair.component2()).intValue();
            Logger.Companion companion = Logger.INSTANCE;
            if (AdSdkCoreKt.getDebugLog()) {
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("FireBase ad revenue: newTotal=" + dDoubleValue + ", currentThreshold=" + iIntValue);
                Log.i("CmsAdSdk_FireBase", sb.toString());
            }
            if (iIntValue > 0) {
                Bundle bundle = new Bundle(bundleBuildImpressionBundle);
                AdUnitState adUnitState2 = this.$adUnitState;
                bundle.putDouble(FireBase.AD_VALUE_KEY, dDoubleValue);
                fireBase.applyGamReportFields(bundle, adUnitState2);
                if (iIntValue >= 1) {
                    FireBase.reportEvent$default(fireBase, this.$analytics, FireBase.TOTAL_ADS_REVENUE_0005_KEY, bundle, null, 8, null);
                }
                if (iIntValue >= 2) {
                    FireBase.reportEvent$default(fireBase, this.$analytics, FireBase.TOTAL_ADS_REVENUE_001_KEY, bundle, null, 8, null);
                }
                if (iIntValue >= 3) {
                    FireBase.reportEvent$default(fireBase, this.$analytics, FireBase.TOTAL_ADS_REVENUE_005_KEY, bundle, null, 8, null);
                }
            }
            return Unit.a;
        }
    }

    private FireBase() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyGamReportFields(Bundle bundle, AdUnitState adUnitState) {
        GamReportFields gamReportFieldsResolveGamReportFields = AdRevenuePriceResolver.INSTANCE.resolveGamReportFields(adUnitState);
        if (gamReportFieldsResolveGamReportFields == null) {
            return;
        }
        bundle.putDouble(AD_VALUE_KEY, gamReportFieldsResolveGamReportFields.getAdValue());
        bundle.putString(ReportManager.KEY_AD_VALUE_CURRENCY_CODE, gamReportFieldsResolveGamReportFields.getAdValueCurrency());
        bundle.putString(ReportManager.KEY_AD_VALUE_PRECISION_TYPE, gamReportFieldsResolveGamReportFields.getAdValuePrecision());
        bundle.putString("bid_type", gamReportFieldsResolveGamReportFields.getBidType());
        bundle.putString(ReportManager.KEY_AD_NETWORK_ID, gamReportFieldsResolveGamReportFields.getAdNetworkId());
        bundle.putString(ReportManager.KEY_AD_NETWORK_NAME, gamReportFieldsResolveGamReportFields.getAdNetworkName());
        bundle.putString(ReportManager.KEY_AD_SOURCE_NAME, gamReportFieldsResolveGamReportFields.getAdSourceName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle buildImpressionBundle(AdRevenueInfo adRevenueInfo, double value, Map<String, String> inputMap, String mediationName, AdUnitState adUnitState) {
        String userId;
        UserInfo userInfo;
        Bundle bundle = new Bundle();
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        if (cmsSdkConfig == null || (userInfo = cmsSdkConfig.getUserInfo()) == null || (userId = userInfo.getUserId()) == null) {
            userId = "";
        }
        bundle.putString(AccessToken.USER_ID_KEY, userId);
        bundle.putDouble(AD_VALUE_KEY, value);
        bundle.putString(ReportManager.KEY_AD_VALUE_CURRENCY_CODE, adRevenueInfo.getCurrencyCode());
        if (mediationName != null) {
            bundle.putString(ReportManager.KEY_SLOT_CHANNEL_NAME, mediationName);
        }
        bundle.putInt("ad_type", adRevenueInfo.getAdType().getValue());
        bundle.putString("unit_id", adRevenueInfo.getAdUnitId());
        bundle.putString(AdRevenueScheme.COUNTRY, adRevenueInfo.getCountry());
        bundle.putString("ad_data_source", "maple_ad_sdk");
        for (Map.Entry<String, String> entry : inputMap.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        INSTANCE.applyGamReportFields(bundle, adUnitState);
        return bundle;
    }

    private final FirebaseAnalytics getFirebaseAnalytics() {
        FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
        if (firebaseAnalytics2 != null) {
            return firebaseAnalytics2;
        }
        Application application = AppLifecycleMonitor.INSTANCE.getInstance().getApplication();
        if (application == null) {
            return null;
        }
        FirebaseAnalytics firebaseAnalytics3 = FirebaseAnalytics.getInstance(application);
        firebaseAnalytics = firebaseAnalytics3;
        return firebaseAnalytics3;
    }

    private final SharedPreferences getPrefs() {
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Application application = AppLifecycleMonitor.INSTANCE.getInstance().getApplication();
        if (application == null) {
            return null;
        }
        SharedPreferences sharedPreferences2 = application.getSharedPreferences(PREFS_NAME, 0);
        prefs = sharedPreferences2;
        return sharedPreferences2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportEvent(FirebaseAnalytics analytics, String eventName, Bundle params, String priceDetail) {
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append(' ');
            sb.append("AD_VALUE_REPORT channel=firebase event=" + eventName + ' ' + priceDetail + " params=" + params);
            Log.i("CmsAdSdk_FireBase", sb.toString());
        }
        analytics.a.zza(eventName, params);
    }

    public static /* synthetic */ void reportEvent$default(FireBase fireBase, FirebaseAnalytics firebaseAnalytics2, String str, Bundle bundle, String str2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = "";
        }
        fireBase.reportEvent(firebaseAnalytics2, str, bundle, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int thresholdLevel(double total) {
        if (total >= 0.05d) {
            return 3;
        }
        if (total >= 0.01d) {
            return 2;
        }
        return total >= 0.005d ? 1 : 0;
    }

    public final void logAdRevenue(@Nullable AdValue adValue, @Nullable ResponseInfo responseInfo, double ecpm, @Nullable AdUnitState adUnitState, @NotNull AdLinkInfo adLinkInfo, @NotNull Map<String, String> inputMap) {
        SharedPreferences prefs2;
        String str;
        String value;
        UnitConfig unitConfig;
        UnitConfig unitConfig2;
        adLinkInfo.getClass();
        inputMap.getClass();
        FirebaseAnalytics firebaseAnalytics2 = getFirebaseAnalytics();
        if (firebaseAnalytics2 == null || (prefs2 = getPrefs()) == null) {
            return;
        }
        if (adUnitState != null && (unitConfig2 = adUnitState.getUnitConfig()) != null && unitConfig2.isGamDirect()) {
            value = Const.ADMOB_GAM;
        } else {
            if (adUnitState == null || (unitConfig = adUnitState.getUnitConfig()) == null || !unitConfig.isMetaS2s()) {
                Const.ChannelType sdkChannel = CmsAdSdk.INSTANCE.getSdkChannel();
                if (sdkChannel != null) {
                    value = sdkChannel.getValue();
                } else {
                    str = null;
                }
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AnonymousClass1(ecpm, adUnitState, adValue, responseInfo, adLinkInfo, inputMap, str, firebaseAnalytics2, prefs2, null), 3);
            }
            value = Const.META_S2S;
        }
        str = value;
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AnonymousClass1(ecpm, adUnitState, adValue, responseInfo, adLinkInfo, inputMap, str, firebaseAnalytics2, prefs2, null), 3);
    }
}
