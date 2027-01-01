package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class to4 {
    public ContentProgressProvider a;
    public final no4 b;
    public final co4 c;
    public final int d;
    public final ViewGroup e;
    public final AdDisplayContainer f;
    public final AdsLoader g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AdsManager f4217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImaSdkFactory f4218i;
    public AdsRequest j;
    public boolean k;
    public boolean l;
    public BaseEpisodeEntity m;
    public String n;
    public final Handler o;
    public final lw3 p;
    public final oo4 q;

    /* JADX WARN: Type inference failed for: r6v4, types: [oo4] */
    public to4(Context context, ViewGroup viewGroup, String str, ContentProgressProvider contentProgressProvider, no4 no4Var, co4 co4Var, ro4 ro4Var, boolean z, int i2) {
        context.getClass();
        viewGroup.getClass();
        contentProgressProvider.getClass();
        no4Var.getClass();
        this.a = contentProgressProvider;
        this.b = no4Var;
        this.c = co4Var;
        this.d = i2;
        this.e = viewGroup;
        ImaSdkFactory imaSdkFactory = ImaSdkFactory.getInstance();
        imaSdkFactory.getClass();
        this.f4218i = imaSdkFactory;
        this.n = "";
        this.o = new Handler(Looper.getMainLooper());
        this.p = new lw3(this, 9);
        this.q = new AdEvent.AdEventListener() { // from class: oo4
            @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
            public final void onAdEvent(AdEvent adEvent) {
                int serial_number;
                String t_book_id;
                String chapter_id;
                String book_id;
                String str2;
                String t_book_id2;
                String chapter_id2;
                String book_id2;
                to4 to4Var = this.a;
                int i3 = to4Var.d;
                no4 no4Var2 = to4Var.b;
                Handler handler = to4Var.o;
                co4 co4Var2 = to4Var.c;
                adEvent.getClass();
                if (adEvent.getType() != AdEvent.AdEventType.AD_PROGRESS) {
                    Objects.toString(adEvent.getType());
                }
                int i4 = so4.$EnumSwitchMapping$0[adEvent.getType().ordinal()];
                if (i4 == 1) {
                    to4Var.k = true;
                    return;
                }
                if (i4 == 2) {
                    co4Var2.C();
                    return;
                }
                Integer numValueOf = null;
                if (i4 == 3) {
                    handler.removeCallbacksAndMessages(null);
                    to4Var.e();
                    return;
                }
                if (i4 == 6) {
                    handler.removeCallbacksAndMessages(null);
                    to4Var.b();
                    co4Var2.B();
                    return;
                }
                switch (i4) {
                    case 8:
                        co4Var2.t();
                        break;
                    case 9:
                        Objects.toString(adEvent.getType());
                        adEvent.toString();
                        Map<String, String> adData = adEvent.getAdData();
                        String str3 = adData != null ? adData.get(ErrorResponseData.JSON_ERROR_CODE) : null;
                        try {
                            Map<String, String> adData2 = adEvent.getAdData();
                            if (adData2 != null && (str2 = adData2.get("adBreakTime")) != null) {
                                numValueOf = Integer.valueOf(Integer.parseInt(str2));
                            }
                        } catch (Exception unused) {
                            numValueOf = -2;
                        }
                        if (Intrinsics.b(str3, "403")) {
                            co4Var2.t();
                        }
                        if (Intrinsics.b(str3, "403") || Intrinsics.b(str3, "1009")) {
                            c cVar = lt8.a;
                            BaseEpisodeEntity baseEpisodeEntity = to4Var.m;
                            String str4 = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
                            BaseEpisodeEntity baseEpisodeEntity2 = to4Var.m;
                            String str5 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                            BaseEpisodeEntity baseEpisodeEntity3 = to4Var.m;
                            serial_number = baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0;
                            BaseEpisodeEntity baseEpisodeEntity4 = to4Var.m;
                            c.n1(cVar, "fail", null, Integer.valueOf(i3), null, null, null, str4, str5, Integer.valueOf(serial_number), (baseEpisodeEntity4 == null || (t_book_id = baseEpisodeEntity4.getT_book_id()) == null) ? "" : t_book_id, str3, null, "ima", null, numValueOf != null ? numValueOf.intValue() : -2, to4Var.n, null, null, null, null, null, null, null, null, null, null, 67053626);
                        }
                        break;
                    case 10:
                        c cVar2 = lt8.a;
                        String strValueOf = String.valueOf(no4Var2.w);
                        BaseEpisodeEntity baseEpisodeEntity5 = to4Var.m;
                        String str6 = (baseEpisodeEntity5 == null || (book_id2 = baseEpisodeEntity5.getBook_id()) == null) ? "" : book_id2;
                        BaseEpisodeEntity baseEpisodeEntity6 = to4Var.m;
                        String str7 = (baseEpisodeEntity6 == null || (chapter_id2 = baseEpisodeEntity6.getChapter_id()) == null) ? "" : chapter_id2;
                        BaseEpisodeEntity baseEpisodeEntity7 = to4Var.m;
                        serial_number = baseEpisodeEntity7 != null ? baseEpisodeEntity7.getSerial_number() : 0;
                        BaseEpisodeEntity baseEpisodeEntity8 = to4Var.m;
                        c.n1(cVar2, "click", null, Integer.valueOf(i3), strValueOf, null, null, str6, str7, Integer.valueOf(serial_number), (baseEpisodeEntity8 == null || (t_book_id2 = baseEpisodeEntity8.getT_book_id()) == null) ? "" : t_book_id2, null, null, "ima", null, no4Var2.x0(), to4Var.n, null, null, null, null, null, null, null, null, null, null, 67054642);
                        break;
                    case 11:
                        if (!no4Var2.y0()) {
                            handler.postDelayed(to4Var.p, 8000L);
                        }
                        break;
                }
            }
        };
        ImaSdkSettings imaSdkSettingsCreateImaSdkSettings = imaSdkFactory.createImaSdkSettings();
        imaSdkSettingsCreateImaSdkSettings.getClass();
        imaSdkSettingsCreateImaSdkSettings.setLanguage(str);
        imaSdkSettingsCreateImaSdkSettings.setAutoPlayAdBreaks(z);
        AdDisplayContainer adDisplayContainerCreateAdDisplayContainer = ImaSdkFactory.createAdDisplayContainer(viewGroup, no4Var);
        adDisplayContainerCreateAdDisplayContainer.getClass();
        this.f = adDisplayContainerCreateAdDisplayContainer;
        try {
            this.g = imaSdkFactory.createAdsLoader(context, imaSdkSettingsCreateImaSdkSettings, adDisplayContainerCreateAdDisplayContainer);
        } catch (Error e) {
            e.printStackTrace();
            FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
            if (firebaseCrashlyticsC != null) {
                firebaseCrashlyticsC.recordException(e);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            FirebaseCrashlytics firebaseCrashlyticsC2 = ap3.c();
            if (firebaseCrashlyticsC2 != null) {
                firebaseCrashlyticsC2.recordException(e2);
            }
        }
        AdsLoader adsLoader = this.g;
        if (adsLoader != null) {
            adsLoader.addAdErrorListener(new po4(this, 0));
        }
        AdsLoader adsLoader2 = this.g;
        if (adsLoader2 != null) {
            adsLoader2.addAdsLoadedListener(new qo4(this));
        }
    }

    public final void a() {
        AdsManager adsManager;
        if (!this.b.z || (adsManager = this.f4217h) == null) {
            return;
        }
        adsManager.pause();
    }

    public final void b() {
        AdsManager adsManager = this.f4217h;
        if (adsManager != null) {
            adsManager.discardAdBreak();
            AdsManager adsManager2 = this.f4217h;
            if (adsManager2 != null) {
                adsManager2.destroy();
            }
            AdsManager adsManager3 = this.f4217h;
            if (adsManager3 != null) {
                adsManager3.removeAdEventListener(this.q);
            }
            this.b.release();
            this.k = false;
        }
        if (this.l || this.f4217h != null) {
            AdsLoader adsLoader = this.g;
            if (adsLoader != null) {
                adsLoader.release();
            }
            this.l = false;
        }
        this.f4217h = null;
    }

    public final void c(String str) {
        AdsLoader adsLoader;
        String t_book_id;
        String chapter_id;
        String book_id;
        if (str == null || str.length() == 0 || (adsLoader = this.g) == null) {
            e();
            return;
        }
        b();
        AdsRequest adsRequestCreateAdsRequest = this.f4218i.createAdsRequest();
        adsRequestCreateAdsRequest.setAdTagUrl(str);
        adsRequestCreateAdsRequest.setContentProgressProvider(this.a);
        adsRequestCreateAdsRequest.setVastLoadTimeout(3000.0f);
        adsLoader.requestAds(adsRequestCreateAdsRequest);
        this.l = true;
        c cVar = lt8.a;
        BaseEpisodeEntity baseEpisodeEntity = this.m;
        String str2 = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
        BaseEpisodeEntity baseEpisodeEntity2 = this.m;
        String str3 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
        BaseEpisodeEntity baseEpisodeEntity3 = this.m;
        int serial_number = baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0;
        BaseEpisodeEntity baseEpisodeEntity4 = this.m;
        c.n1(cVar, "request", null, Integer.valueOf(this.d), null, null, null, str2, str3, Integer.valueOf(serial_number), (baseEpisodeEntity4 == null || (t_book_id = baseEpisodeEntity4.getT_book_id()) == null) ? "" : t_book_id, null, null, "ima", null, this.b.x0(), this.n, null, null, null, null, null, null, null, null, null, null, 67054650);
        this.j = adsRequestCreateAdsRequest;
    }

    public final void d() {
        AdsManager adsManager;
        no4 no4Var = this.b;
        if (!no4Var.z || no4Var.x || (adsManager = this.f4217h) == null) {
            return;
        }
        adsManager.resume();
    }

    public final void e() {
        no4 no4Var = this.b;
        this.c.x(no4Var.x0(), no4Var.A);
        no4Var.B0(false);
        this.k = false;
    }

    public final void f() {
        AdsManager adsManager = this.f4217h;
        if (adsManager != null) {
            adsManager.discardAdBreak();
        }
    }
}
