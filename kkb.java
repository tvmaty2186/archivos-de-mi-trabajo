package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdConfiguration;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.vungle.ads.AdConfig;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleBannerView;
import com.vungle.ads.VungleMediationLogger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kkb implements okb {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public kkb(mkb mkbVar, Context context, String str, VungleAdSize vungleAdSize, MediationBannerAdConfiguration mediationBannerAdConfiguration) {
        this.a = 1;
        this.f = mkbVar;
        this.b = context;
        this.c = str;
        this.d = vungleAdSize;
        this.e = mediationBannerAdConfiguration;
    }

    @Override // defpackage.okb
    public final void a() {
        int i2 = this.a;
        String str = this.c;
        Context context = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.f;
        switch (i2) {
            case 0:
                MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration = (MediationAppOpenAdConfiguration) obj3;
                lkb lkbVar = (lkb) obj2;
                nkb nkbVar = lkbVar.b;
                nkbVar.getClass();
                AdConfig adConfig = new AdConfig();
                Bundle bundle = (Bundle) obj;
                if (bundle.containsKey("adOrientation")) {
                    adConfig.setAdOrientation(bundle.getInt("adOrientation", 2));
                }
                if (bundle.containsKey("back_button_immediately_enabled")) {
                    adConfig.setBackButtonImmediatelyEnabled(bundle.getBoolean("back_button_immediately_enabled", false));
                }
                lkbVar.b(adConfig, mediationAppOpenAdConfiguration);
                str.getClass();
                nkbVar.getClass();
                context.getClass();
                InterstitialAd interstitialAd = new InterstitialAd(context, str, adConfig);
                lkbVar.c = interstitialAd;
                interstitialAd.setAdListener(lkbVar);
                InterstitialAd interstitialAd2 = lkbVar.c;
                if (interstitialAd2 != null) {
                    interstitialAd2.setAdapterAdFormat("VungleAppOpenAd");
                }
                InterstitialAd interstitialAd3 = lkbVar.c;
                if (interstitialAd3 != null) {
                    interstitialAd3.load(lkbVar.a(mediationAppOpenAdConfiguration));
                }
                break;
            case 1:
                mkb mkbVar = (mkb) obj3;
                VungleAdSize vungleAdSize = (VungleAdSize) obj2;
                MediationBannerAdConfiguration mediationBannerAdConfiguration = (MediationBannerAdConfiguration) obj;
                mkbVar.d.getClass();
                context.getClass();
                str.getClass();
                vungleAdSize.getClass();
                VungleBannerView vungleBannerView = new VungleBannerView(context, str, vungleAdSize);
                mkbVar.c = vungleBannerView;
                vungleBannerView.setAdListener(mkbVar);
                mkbVar.c.setAdapterAdFormat("VungleBannerAd");
                AdSize adSize = mediationBannerAdConfiguration.getAdSize();
                VungleBannerView vungleBannerView2 = mkbVar.c;
                vungleBannerView2.getClass();
                adSize.getClass();
                if (!VungleAds.INSTANCE.isInline(str)) {
                    int width = adSize.getWidth();
                    AdSize adSize2 = AdSize.BANNER;
                    if (width != adSize2.getWidth() || adSize.getHeight() != adSize2.getHeight()) {
                        int width2 = adSize.getWidth();
                        AdSize adSize3 = AdSize.MEDIUM_RECTANGLE;
                        if (width2 != adSize3.getWidth() || adSize.getHeight() != adSize3.getHeight()) {
                            int width3 = adSize.getWidth();
                            AdSize adSize4 = AdSize.LEADERBOARD;
                            if (width3 != adSize4.getWidth() || adSize.getHeight() != adSize4.getHeight()) {
                                vungleBannerView2.setAdapterAdFormat("VungleBannerAd-custom");
                                VungleMediationLogger.logError(vungleBannerView2, "CustomBannerSizeMismatch:w-" + adSize.getWidth() + "|h-" + adSize.getHeight());
                                Log.e(VungleMediationAdapter.TAG, "Please use a Liftoff inline placement ID in order to use custom size banner: placementId=" + str + " adSize=" + adSize);
                            }
                        }
                    }
                }
                mkbVar.a(mkbVar.c, mediationBannerAdConfiguration);
                break;
            default:
                MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration = (MediationInterstitialAdConfiguration) obj3;
                qkb qkbVar = (qkb) obj2;
                nkb nkbVar2 = qkbVar.b;
                nkbVar2.getClass();
                AdConfig adConfig2 = new AdConfig();
                Bundle bundle2 = (Bundle) obj;
                if (bundle2.containsKey("adOrientation")) {
                    adConfig2.setAdOrientation(bundle2.getInt("adOrientation", 2));
                }
                qkbVar.b(adConfig2, mediationInterstitialAdConfiguration);
                nkbVar2.getClass();
                context.getClass();
                str.getClass();
                InterstitialAd interstitialAd4 = new InterstitialAd(context, str, adConfig2);
                qkbVar.c = interstitialAd4;
                interstitialAd4.setAdListener(qkbVar);
                interstitialAd4.setAdapterAdFormat("VungleInterstitialAd");
                String strA = qkbVar.a(mediationInterstitialAdConfiguration);
                if (strA == null) {
                    interstitialAd4.load();
                } else {
                    interstitialAd4.load(strA);
                }
                break;
        }
    }

    @Override // defpackage.okb
    public final void b(AdError adError) {
        int i2 = this.a;
        Object obj = this.d;
        switch (i2) {
            case 0:
                adError.getClass();
                adError.toString();
                ((lkb) obj).a.onFailure(adError);
                break;
            case 1:
                adError.toString();
                ((mkb) this.f).a.onFailure(adError);
                break;
            default:
                adError.getClass();
                adError.toString();
                ((qkb) obj).a.onFailure(adError);
                break;
        }
    }

    public /* synthetic */ kkb(InterstitialAdListener interstitialAdListener, Bundle bundle, MediationAdConfiguration mediationAdConfiguration, Context context, String str, int i2) {
        this.a = i2;
        this.d = interstitialAdListener;
        this.e = bundle;
        this.f = mediationAdConfiguration;
        this.b = context;
        this.c = str;
    }
}
