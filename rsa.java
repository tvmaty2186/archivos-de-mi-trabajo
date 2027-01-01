package defpackage;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rsa implements IUnityAdsLoadListener {
    public final /* synthetic */ usa a;

    public rsa(usa usaVar) {
        this.a = usaVar;
    }

    @Override // com.unity3d.ads.IUnityAdsLoadListener
    public final void onUnityAdsAdLoaded(String str) {
        usa usaVar = this.a;
        usaVar.e = str;
        usaVar.d = (MediationRewardedAdCallback) usaVar.a.onSuccess(usaVar);
    }

    @Override // com.unity3d.ads.IUnityAdsLoadListener
    public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
        usa usaVar = this.a;
        usaVar.e = str;
        AdError adErrorB = gsa.b(unityAdsLoadError, str2);
        adErrorB.toString();
        usaVar.a.onFailure(adErrorB);
    }
}
