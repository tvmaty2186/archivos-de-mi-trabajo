package defpackage;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdConfiguration;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zj7 implements fk7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ MediationAdConfiguration d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zj7(Object obj, String str, MediationAdConfiguration mediationAdConfiguration, String str2, int i2) {
        this.a = i2;
        this.e = obj;
        this.b = str;
        this.d = mediationAdConfiguration;
        this.c = str2;
    }

    @Override // defpackage.fk7
    public final void a() {
        int i2 = this.a;
        String str = this.c;
        MediationAdConfiguration mediationAdConfiguration = this.d;
        String str2 = this.b;
        Object obj = this.e;
        switch (i2) {
            case 0:
                ak7 ak7Var = (ak7) obj;
                ak7Var.c.getClass();
                PAGAppOpenRequest pAGAppOpenRequest = new PAGAppOpenRequest();
                pAGAppOpenRequest.setAdString(str2);
                mq5.V(pAGAppOpenRequest, str2, (MediationAppOpenAdConfiguration) mediationAdConfiguration);
                pk7 pk7Var = ak7Var.b;
                yj7 yj7Var = new yj7(this);
                pk7Var.getClass();
                PAGAppOpenAd.loadAd(str, pAGAppOpenRequest, yj7Var);
                break;
            case 1:
                ik7 ik7Var = (ik7) obj;
                ik7Var.c.getClass();
                PAGInterstitialRequest pAGInterstitialRequest = new PAGInterstitialRequest();
                pAGInterstitialRequest.setAdString(str2);
                mq5.V(pAGInterstitialRequest, str2, (MediationInterstitialAdConfiguration) mediationAdConfiguration);
                pk7 pk7Var2 = ik7Var.b;
                hk7 hk7Var = new hk7(this);
                pk7Var2.getClass();
                PAGInterstitialAd.loadAd(str, pAGInterstitialRequest, hk7Var);
                break;
            case 2:
                mk7 mk7Var = (mk7) obj;
                mk7Var.d.getClass();
                PAGNativeRequest pAGNativeRequest = new PAGNativeRequest();
                pAGNativeRequest.setAdString(str2);
                mq5.V(pAGNativeRequest, str2, (MediationNativeAdConfiguration) mediationAdConfiguration);
                pk7 pk7Var3 = mk7Var.c;
                kk7 kk7Var = new kk7(this);
                pk7Var3.getClass();
                PAGNativeAd.loadAd(str, pAGNativeRequest, kk7Var);
                break;
            default:
                ok7 ok7Var = (ok7) obj;
                ok7Var.c.getClass();
                PAGRewardedRequest pAGRewardedRequest = new PAGRewardedRequest();
                pAGRewardedRequest.setAdString(str2);
                mq5.V(pAGRewardedRequest, str2, (MediationRewardedAdConfiguration) mediationAdConfiguration);
                pk7 pk7Var4 = ok7Var.b;
                nk7 nk7Var = new nk7(this);
                pk7Var4.getClass();
                PAGRewardedAd.loadAd(str, pAGRewardedRequest, nk7Var);
                break;
        }
    }

    @Override // defpackage.fk7
    public final void b(AdError adError) {
        int i2 = this.a;
        Object obj = this.e;
        switch (i2) {
            case 0:
                adError.toString();
                ((ak7) obj).a.onFailure(adError);
                break;
            case 1:
                adError.toString();
                ((ik7) obj).a.onFailure(adError);
                break;
            case 2:
                adError.toString();
                ((mk7) obj).a.onFailure(adError);
                break;
            default:
                adError.toString();
                ((ok7) obj).a.onFailure(adError);
                break;
        }
    }
}
