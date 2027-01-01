package defpackage;

import android.content.Context;
import com.google.ads.mediation.unity.UnityMediationBannerAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.metadata.MetaData;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qsa implements IUnityAdsInitializationListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ UnityBannerSize b;
    public final /* synthetic */ MediationBannerAdConfiguration c;
    public final /* synthetic */ String d;
    public final /* synthetic */ UnityMediationBannerAd e;

    public qsa(UnityMediationBannerAd unityMediationBannerAd, Context context, UnityBannerSize unityBannerSize, MediationBannerAdConfiguration mediationBannerAdConfiguration, String str) {
        this.e = unityMediationBannerAd;
        this.a = context;
        this.b = unityBannerSize;
        this.c = mediationBannerAdConfiguration;
        this.d = str;
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public final void onInitializationComplete() {
        RequestConfiguration requestConfiguration = MobileAds.getRequestConfiguration();
        Context context = this.a;
        gsa.d(requestConfiguration, new MetaData(context));
        UnityMediationBannerAd unityMediationBannerAd = this.e;
        if (unityMediationBannerAd.unityBannerViewWrapper == null) {
            ksa ksaVar = unityMediationBannerAd.unityBannerViewFactory;
            String str = unityMediationBannerAd.bannerPlacementId;
            ksaVar.getClass();
            unityMediationBannerAd.unityBannerViewWrapper = new lsa(new BannerView(context, str, this.b));
        }
        unityMediationBannerAd.unityBannerViewWrapper.a.setListener(unityMediationBannerAd);
        String string = UUID.randomUUID().toString();
        unityMediationBannerAd.unityAdsLoader.getClass();
        UnityAdsLoadOptions unityAdsLoadOptions = new UnityAdsLoadOptions();
        unityAdsLoadOptions.setObjectId(string);
        unityAdsLoadOptions.set(MBridgeConstans.EXTRA_KEY_WM, this.c.getWatermark());
        String str2 = this.d;
        if (str2 != null) {
            unityAdsLoadOptions.setAdMarkup(str2);
        }
        unityMediationBannerAd.unityBannerViewWrapper.a.load(unityAdsLoadOptions);
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public final void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        UnityMediationBannerAd unityMediationBannerAd = this.e;
        AdError adErrorA = gsa.a(unityAdsInitializationError, "Unity Ads initialization failed for game ID '" + unityMediationBannerAd.gameId + "' with error message: " + str);
        adErrorA.toString();
        unityMediationBannerAd.mediationBannerAdLoadCallback.onFailure(adErrorA);
    }
}
