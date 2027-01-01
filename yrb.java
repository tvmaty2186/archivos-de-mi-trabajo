package defpackage;

import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.g3;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.sdk.AppLovinAd;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import com.mbridge.msdk.config.component.info.provider.subprovider.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.load.c;
import com.vungle.ads.internal.load.i;
import com.vungle.ads.internal.session.b;
import io.adjoe.utils.widget.WidgetExtensionsKt;
import io.bidmachine.ads.networks.gam_dynamic.f;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class yrb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yrb(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iqb iqbVar;
        j45 j45Var;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                WidgetExtensionsKt.a((Function1) obj2, (View) obj);
                break;
            case 1:
                ((a) obj2).b((com.mbridge.msdk.config.component.info.provider.listener.a) obj);
                break;
            case 2:
                ((com.applovin.impl.adview.a) obj2).b((MotionEvent) obj);
                break;
            case 3:
                ((com.applovin.impl.adview.a) obj2).b((WebView) obj);
                break;
            case 4:
                syb sybVar = (syb) obj2;
                wwa wwaVar = (wwa) obj;
                q3c q3cVar = sybVar.g;
                try {
                    sybVar.E();
                    sybVar.B = wwaVar;
                    q3cVar.c(sybVar);
                } catch (Throwable th) {
                    mq5.h(th);
                    q3cVar.b(sybVar, new eb3(th));
                    return;
                }
                break;
            case 5:
                ((com.applovin.impl.adview.a) obj2).a((AppLovinAd) obj);
                break;
            case 6:
                cv6 cv6Var = (cv6) obj2;
                LoadAdError loadAdError = (LoadAdError) obj;
                ((f) cv6Var.c).a((kyb) cv6Var.b, new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage()));
                break;
            case 7:
                cv6 cv6Var2 = (cv6) obj2;
                LoadAdError loadAdError2 = (LoadAdError) obj;
                ((f) cv6Var2.c).a((lyb) cv6Var2.b, new eb0(eb0.p, loadAdError2.getCode(), loadAdError2.getMessage()));
                break;
            case 8:
                uyb uybVar = (uyb) obj2;
                Uri uri = (Uri) obj;
                uri.getClass();
                try {
                    vyb vybVar = uybVar.y;
                    if (vybVar != null) {
                        try {
                            vybVar.k(uri);
                            vybVar.j = uri;
                            Unit unit = Unit.a;
                            break;
                        } catch (Throwable unused) {
                        }
                        try {
                            vybVar.s();
                        } catch (Exception e) {
                            eb3 eb3Var = new eb3(e);
                            if (vybVar.f.get() || (iqbVar = vybVar.f4429h) == null) {
                                return;
                            }
                            ((uyb) iqbVar.b).E(eb3Var);
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    mq5.h(th2);
                    uybVar.E(new eb3(th2));
                    return;
                }
                break;
            case 9:
                cv6 cv6Var3 = (cv6) obj2;
                LoadAdError loadAdError3 = (LoadAdError) obj;
                ((f) cv6Var3.c).a((jyb) cv6Var3.b, new eb0(eb0.p, loadAdError3.getCode(), loadAdError3.getMessage()));
                break;
            case 10:
                ((zxb) obj2).a.h(h3c.b((AdValue) obj));
                break;
            case 11:
                ((ayb) obj2).a.h(i3c.b((AdValue) obj));
                break;
            case 12:
                ((cyb) obj2).a.h(g3c.b((AdValue) obj));
                break;
            case 13:
                b.a((File) obj2, (String) obj);
                break;
            case 14:
                ((com.applovin.impl.sdk.nativeAd.b) obj2).b((AppLovinNativeAdImpl) obj);
                break;
            case 15:
                ((com.applovin.impl.mediation.b) obj2).c((g3) obj);
                break;
            case 16:
                ((io.adjoe.protection.core.f) obj2).a(obj);
                break;
            case 17:
                ((io.adjoe.protection.core.f) obj2).onFailure((Exception) obj);
                break;
            case 18:
                c.a((i) obj2, (com.vungle.ads.internal.model.b) obj);
                break;
            case 19:
                ((com.applovin.impl.mediation.c) obj2).a((g3) obj);
                break;
            case 20:
                com.vungle.ads.internal.platform.c.a((com.vungle.ads.internal.platform.c) obj2, (ap1) obj);
                break;
            case 21:
                w1c w1cVar = (w1c) obj2;
                LoadAdError loadAdError4 = (LoadAdError) obj;
                ((f) w1cVar.b).a((n2c) w1cVar.c, new eb0(eb0.p, loadAdError4.getCode(), loadAdError4.getMessage()));
                break;
            case 22:
                w1c w1cVar2 = (w1c) obj2;
                AdManagerInterstitialAd adManagerInterstitialAd = (AdManagerInterstitialAd) obj;
                o2c o2cVar = (o2c) w1cVar2.c;
                j45Var = adManagerInterstitialAd != null ? new j45(i3c.c(adManagerInterstitialAd, new String[]{"zzc", "zza", "a", "a", CampaignEx.JSON_KEY_AD_K, "ae"}), adManagerInterstitialAd.getResponseInfo().toString()) : null;
                o2cVar.e(j45Var);
                ((f) w1cVar2.b).b(o2cVar, j45Var);
                break;
            case 23:
                w1c w1cVar3 = (w1c) obj2;
                AdManagerInterstitialAd adManagerInterstitialAd2 = (AdManagerInterstitialAd) obj;
                m2c m2cVar = (m2c) w1cVar3.c;
                j45Var = adManagerInterstitialAd2 != null ? new j45(g3c.c(adManagerInterstitialAd2, new String[]{"zzc", "zza", "a", "a", CampaignEx.JSON_KEY_AD_K, "ae"}), adManagerInterstitialAd2.getResponseInfo().toString()) : null;
                m2cVar.e(j45Var);
                ((f) w1cVar3.b).b(m2cVar, j45Var);
                break;
            case 24:
                w1c w1cVar4 = (w1c) obj2;
                AdManagerInterstitialAd adManagerInterstitialAd3 = (AdManagerInterstitialAd) obj;
                n2c n2cVar = (n2c) w1cVar4.c;
                j45Var = adManagerInterstitialAd3 != null ? new j45(h3c.c(adManagerInterstitialAd3, new String[]{"zzc", "zza", "a", "a", CampaignEx.JSON_KEY_AD_K, "ae"}), adManagerInterstitialAd3.getResponseInfo().toString()) : null;
                n2cVar.e(j45Var);
                ((f) w1cVar4.b).b(n2cVar, j45Var);
                break;
            case 25:
                w1c w1cVar5 = (w1c) obj2;
                LoadAdError loadAdError5 = (LoadAdError) obj;
                ((f) w1cVar5.b).a((o2c) w1cVar5.c, new eb0(eb0.p, loadAdError5.getCode(), loadAdError5.getMessage()));
                break;
            case 26:
                w1c w1cVar6 = (w1c) obj2;
                LoadAdError loadAdError6 = (LoadAdError) obj;
                ((f) w1cVar6.b).a((m2c) w1cVar6.c, new eb0(eb0.p, loadAdError6.getCode(), loadAdError6.getMessage()));
                break;
            case 27:
                ((x1c) obj2).a.h(h3c.b((AdValue) obj));
                break;
            case 28:
                ((y1c) obj2).a.h(i3c.b((AdValue) obj));
                break;
            default:
                ((z1c) obj2).a.h(g3c.b((AdValue) obj));
                break;
        }
    }
}
