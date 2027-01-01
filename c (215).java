package com.newleaf.app.android.victor.player.ad;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.h;
import defpackage.ab6;
import defpackage.bt1;
import defpackage.bv6;
import defpackage.ct1;
import defpackage.cv6;
import defpackage.jc7;
import defpackage.js1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.n39;
import defpackage.p91;
import defpackage.rv;
import defpackage.tv7;
import defpackage.uv7;
import defpackage.xa;
import defpackage.xt6;
import defpackage.zu6;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public static final /* synthetic */ int p = 0;
    public final h a;
    public boolean b;
    public boolean c;
    public uv7 f;
    public tv7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public tv7 f2165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public tv7 f2166i;
    public jc7 k;
    public Function0 m;
    public xa n;
    public long o;
    public final Lazy d = kotlin.a.b(new xt6(1));
    public final Lazy e = kotlin.a.b(new xt6(2));
    public String j = "";
    public final Lazy l = kotlin.a.b(new xt6(3));

    static {
        new AtomicInteger(0);
    }

    public c(h hVar) {
        this.a = hVar;
    }

    public static void i(c cVar, String str, String str2, EpisodeEntity episodeEntity, String str3, String str4, String str5, Double d, String str6, String str7, String str8, int i2) {
        Integer numValueOf;
        String str9 = (i2 & 8) != 0 ? null : str3;
        String str10 = (i2 & 16) != 0 ? null : str4;
        String str11 = (i2 & 32) != 0 ? null : str5;
        Double d2 = (i2 & 64) != 0 ? null : d;
        String str12 = (i2 & 128) != 0 ? null : str6;
        String str13 = (i2 & 256) != 0 ? null : str7;
        String str14 = (i2 & 512) != 0 ? null : str8;
        h hVar = cVar.a;
        if (str.equals("start")) {
            cVar.o = System.currentTimeMillis();
        }
        if (!str.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) || cVar.o == 0) {
            numValueOf = null;
        } else {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - cVar.o);
            cVar.o = 0L;
            numValueOf = Integer.valueOf(iCurrentTimeMillis);
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
        Integer numValueOf2 = episodeEntity != null ? Integer.valueOf(episodeEntity.getSerial_number()) : null;
        PlayletEntity playletEntity = hVar.E;
        String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
        String str15 = hVar.R0;
        PlayletEntity playletEntity2 = hVar.E;
        com.newleaf.app.android.victor.report.kissreport.c.n1(cVar2, str, 0, 20007, str2, str14, str11, book_id, chapter_id, numValueOf2, playletEntity2 != null ? playletEntity2.getT_book_id() : null, str10, numValueOf, null, null, 0, str15, str9, null, null, null, null, null, d2, str12, str13, null, 37646336);
    }

    public final void a(String str, AppCompatActivity appCompatActivity) {
        Lazy lazy = g.u;
        n39.o().getClass();
        Activity activityB = g.b();
        if (activityB == null) {
            return;
        }
        AdLoader adLoaderBuild = new AdLoader.Builder(activityB, str).forNativeAd(new p91(str, this, appCompatActivity, activityB)).withAdListener(new cv6(this, str)).withNativeAdOptions(new NativeAdOptions.Builder().setMediaAspectRatio(1).setVideoOptions(new VideoOptions.Builder().setStartMuted(false).build()).build()).build();
        adLoaderBuild.getClass();
        e().put(str, new bv6(adLoaderBuild));
    }

    public final void b(String str) {
        bt1 bt1Var;
        if (str == null || str.equals(this.j)) {
            jc7 jc7Var = this.k;
            if (jc7Var != null) {
                ab6 ab6Var = ct1.a;
                if (ab6Var.B().containsKey(1000)) {
                    bt1Var = (bt1) js1.g(1000, ab6Var.B());
                } else {
                    bt1Var = new bt1(1000);
                    ab6Var.B().put(1000, bt1Var);
                }
                bt1Var.d(jc7Var);
            }
            this.k = null;
            this.j = "";
        }
    }

    public final void c(String str) {
        zu6 zu6Var = (zu6) d().get(str);
        if (zu6Var != null) {
            Object obj = zu6Var.a;
            if (obj instanceof NativeAd) {
                NativeAd nativeAd = obj instanceof NativeAd ? (NativeAd) obj : null;
                if (nativeAd != null) {
                    nativeAd.destroy();
                }
            } else if (obj instanceof com.cms.ad.sdk.api.nativeAd.NativeAd) {
                com.cms.ad.sdk.api.nativeAd.NativeAd nativeAd2 = obj instanceof com.cms.ad.sdk.api.nativeAd.NativeAd ? (com.cms.ad.sdk.api.nativeAd.NativeAd) obj : null;
                if (nativeAd2 != null) {
                    nativeAd2.destroy();
                }
            }
            NativeAdView nativeAdView = zu6Var.c;
            if (nativeAdView != null) {
                nativeAdView.destroy();
            }
        }
        d().remove(str);
    }

    public final LinkedHashMap d() {
        return (LinkedHashMap) this.d.getValue();
    }

    public final Map e() {
        return (Map) this.e.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    public final void f() {
        c cVar;
        bv6 bv6Var;
        AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
        if (com.newleaf.app.android.victor.ad.cmsAd.c.i()) {
            if (g()) {
                return;
            }
            ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new NativeAdManager$loadCmsNativeAd$1(this, null), 3);
            return;
        }
        if (g()) {
            return;
        }
        Iterator it = e().entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            if (this.d().get(str) != null || (bv6Var = (bv6) this.e().get(str)) == null) {
                cVar = this;
            } else {
                AdLoader adLoader = bv6Var.a;
                if (adLoader.isLoading()) {
                    cVar = this;
                } else {
                    cVar = this;
                    i(cVar, "request", str, this.a.K(), null, null, null, null, null, null, null, 1016);
                    adLoader.loadAd(new AdRequest.Builder().build());
                }
            }
            this = cVar;
        }
    }

    public final boolean g() {
        h hVar = this.a;
        if (hVar.W().e().e()) {
            return true;
        }
        return hVar.W().d().g();
    }

    public final void h(String str) {
        rv.C("NativeAdManager", "showAd unavailable, remove inserted ads, reason=".concat(str));
        this.a.W().o(str, false);
    }
}
