package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzecj {
    private final zzbru zza;

    public zzecj(zzbru zzbruVar) {
        this.zza = zzbruVar;
    }

    private final void zzs(zzeci zzeciVar) throws RemoteException {
        String strZza = zzeciVar.zza();
        String strConcat = "Dispatching AFMA event on publisher webview: ".concat(strZza);
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh(strConcat);
        this.zza.zza(strZza);
    }

    public final void zza() throws RemoteException {
        zzs(new zzeci("initialize", null));
    }

    public final void zzb(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("creation", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("nativeObjectCreated");
        zzs(zzeciVar);
    }

    public final void zzc(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("creation", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("nativeObjectNotCreated");
        zzs(zzeciVar);
    }

    public final void zzd(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onNativeAdObjectNotAvailable");
        zzs(zzeciVar);
    }

    public final void zze(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onAdLoaded");
        zzs(zzeciVar);
    }

    public final void zzf(long j, int i2) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onAdFailedToLoad");
        zzeciVar.zzd(Integer.valueOf(i2));
        zzs(zzeciVar);
    }

    public final void zzg(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onAdOpened");
        zzs(zzeciVar);
    }

    public final void zzh(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onAdClicked");
        this.zza.zza(zzeciVar.zza());
    }

    public final void zzi(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("interstitial", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onAdClosed");
        zzs(zzeciVar);
    }

    public final void zzj(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onNativeAdObjectNotAvailable");
        zzs(zzeciVar);
    }

    public final void zzk(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onRewardedAdLoaded");
        zzs(zzeciVar);
    }

    public final void zzl(long j, int i2) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onRewardedAdFailedToLoad");
        zzeciVar.zzd(Integer.valueOf(i2));
        zzs(zzeciVar);
    }

    public final void zzm(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onRewardedAdOpened");
        zzs(zzeciVar);
    }

    public final void zzn(long j, int i2) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onRewardedAdFailedToShow");
        zzeciVar.zzd(Integer.valueOf(i2));
        zzs(zzeciVar);
    }

    public final void zzo(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onRewardedAdClosed");
        zzs(zzeciVar);
    }

    public final void zzp(long j, zzcdj zzcdjVar) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onUserEarnedReward");
        zzeciVar.zze(zzcdjVar.zze());
        zzeciVar.zzf(Integer.valueOf(zzcdjVar.zzf()));
        zzs(zzeciVar);
    }

    public final void zzq(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onAdImpression");
        zzs(zzeciVar);
    }

    public final void zzr(long j) throws RemoteException {
        zzeci zzeciVar = new zzeci("rewarded", null);
        zzeciVar.zzb(Long.valueOf(j));
        zzeciVar.zzc("onAdClicked");
        zzs(zzeciVar);
    }
}
