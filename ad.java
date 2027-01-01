package defpackage;

import android.app.Activity;
import android.content.Context;
import android.media.metrics.LogSessionId;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.x2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.newleaf.app.android.victor.ad.splash.SplashAdShowFailReason;
import com.newleaf.app.android.victor.ad.splash.a;
import com.newleaf.app.android.victor.ad.splash.b;
import com.vungle.ads.internal.network.q;
import com.vungle.ads.internal.network.r;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ad implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ad(Activity activity, String str, boolean z, b bVar) {
        this.a = 0;
        this.d = activity;
        this.b = str;
        this.c = z;
        this.e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Activity activity = (Activity) this.d;
                String str = (String) this.b;
                boolean z = this.c;
                b bVar = (b) this.e;
                a aVar = b.n;
                if (a.b(activity, str, z, true)) {
                    if (!com.newleaf.app.android.victor.deeplink.b.I.A && !os6.a.i()) {
                        a.e(SplashAdShowFailReason.SPLASH_NOT_READY, str, "startup_not_finished");
                        return;
                    }
                    wg wgVarH = wg.c.h();
                    String str2 = lt8.a.a;
                    bd bdVar = new bd(activity, str, z, bVar);
                    str2.getClass();
                    wgVarH.a(activity, "appForeground", str2, false, bdVar, null);
                    return;
                }
                return;
            case 1:
                ((EventServiceImpl) this.d).a((String) this.b, (Map) this.e, this.c);
                return;
            case 2:
                Context context = (Context) this.d;
                boolean z2 = this.c;
                rf3 rf3Var = (rf3) this.b;
                zx7 zx7Var = (zx7) this.e;
                fe6 fe6VarG = fe6.g(context);
                if (fe6VarG == null) {
                    te6.J0("MediaMetricsService unavailable.");
                    return;
                }
                if (z2) {
                    q52 q52Var = rf3Var.s;
                    q52Var.getClass();
                    q52Var.f.a(fe6VarG);
                }
                LogSessionId logSessionIdI = fe6VarG.i();
                synchronized (zx7Var) {
                    np1 np1Var = zx7Var.b;
                    np1Var.getClass();
                    np1Var.f(logSessionIdI);
                }
                return;
            case 3:
                em3 em3Var = (em3) this.d;
                zu1 zu1Var = (zu1) this.b;
                xc3 xc3Var = (xc3) this.e;
                ((gv1) em3Var.b).d(zu1Var, xc3Var.a, this.c);
                return;
            case 4:
                r.a((r) this.d, (q) this.e, (String) this.b, this.c);
                return;
            case 5:
                x2.a(this.c, (MaxAdExpirationListener) this.d, (MaxAd) this.b, (MaxAd) this.e);
                return;
            case 6:
                x2.a(this.c, (MaxRewardedAdListener) this.d, (MaxAd) this.b, (MaxReward) this.e);
                return;
            case 7:
                x2.a(this.c, (MaxNativeAdListener) this.d, (String) this.b, (MaxError) this.e);
                return;
            case 8:
                x2.a(this.c, (MaxAdListener) this.d, (MaxAd) this.b, (MaxError) this.e);
                return;
            case 9:
                x2.a(this.c, (MaxNativeAdListener) this.d, (MaxNativeAdView) this.b, (MaxAd) this.e);
                return;
            default:
                x2.a(this.c, (MaxAdListener) this.d, (String) this.b, (MaxError) this.e);
                return;
        }
    }

    public /* synthetic */ ad(Context context, boolean z, rf3 rf3Var, zx7 zx7Var) {
        this.a = 2;
        this.d = context;
        this.c = z;
        this.b = rf3Var;
        this.e = zx7Var;
    }

    public /* synthetic */ ad(r rVar, q qVar, String str, boolean z) {
        this.a = 4;
        this.d = rVar;
        this.e = qVar;
        this.b = str;
        this.c = z;
    }

    public /* synthetic */ ad(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.a = i2;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = z;
    }

    public /* synthetic */ ad(boolean z, Object obj, Object obj2, Object obj3, int i2) {
        this.a = i2;
        this.c = z;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
    }
}
