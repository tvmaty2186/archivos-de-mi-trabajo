package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.unity.UnityMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class usa implements MediationRewardedAd {
    public final MediationAdLoadCallback a;
    public final msa b;
    public final hsa c;
    public MediationRewardedAdCallback d;
    public String e;
    public String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rsa f4320h = new rsa(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ssa f4321i = new ssa(this);

    public usa(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, msa msaVar, hsa hsaVar) {
        this.g = mediationRewardedAdConfiguration.getWatermark();
        this.a = mediationAdLoadCallback;
        this.b = msaVar;
        this.c = hsaVar;
    }

    public final void a(MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
        Context context = mediationRewardedAdConfiguration.getContext();
        Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
        String string = serverParameters.getString(AndroidGetAdPlayerContext.KEY_GAME_ID);
        String string2 = serverParameters.getString("zoneId");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            this.b.a(context, string, new tsa(this, context, string, string2, mediationRewardedAdConfiguration.getBidResponse()));
        } else {
            AdError adError = new AdError(101, "Missing or invalid server parameters.", UnityMediationAdapter.ADAPTER_ERROR_DOMAIN);
            adError.toString();
            this.a.onFailure(adError);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public final void showAd(Context context) {
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String str = this.f;
        this.c.getClass();
        UnityAdsShowOptions unityAdsShowOptions = new UnityAdsShowOptions();
        unityAdsShowOptions.setObjectId(str);
        unityAdsShowOptions.set(MBridgeConstans.EXTRA_KEY_WM, this.g);
        UnityAds.show(activity, this.e, unityAdsShowOptions, this.f4321i);
    }
}
