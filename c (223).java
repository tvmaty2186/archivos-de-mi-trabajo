package com.newleaf.app.android.victor.ad.cmsAd;

import android.app.Activity;
import android.view.ViewGroup;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.nativeAd.NativeAdBinder;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.google.android.ump.ConsentRequestParameters;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.bean.StartAdSwitch;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.manager.l;
import com.unity3d.services.core.configuration.AdsSdkInitializer;
import defpackage.ah6;
import defpackage.du4;
import defpackage.ee6;
import defpackage.gb6;
import defpackage.iy4;
import defpackage.j;
import defpackage.jw;
import defpackage.kc;
import defpackage.ki1;
import defpackage.lc;
import defpackage.lt8;
import defpackage.n39;
import defpackage.ph6;
import defpackage.rl7;
import defpackage.rv;
import defpackage.rz7;
import defpackage.si5;
import defpackage.uc;
import defpackage.wg;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.zc;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static com.newleaf.app.android.victor.ad.splash.b b;
    public static volatile boolean c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static RsAdManager$PlayerAdPreloadRequest f1904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static RsAdManager$PlayerAdPreloadRequest f1905i;
    public static xw5 j;
    public static AdFromChannel a = AdFromChannel.FROM_TYPE_CMS_AD_SDK;
    public static volatile String d = "";
    public static volatile Const.UserType e = Const.UserType.NORMAL;
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static final Object g = new Object();

    public static final void a(CmsAd cmsAd, String str) {
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String adUnitId = cmsAd.getAdUnitId();
        ResponseInfo responseInfo = cmsAd.getResponseInfo();
        String adapterClassName = responseInfo != null ? responseInfo.getAdapterClassName() : null;
        ResponseInfo responseInfo2 = cmsAd.getResponseInfo();
        String responseId = responseInfo2 != null ? responseInfo2.getResponseId() : null;
        Double dH = kotlin.text.c.h(str);
        com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "preload", null, null, adUnitId, adapterClassName, null, null, null, null, null, null, null, CmsAdSdk.INSTANCE.getSdkChannel() == Const.ChannelType.ADMOB ? "sdk_admob" : "sdk_max", null, 0, null, responseId, null, null, null, null, null, Double.valueOf(dH != null ? dH.doubleValue() : 0.0d), null, null, null, 62844902);
    }

    public static final void b() {
        if (CmsAdSdk.INSTANCE.isInit()) {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new RsAdManager$reportCmsAdSdkType$1(null));
        }
    }

    public static void c() {
        com.newleaf.app.android.victor.ad.splash.b bVar = b;
        if (bVar != null) {
            try {
                bVar.l = 0;
                bVar.k = 0L;
                bVar.f.removeCallbacksAndMessages(null);
            } catch (Exception unused) {
            }
        }
        d();
        c = false;
        lc lcVar = lc.c;
        lcVar.b.set(null);
        lcVar.a.set(null);
    }

    public static void d() {
        xw5 xw5Var = j;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        j = null;
    }

    public static Const.UserType e() {
        l lVar = xxa.a;
        if (lVar.I() == 1 && lVar.F() == 2) {
            return Const.UserType.AD_MEMBER;
        }
        if (lVar.I() == 1) {
            return Const.UserType.SUBSCRIBE_MEMBER;
        }
        return lVar.g0() ? Const.UserType.IN_APP_USER : Const.UserType.NORMAL;
    }

    public static void f(Activity activity) {
        activity.getClass();
        l lVar = xxa.a;
        UserInfo userInfoB = lVar.B();
        rv.S("RsAdManager", "initAd adSdkSwitch=" + (userInfoB != null ? Boolean.valueOf(userInfoB.getAdSdkSwitch()) : null));
        jw.k(activity).n(AdsSdkInitializer.class);
        UserInfo userInfoB2 = lVar.B();
        if (userInfoB2 == null || !userInfoB2.getAdSdkSwitch()) {
            g(activity);
        } else if (!j()) {
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new RsAdManager$initCmsAdSdk$1(activity, null), 3);
        } else {
            p();
            h();
        }
    }

    public static void g(Activity activity) {
        a = AdFromChannel.FROM_TYPE_ORIGINAL;
        synchronized (g) {
            f1904h = null;
            f1905i = null;
            Unit unit = Unit.a;
        }
        wg wgVarH = wg.c.h();
        rz7 rz7Var = new rz7(activity, 19);
        activity.getClass();
        wgVarH.a.requestConsentInfoUpdate(activity, new ConsentRequestParameters.Builder().build(), new j(8, wgVarH, rz7Var), new zc(rz7Var, 9));
        if (xxa.a.W()) {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new RsAdManager$initAdmob$2(null));
        }
    }

    public static void h() {
        if (b == null && k() && !xxa.a.g0()) {
            b = new com.newleaf.app.android.victor.ad.splash.b();
        }
    }

    public static boolean i() {
        return a == AdFromChannel.FROM_TYPE_CMS_AD_SDK;
    }

    public static boolean j() {
        if (CmsAdSdk.INSTANCE.isInit()) {
            return true;
        }
        Lazy lazy = g.u;
        return n39.o().g == n39.o().f;
    }

    public static boolean k() {
        if (!i()) {
            UserInfo userInfoB = xxa.a.B();
            StartAdSwitch start_ad_switch = userInfoB != null ? userInfoB.getStart_ad_switch() : null;
            if (start_ad_switch == null || !start_ad_switch.getEnable()) {
                return false;
            }
        }
        return true;
    }

    public static void l(String str, Set set) {
        set.getClass();
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB == null || !userInfoB.getAdSdkSwitch() || set.isEmpty()) {
            return;
        }
        RsAdManager$PlayerAdPreloadRequest rsAdManager$PlayerAdPreloadRequest = new RsAdManager$PlayerAdPreloadRequest(str, set);
        synchronized (g) {
            if (!rsAdManager$PlayerAdPreloadRequest.equals(f1905i) && !rsAdManager$PlayerAdPreloadRequest.equals(f1904h)) {
                CmsAdSdk.Companion companion = CmsAdSdk.INSTANCE;
                if (!companion.isInit()) {
                    f1904h = rsAdManager$PlayerAdPreloadRequest;
                    rv.S("RsAdManager", "[CMSAd][PlayerPreload] pending bookId=" + str + ", types=" + set + ", reason=sdk_not_initialized");
                    return;
                }
                f1904h = null;
                f1905i = rsAdManager$PlayerAdPreloadRequest;
                Unit unit = Unit.a;
                rv.S("RsAdManager", "[CMSAd][PlayerPreload] load ads bookId=" + str + ", types=" + set);
                companion.loadAdsByAdTypes(set);
            }
        }
    }

    public static void m(CmsAd cmsAd, Activity activity, ViewGroup viewGroup, NativeAdBinder nativeAdBinder, AdReportInfo adReportInfo, uc ucVar, String str, Map map, int i2) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        ViewGroup viewGroup2 = (i2 & 4) != 0 ? null : viewGroup;
        NativeAdBinder nativeAdBinder2 = (i2 & 8) != 0 ? null : nativeAdBinder;
        AdReportInfo adReportInfo2 = (i2 & 16) != 0 ? null : adReportInfo;
        uc ucVar2 = (i2 & 32) != 0 ? null : ucVar;
        boolean z = (i2 & 64) != 0;
        String str2 = (i2 & 128) != 0 ? null : str;
        Map mapD = (i2 & 256) != 0 ? kotlin.collections.b.d() : map;
        activity.getClass();
        mapD.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        String tBookId = adReportInfo2 != null ? adReportInfo2.getTBookId() : null;
        if (tBookId == null) {
            tBookId = "";
        }
        mapBuilder.put("t_book_id", tBookId);
        mapBuilder.put("episode_number", String.valueOf(adReportInfo2 != null ? adReportInfo2.getChapOrder() : 0));
        String chapterId = adReportInfo2 != null ? adReportInfo2.getChapterId() : null;
        mapBuilder.put("episode_id", chapterId != null ? chapterId : "");
        String str3 = (str2 == null || StringsKt.V(str2)) ? null : str2;
        String str4 = "null";
        mapBuilder.put("story_id", str3 == null ? "null" : str3);
        if (str3 != null) {
            Object obj = mapD.get("ad_progress");
            if (obj == null || (string = obj.toString()) == null) {
                string = "null";
            }
            mapBuilder.put("ad_progress", string);
            Object obj2 = mapD.get("algorithmic_strategy_id");
            if (obj2 == null || (string2 = obj2.toString()) == null) {
                string2 = "null";
            }
            mapBuilder.put("algorithmic_strategy_id", string2);
            Object obj3 = mapD.get("strategy_id_alg_list");
            if (obj3 == null || (string3 = obj3.toString()) == null) {
                string3 = "null";
            }
            mapBuilder.put("strategy_id_alg_list", string3);
            Object obj4 = mapD.get("fail_type");
            if (obj4 == null || (string4 = obj4.toString()) == null) {
                string4 = "null";
            }
            mapBuilder.put("fail_type", string4);
            Object obj5 = mapD.get("is_hit_cache");
            if (obj5 != null && (string5 = obj5.toString()) != null) {
                str4 = string5;
            }
            mapBuilder.put("is_hit_cache", str4);
        }
        Map mapBuild = mapBuilder.build();
        int i3 = 16;
        if (cmsAd instanceof RewardAd) {
            RewardAd rewardAd = (RewardAd) cmsAd;
            d();
            if (z && !activity.isFinishing() && !activity.isDestroyed()) {
                xw5 xw5Var = new xw5(activity);
                xw5Var.show();
                j = xw5Var;
            }
            kc kcVar = new kc(lc.c, "cms_reward");
            rewardAd.setRewardAdCallback(new rl7(kcVar, 8, ucVar2, rewardAd));
            rewardAd.setEarnedRewardCallback(new ph6(ucVar2, i3));
            rewardAd.setOnPaidEventListener(new iy4(rewardAd));
            ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new RsAdManager$showRewardAd$5(kcVar, rewardAd, activity, str2, mapBuild, null), 3);
            return;
        }
        if (cmsAd instanceof InterstitialAd) {
            InterstitialAd interstitialAd = (InterstitialAd) cmsAd;
            kc kcVar2 = new kc(lc.e, "cms_interstitial");
            interstitialAd.setInterstitialAdCallback(new rl7(kcVar2, 7, ucVar2, interstitialAd));
            interstitialAd.setOnPaidEventListener(new si5(interstitialAd, 17));
            ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new RsAdManager$showInterstitialAd$3(kcVar2, interstitialAd, activity, str2, mapBuild, null), 3);
            return;
        }
        if (cmsAd instanceof SplashAd) {
            SplashAd splashAd = (SplashAd) cmsAd;
            splashAd.setSplashAdCallback(new ah6(13, ucVar2, splashAd));
            splashAd.setOnPaidEventListener(new gb6(splashAd));
            ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new RsAdManager$showSplashAd$3(activity, lt8.a.f2313h, splashAd, str2, mapBuild, null), 3);
            return;
        }
        if (cmsAd instanceof NativeAd) {
            NativeAd nativeAd = (NativeAd) cmsAd;
            if (viewGroup2 == null || nativeAdBinder2 == null) {
                return;
            }
            nativeAd.setNativeAdCallback(new ee6(i3, ucVar2, nativeAd));
            nativeAd.setOnPaidEventListener(new du4(nativeAd));
            ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new RsAdManager$showNativeAd$3(nativeAd, activity, viewGroup2, nativeAdBinder2, str2, mapBuild, null), 3);
        }
    }

    public static void n(CmsAdSdkConst$CmsAdPageName cmsAdSdkConst$CmsAdPageName) {
        cmsAdSdkConst$CmsAdPageName.getClass();
        o(cmsAdSdkConst$CmsAdPageName.getValue());
    }

    public static void o(String str) {
        str.getClass();
        CmsAdSdk.Companion companion = CmsAdSdk.INSTANCE;
        if (companion.isInit()) {
            rv.S("RsAdManager", "show ad page ".concat(str));
            companion.showAdPage(str);
        }
    }

    public static void p() {
        String userId;
        CmsAdSdk.Companion companion = CmsAdSdk.INSTANCE;
        if (companion.isInit()) {
            Const.UserType userTypeE = e();
            String strA = xxa.a.A();
            com.cms.ad.sdk.api.UserInfo userInfo = companion.getUserInfo();
            if (userInfo == null || (userId = userInfo.getUserId()) == null) {
                userId = "";
            }
            if (Intrinsics.b(strA, userId) && userTypeE == e) {
                return;
            }
            e = userTypeE;
            rv.S("RsAdManager", "cmsAdSdk updateUserInfo userType=" + e);
            companion.updateUserInfo(new com.cms.ad.sdk.api.UserInfo(strA, e));
        }
    }
}
