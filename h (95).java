package com.newleaf.app.android.victor.ad;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.sdk.AppLovinMediationProvider;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.WatchAdsParams;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import defpackage.ai3;
import defpackage.do3;
import defpackage.geb;
import defpackage.ij6;
import defpackage.ki1;
import defpackage.n39;
import defpackage.os6;
import defpackage.qc4;
import defpackage.qo2;
import defpackage.rv;
import defpackage.uc;
import defpackage.vr9;
import defpackage.xc;
import defpackage.yz0;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h implements uc {
    public final Context a;
    public final int b;
    public final int c;
    public final AtomicBoolean d;
    public geb e;
    public final String f;
    public vr9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1909i;
    public final LinkedHashMap j;
    public final Lazy k;
    public final qo2 l;

    public h(Context context, int i2, int i3) {
        context.getClass();
        this.a = context;
        this.b = i2;
        this.c = i3;
        this.d = new AtomicBoolean(false);
        Lazy lazy = g.u;
        this.f = "AdmobAdManager";
        this.j = new LinkedHashMap();
        this.k = kotlin.a.b(new ai3(this, 0));
        this.l = new qo2(this, 21);
    }

    @Override // defpackage.uc
    public final void A(String str, double d, String str2, AdFormat adFormat) {
        str2.getClass();
        adFormat.getClass();
        rv.r(this.f, a(str2, AppLovinMediationProvider.ADMOB, str) + "ExtraAdHelper:onAdImpression adUnitId:" + str2 + " type=admob");
    }

    public final String a(String str, String str2, String str3) {
        String str4 = null;
        if (str3 != null) {
            MatchResult matchResultFind$default = Regex.find$default(new Regex("adSourceName=([^,}]+)"), str3, 0, 2, null);
            String str5 = matchResultFind$default != null ? (String) CollectionsKt.R(1, matchResultFind$default.c()) : null;
            if (str5 != null && !StringsKt.V(str5)) {
                str4 = str5;
            }
        }
        LinkedHashMap linkedHashMap = this.j;
        if (str4 == null || StringsKt.V(str4)) {
            CharSequence charSequence = (CharSequence) linkedHashMap.get(str);
            if (charSequence != null && !StringsKt.V(charSequence)) {
                Object obj = linkedHashMap.get(str);
                obj.getClass();
                str2 = (String) obj;
            } else if (StringsKt.V(str2)) {
                str2 = "unknown";
            }
        } else {
            linkedHashMap.put(str, str4);
            str2 = str4;
        }
        return yz0.h("adSource=", str2, "  ");
    }

    public final void b(geb gebVar) {
        this.e = gebVar;
    }

    public final void c(vr9 vr9Var) {
        this.g = vr9Var;
    }

    @Override // defpackage.uc
    public final void d(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        rv.r(this.f, do3.k(a(str, str2, null), "ExtraAdHelper:onAdClicked adUnitId:", str, " type=", str2));
    }

    public final void g(boolean z) {
        vr9 vr9Var = this.g;
        boolean z2 = false;
        if (vr9Var != null && !((Boolean) vr9Var.invoke()).booleanValue()) {
            z2 = true;
        }
        rv.r(this.f, "ExtraAdHelper: enableShowAd = " + (!z2));
        vr9 vr9Var2 = this.g;
        if (vr9Var2 == null || ((Boolean) vr9Var2.invoke()).booleanValue()) {
            AdReportInfo adReportInfo = new AdReportInfo();
            adReportInfo.setLocation(this.b);
            adReportInfo.setChangeAmount(this.c);
            ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new ExtraAdHelper$startAd$1(this, z, adReportInfo, null), 3);
        }
    }

    @Override // defpackage.uc
    public final void h(String str, String str2, AdFormat adFormat) {
        geb gebVar;
        ij6.v(str, str2, adFormat);
        Integer num = null;
        rv.r(this.f, do3.k(a(str, str2, null), "ExtraAdHelper:onAdDismissedFullScreenContent adUnitId:", str, " type=", str2));
        this.j.remove(str);
        Lazy lazy = g.u;
        n39.o().p();
        com.newleaf.app.android.victor.ad.mapleAd.a aVar = com.newleaf.app.android.victor.ad.mapleAd.a.a;
        com.newleaf.app.android.victor.ad.mapleAd.a.n();
        AdFormat adFormat2 = AdFormat.REWARDED;
        if (adFormat == adFormat2) {
            long j = this.f1909i;
            boolean z = this.f1908h;
            if (j > 0 && !z && os6.a.h()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                if (jElapsedRealtime < 0) {
                    jElapsedRealtime = 0;
                }
                long j2 = jElapsedRealtime / 1000;
                if (j2 > 2147483647L) {
                    j2 = 2147483647L;
                }
                int i2 = (int) j2;
                Integer numValueOf = Integer.valueOf(i2);
                int ad_play_min_time = com.newleaf.app.android.victor.manager.k.k.r().getAd_play_min_time();
                if (ad_play_min_time <= 0) {
                    ad_play_min_time = 60;
                }
                if (i2 >= ad_play_min_time) {
                    num = numValueOf;
                }
            }
        }
        Integer num2 = num;
        geb gebVar2 = this.e;
        if (gebVar2 != null) {
            WatchAdsParams watchAdsParamsCopy$default = (WatchAdsParams) gebVar2.b;
            Function1 function1 = (Function1) gebVar2.c;
            WebProtocol webProtocol = (WebProtocol) gebVar2.a;
            if (((h) gebVar2.d).f1908h || num2 != null) {
                if (num2 != null) {
                    watchAdsParamsCopy$default = WatchAdsParams.copy$default(watchAdsParamsCopy$default, 0, 0, null, 0, num2, 1, 15, null);
                }
                String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), watchAdsParamsCopy$default, 6, null));
                json.getClass();
                function1.invoke(json);
            } else {
                String json2 = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 2, "ad load fail", webProtocol.getName(), watchAdsParamsCopy$default));
                json2.getClass();
                function1.invoke(json2);
            }
        }
        if (adFormat == adFormat2) {
            this.f1909i = 0L;
            this.f1908h = false;
        }
        if (!this.d.compareAndSet(true, false) || (gebVar = this.e) == null) {
            return;
        }
        geb.a(gebVar);
    }

    public final void i() {
        vr9 vr9Var = this.g;
        boolean z = false;
        if (vr9Var != null && !((Boolean) vr9Var.invoke()).booleanValue()) {
            z = true;
        }
        rv.r(this.f, "ExtraAdHelper -> startCMSSdkAd: enableShowAd = " + (!z));
        vr9 vr9Var2 = this.g;
        if (vr9Var2 == null || ((Boolean) vr9Var2.invoke()).booleanValue()) {
            ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new ExtraAdHelper$startCMSSdkAd$1(this, null), 3);
        }
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public final void onUserEarnedReward(RewardItem rewardItem) {
        rewardItem.getClass();
        rv.r(this.f, "ExtraAdHelper:onUserEarnedReward");
        this.f1908h = true;
    }

    @Override // defpackage.uc
    public final void s(LoadAdError loadAdError, String str, AdFormat adFormat) {
        str.getClass();
        adFormat.getClass();
        rv.r(this.f, do3.k(a(str, AppLovinMediationProvider.ADMOB, null), "ExtraAdHelper:onAdFailedToLoad,adUnitId:", str, " type=admob error=", loadAdError.getMessage()));
    }

    @Override // defpackage.uc
    public final void t(String str) {
        str.getClass();
        rv.r(this.f, a(str, AppLovinMediationProvider.ADMOB, null) + "ExtraAdHelper:onAdLoaded adUnitId:" + str + " type=admob");
        if (this.d.compareAndSet(true, false)) {
            ((xc) this.k.getValue()).c();
            g(false);
        }
    }

    @Override // defpackage.uc
    public final void u(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        rv.r(this.f, do3.k(a(str, str2, null), "ExtraAdHelper:onAdShowedFullScreenContent adUnitId:", str, " type=", str2));
        if (adFormat == AdFormat.REWARDED) {
            this.f1908h = false;
            this.f1909i = SystemClock.elapsedRealtime();
        }
        if (this.d.compareAndSet(true, false)) {
            ((xc) this.k.getValue()).c();
        }
    }

    @Override // defpackage.uc
    public final void v(AdError adError, String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        rv.r(this.f, do3.k(a(str, str2, null), "ExtraAdHelper:onAdFailedToShowFullScreenContent adUnitId:", str, " type=", str2));
        this.j.remove(str);
        if (adFormat == AdFormat.REWARDED) {
            this.f1909i = 0L;
            this.f1908h = false;
        }
        geb gebVar = this.e;
        if (gebVar != null) {
            WebProtocol webProtocol = (WebProtocol) gebVar.a;
            String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 2, "ad show fail", webProtocol.getName(), (WatchAdsParams) gebVar.b));
            json.getClass();
            ((Function1) gebVar.c).invoke(json);
        }
    }
}
