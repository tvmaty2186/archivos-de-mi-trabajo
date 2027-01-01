package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcef extends zzcds {
    private final RewardedInterstitialAdLoadCallback zza;
    private final zzceg zzb;

    public zzcef(RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback, zzceg zzcegVar) {
        this.zza = rewardedInterstitialAdLoadCallback;
        this.zzb = zzcegVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zze() {
        zzceg zzcegVar;
        RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback = this.zza;
        if (rewardedInterstitialAdLoadCallback == null || (zzcegVar = this.zzb) == null) {
            return;
        }
        rewardedInterstitialAdLoadCallback.onAdLoaded(zzcegVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) {
        RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback = this.zza;
        if (rewardedInterstitialAdLoadCallback != null) {
            rewardedInterstitialAdLoadCallback.onAdFailedToLoad(zzeVar.zzb());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zzf(int i2) {
    }
}
