package defpackage;

import android.app.Activity;
import android.os.SystemClock;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdPreloader;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c55 {
    public static final AtomicInteger g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicInteger f407h;
    public String a;
    public InterstitialAd b;
    public final String c;
    public uc d;
    public AdReportInfo e;
    public long f;

    static {
        new AtomicInteger(0);
        g = new AtomicInteger(0);
        f407h = new AtomicInteger(0);
    }

    public c55(String str) {
        this.a = str;
        Lazy lazy = g.u;
        this.c = "AdmobAdManager";
    }

    public final boolean a(AdReportInfo adReportInfo) {
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        if (!InterstitialAdPreloader.isAdAvailable(this.a)) {
            return false;
        }
        this.e = adReportInfo;
        InterstitialAd interstitialAdPollAd = InterstitialAdPreloader.pollAd(this.a);
        this.b = interstitialAdPollAd;
        if (interstitialAdPollAd == null) {
            return true;
        }
        lc lcVar = lc.f;
        kc kcVar = new kc(lcVar, "admob_interstitial");
        interstitialAdPollAd.setFullScreenContentCallback(new b55(kcVar, this));
        interstitialAdPollAd.setOnPaidEventListener(new kw3(this, 8));
        Lazy lazy = g.u;
        n39.o().getClass();
        Activity activityB = g.b();
        if (activityB == null) {
            return true;
        }
        c cVar = lt8.a;
        String str = this.a;
        InterstitialAd interstitialAd = this.b;
        String responseId = null;
        String mediationAdapterClassName = (interstitialAd == null || (responseInfo2 = interstitialAd.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName();
        AdReportInfo adReportInfo2 = this.e;
        String storyId = adReportInfo2 != null ? adReportInfo2.getStoryId() : null;
        AdReportInfo adReportInfo3 = this.e;
        String chapterId = adReportInfo3 != null ? adReportInfo3.getChapterId() : null;
        AdReportInfo adReportInfo4 = this.e;
        Integer numValueOf = adReportInfo4 != null ? Integer.valueOf(adReportInfo4.getChapOrder()) : null;
        AdReportInfo adReportInfo5 = this.e;
        String tBookId = adReportInfo5 != null ? adReportInfo5.getTBookId() : null;
        AdReportInfo adReportInfo6 = this.e;
        String playTraceId = adReportInfo6 != null ? adReportInfo6.getPlayTraceId() : null;
        InterstitialAd interstitialAd2 = this.b;
        if (interstitialAd2 != null && (responseInfo = interstitialAd2.getResponseInfo()) != null) {
            responseId = responseInfo.getResponseId();
        }
        c.n1(cVar, "show", 0, 20006, str, mediationAdapterClassName, "", storyId, chapterId, numValueOf, tBookId, null, null, null, null, 0, playTraceId, responseId, null, null, null, null, null, null, null, null, null, 67009536);
        kcVar.b = SystemClock.elapsedRealtime();
        lcVar.b.set(kcVar);
        try {
            interstitialAdPollAd.show(activityB);
            return true;
        } catch (Throwable th) {
            kcVar.b();
            throw th;
        }
    }
}
