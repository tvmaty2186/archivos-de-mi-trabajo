package com.newleaf.app.android.victor.ad.splash;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import com.appsflyer.AFAdRevenueData;
import com.appsflyer.AdRevenueScheme;
import com.appsflyer.AppsFlyerAdNetworkEventType;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.MediationNetwork;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.bean.StartAdSwitch;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cd;
import defpackage.ed;
import defpackage.fd;
import defpackage.gd;
import defpackage.jna;
import defpackage.ki1;
import defpackage.lf;
import defpackage.lt8;
import defpackage.mq5;
import defpackage.n39;
import defpackage.ue;
import defpackage.xxa;
import defpackage.y02;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static final a n = new a();
    public final String a;
    public final ArrayMap b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public final Handler f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1913i;
    public int j;
    public long k;
    public int l;
    public long m;

    static {
        new AtomicInteger(0);
    }

    public b() {
        Lazy lazy = g.u;
        this.a = "AdmobAdManager";
        this.b = new ArrayMap();
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new Handler(Looper.getMainLooper());
    }

    public static final void a(b bVar) {
        bVar.getClass();
        AdFromChannel adFromChannel = c.a;
        if (!c.i()) {
            bVar.l++;
            return;
        }
        String strJ0 = mq5.j0(System.currentTimeMillis());
        strJ0.getClass();
        int iE = e(strJ0) + 1;
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        com.newleaf.app.android.victor.util.g.X(strJ0 + SubSlotAdStatusManager.SPLIT_S + iE, y02.i(xxa.a.z(), "cms_splash_daily_show_count_"));
    }

    public static final void b(b bVar, Context context) {
        ue ueVar;
        String str;
        Integer numValueOf = Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE);
        AtomicBoolean atomicBoolean = bVar.e;
        ArrayMap arrayMap = bVar.b;
        if (xxa.a.g0()) {
            return;
        }
        AdFromChannel adFromChannel = c.a;
        if (c.k()) {
            ue ueVar2 = ue.c;
            if (arrayMap.containsKey((String) ueVar2.b) || atomicBoolean.get()) {
                return;
            }
            ue ueVar3 = ue.d;
            String str2 = (String) ueVar3.b;
            lf lfVar = (lf) arrayMap.get(str2);
            if (lfVar == null) {
                ueVar = ueVar3;
                str = str2;
            } else {
                if (!g(lfVar)) {
                    return;
                }
                arrayMap.remove(str2);
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                ueVar = ueVar3;
                str = str2;
                com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "ad_invalid", null, numValueOf, (String) ueVar2.b, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, cVar.f2313h, 33554418);
            }
            if (atomicBoolean.compareAndSet(false, true)) {
                if (System.currentTimeMillis() - bVar.f1913i < c(bVar.j)) {
                    System.currentTimeMillis();
                    atomicBoolean.set(false);
                } else {
                    com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                    com.newleaf.app.android.victor.report.kissreport.c.n1(cVar2, "request", null, numValueOf, (String) ueVar.b, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, cVar2.f2313h, 33554418);
                    AppOpenAd.load(context, str, new AdRequest.Builder().build(), new fd(bVar, context));
                }
            }
        }
    }

    public static long c(int i2) {
        if (i2 == 0) {
            return 0L;
        }
        return (long) (Math.pow(2.0d, i2) * 1000.0d);
    }

    public static int e(String str) {
        Integer intOrNull;
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        List listD0 = StringsKt.d0((CharSequence) com.newleaf.app.android.victor.util.g.E("", "cms_splash_daily_show_count_" + xxa.a.z()), new char[]{'#'}, 6);
        if (listD0.size() < 2 || !Intrinsics.b(listD0.get(0), str) || (intOrNull = StringsKt.toIntOrNull((String) listD0.get(1))) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public static boolean g(lf lfVar) {
        long j = lfVar.b;
        return j <= 0 || System.currentTimeMillis() - j >= Const.EXPIRED_SPLASH_TIME;
    }

    public static void i(AdValue adValue, AppOpenAd appOpenAd, String str) {
        try {
            long valueMicros = adValue.getValueMicros();
            String currencyCode = adValue.getCurrencyCode();
            currencyCode.getClass();
            int precisionType = adValue.getPrecisionType();
            appOpenAd.getAdUnitId().getClass();
            try {
                new BigDecimal(String.valueOf(valueMicros / 1000.0d)).setScale(2, RoundingMode.HALF_UP).doubleValue();
            } catch (Exception e) {
                e.printStackTrace();
            }
            AdapterResponseInfo loadedAdapterResponseInfo = appOpenAd.getResponseInfo().getLoadedAdapterResponseInfo();
            loadedAdapterResponseInfo.getClass();
            String adSourceName = loadedAdapterResponseInfo.getAdSourceName();
            adSourceName.getClass();
            String adSourceId = loadedAdapterResponseInfo.getAdSourceId();
            adSourceId.getClass();
            String adSourceInstanceName = loadedAdapterResponseInfo.getAdSourceInstanceName();
            adSourceInstanceName.getClass();
            String adSourceInstanceId = loadedAdapterResponseInfo.getAdSourceInstanceId();
            adSourceInstanceId.getClass();
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("valueMicros", Long.valueOf(valueMicros));
            arrayMap.put(AppsFlyerProperties.CURRENCY_CODE, currencyCode);
            arrayMap.put("precision", Integer.valueOf(precisionType));
            arrayMap.put(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, appOpenAd.getAdUnitId());
            arrayMap.put("adSourceName", adSourceName);
            arrayMap.put("adSourceId", adSourceId);
            arrayMap.put("adSourceInstanceName", adSourceInstanceName);
            arrayMap.put("adSourceInstanceId", adSourceInstanceId);
            String string = arrayMap.toString();
            string.getClass();
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            Integer numValueOf = Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE);
            String adUnitId = appOpenAd.getAdUnitId();
            ResponseInfo responseInfo = appOpenAd.getResponseInfo();
            String mediationAdapterClassName = responseInfo != null ? responseInfo.getMediationAdapterClassName() : null;
            ResponseInfo responseInfo2 = appOpenAd.getResponseInfo();
            com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "impression", 0, numValueOf, adUnitId, mediationAdapterClassName, string, null, null, null, null, null, null, null, null, 0, null, responseInfo2 != null ? responseInfo2.getResponseId() : null, null, null, null, null, null, null, null, null, str, 33488832);
            ArrayMap arrayMap2 = new ArrayMap();
            arrayMap2.put(AdRevenueScheme.COUNTRY, "US");
            arrayMap2.put("ad_unit", appOpenAd.getAdUnitId());
            arrayMap2.put("ad_type", AppsFlyerAdNetworkEventType.APP_OPEN.toString());
            arrayMap2.put(AdRevenueScheme.PLACEMENT, "place");
            MediationNetwork mediationNetwork = MediationNetwork.GOOGLE_ADMOB;
            String currencyCode2 = Currency.getInstance(Locale.US).getCurrencyCode();
            currencyCode2.getClass();
            AppsFlyerLib.getInstance().logAdRevenue(new AFAdRevenueData(adSourceName, mediationNetwork, currencyCode2, valueMicros / 1000000.0d), arrayMap2);
            jna.a0(adValue);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final AppOpenAd d(String str) {
        Integer numValueOf = Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE);
        ArrayMap arrayMap = this.b;
        lf lfVar = (lf) arrayMap.get(str);
        if (lfVar == null) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "fail", 0, numValueOf, str, null, null, null, null, null, null, null, null, null, null, 0, null, null, SplashAdShowFailReason.OPEN_AD_NOT_AVAILABLE.getReason(), null, null, null, null, null, null, null, cVar.f2313h, 33423344);
            return null;
        }
        if (!g(lfVar)) {
            return lfVar.a;
        }
        arrayMap.remove(str);
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        com.newleaf.app.android.victor.report.kissreport.c.n1(cVar2, "ad_invalid", null, numValueOf, str, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, cVar2.f2313h, 33554418);
        return null;
    }

    public final SplashAdShowFailReason f(Activity activity) {
        int iE;
        long jLongValue;
        SplashAdShowFailReason splashAdShowFailReasonA = a.a();
        if (splashAdShowFailReasonA != null) {
            return splashAdShowFailReasonA;
        }
        AdFromChannel adFromChannel = c.a;
        if (c.i()) {
            String strJ0 = mq5.j0(System.currentTimeMillis());
            strJ0.getClass();
            iE = e(strJ0);
        } else {
            iE = this.l;
        }
        Lazy lazy = g.u;
        if (k.k.q()) {
            return SplashAdShowFailReason.UAC_FREE_PRIVILEGE;
        }
        if (activity == null || activity.isDestroyed()) {
            return SplashAdShowFailReason.ACTIVITY_NULL_OR_DESTROYED;
        }
        l lVar = xxa.a;
        UserInfo userInfoB = lVar.B();
        StartAdSwitch start_ad_switch = userInfoB != null ? userInfoB.getStart_ad_switch() : null;
        if (iE >= (start_ad_switch != null ? start_ad_switch.getMax() : 10)) {
            return SplashAdShowFailReason.MAX_SHOW_COUNT_REACHED;
        }
        if (com.newleaf.app.android.victor.paylib.a.l.e) {
            return SplashAdShowFailReason.IS_CURRENT_PAYING;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c.i()) {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            jLongValue = ((Number) com.newleaf.app.android.victor.util.g.E(0L, "cms_splash_last_show_time")).longValue();
        } else {
            jLongValue = this.k;
        }
        long j = (jCurrentTimeMillis - jLongValue) / 1000;
        UserInfo userInfoB2 = lVar.B();
        StartAdSwitch start_ad_switch2 = userInfoB2 != null ? userInfoB2.getStart_ad_switch() : null;
        int interval_time = 60;
        if (!c.i()) {
            interval_time = 60 * (start_ad_switch2 != null ? start_ad_switch2.getInterval_time() : 1);
        } else if (start_ad_switch2 != null) {
            int interval_sec = start_ad_switch2.getInterval_sec();
            Integer numValueOf = Integer.valueOf(interval_sec);
            if (interval_sec <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                interval_time = numValueOf.intValue();
            }
        }
        if (j <= interval_time) {
            return SplashAdShowFailReason.IN_COOLDOWN_PERIOD;
        }
        return null;
    }

    public final void h(Context context) {
        Integer numValueOf = Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE);
        if (xxa.a.g0()) {
            return;
        }
        AdFromChannel adFromChannel = c.a;
        if (c.k()) {
            AtomicBoolean atomicBoolean = this.d;
            if (atomicBoolean.get()) {
                return;
            }
            ue ueVar = ue.c;
            String str = (String) ueVar.b;
            String str2 = (String) ueVar.b;
            ArrayMap arrayMap = this.b;
            lf lfVar = (lf) arrayMap.get(str);
            if (lfVar != null) {
                if (!g(lfVar)) {
                    return;
                }
                arrayMap.remove(str2);
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "ad_invalid", null, numValueOf, str2, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, cVar.f2313h, 33554418);
            }
            if (atomicBoolean.compareAndSet(false, true)) {
                if (System.currentTimeMillis() - this.g < c(this.f1912h)) {
                    System.currentTimeMillis();
                    atomicBoolean.set(false);
                } else {
                    com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                    com.newleaf.app.android.victor.report.kissreport.c.n1(cVar2, "request", null, numValueOf, str2, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, cVar2.f2313h, 33554418);
                    AppOpenAd.load(context, str2, new AdRequest.Builder().build(), new ed(this, context));
                }
            }
        }
    }

    public final void j(AppOpenAd appOpenAd, Activity activity) {
        Integer numValueOf = Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE);
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String str = cVar.f2313h;
        if (a.d(activity, str)) {
            return;
        }
        SplashAdShowFailReason splashAdShowFailReasonF = f(activity);
        if (splashAdShowFailReasonF != null) {
            String adUnitId = appOpenAd.getAdUnitId();
            String reason = splashAdShowFailReasonF.getReason();
            ResponseInfo responseInfo = appOpenAd.getResponseInfo();
            String responseId = responseInfo != null ? responseInfo.getResponseId() : null;
            ResponseInfo responseInfo2 = appOpenAd.getResponseInfo();
            com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "fail", 0, numValueOf, adUnitId, responseInfo2 != null ? responseInfo2.getMediationAdapterClassName() : null, null, null, null, null, null, null, null, null, null, 0, null, responseId, reason, null, null, null, null, null, null, null, str, 33357792);
            return;
        }
        if (this.c.compareAndSet(false, true)) {
            appOpenAd.setFullScreenContentCallback(new gd(appOpenAd, this, str, activity));
            appOpenAd.setOnPaidEventListener(new cd(appOpenAd, this, str, appOpenAd));
            String adUnitId2 = appOpenAd.getAdUnitId();
            ResponseInfo responseInfo3 = appOpenAd.getResponseInfo();
            String mediationAdapterClassName = responseInfo3 != null ? responseInfo3.getMediationAdapterClassName() : null;
            ResponseInfo responseInfo4 = appOpenAd.getResponseInfo();
            com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "show", 0, numValueOf, adUnitId2, mediationAdapterClassName, null, null, null, null, null, null, null, null, null, 0, null, responseInfo4 != null ? responseInfo4.getResponseId() : null, null, null, null, null, null, null, null, null, str, 33488864);
            appOpenAd.show(activity);
        }
    }

    public final void k(Activity activity) {
        activity.getClass();
        SplashAdShowFailReason splashAdShowFailReasonA = k.k.q() ? SplashAdShowFailReason.UAC_FREE_PRIVILEGE : a.a();
        if (splashAdShowFailReasonA != null) {
            a.e(splashAdShowFailReasonA, lt8.a.f2313h, "");
            return;
        }
        AdFromChannel adFromChannel = c.a;
        if (c.i()) {
            ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new AdMobSplashAdManager$showCmsAd$1(this, activity, lt8.a.f2313h, null), 3);
            return;
        }
        AppOpenAd appOpenAdD = d((String) ue.c.b);
        if (appOpenAdD != null) {
            j(appOpenAdD, activity);
            return;
        }
        this.g = 0L;
        this.f1912h = 0;
        Lazy lazy = g.u;
        n39.o().getClass();
        Activity activityB = g.b();
        if (activityB != null) {
            h(activityB);
        }
        AppOpenAd appOpenAdD2 = d((String) ue.d.b);
        if (appOpenAdD2 != null) {
            j(appOpenAdD2, activity);
        } else {
            this.f1913i = 0L;
            this.j = 0;
        }
    }
}
