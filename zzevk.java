package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzevk implements zzevd {
    private final zzfmi zza;
    private final zzcoo zzb;
    private final Context zzc;
    private final zzeva zzd;
    private final zzfrw zze;

    @Nullable
    private zzczn zzf;

    public zzevk(zzcoo zzcooVar, Context context, zzeva zzevaVar, zzfmi zzfmiVar) {
        this.zzb = zzcooVar;
        this.zzc = context;
        this.zzd = zzevaVar;
        this.zza = zzfmiVar;
        this.zze = zzcooVar.zzx();
        zzfmiVar.zzt(zzevaVar.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zza(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzevb zzevbVar, zzevc zzevcVar) throws RemoteException {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdq)).booleanValue()) {
            com.google.android.gms.ads.internal.client.zzay.zzc();
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        Context context = this.zzc;
        if (com.google.android.gms.ads.internal.util.zzs.zzK(context) && zzmVar.zzs == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to load the ad because app ID is missing.");
            this.zzb.zzb().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzevj
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzc();
                }
            });
            return false;
        }
        if (str == null) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Ad unit ID should not be null for NativeAdLoader.");
            this.zzb.zzb().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzevi
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzd();
                }
            });
            return false;
        }
        boolean z = zzmVar.zzf;
        zzfng.zzb(context, z);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue() && z) {
            this.zzb.zzw().zzc(true);
        }
        int i4 = ((zzeve) zzevbVar).zza;
        long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
        String strZza = zzeaf.PUBLIC_API_CALL.zza();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        Bundle bundleZza = zzeah.zza(new Pair(strZza, lValueOf), new Pair(zzeaf.DYNAMITE_ENTER.zza(), lValueOf));
        zzfmi zzfmiVar = this.zza;
        zzfmiVar.zza(zzmVar);
        zzfmiVar.zzv(bundleZza);
        zzfmiVar.zzl(i4);
        zzfmj zzfmjVarZzB = zzfmiVar.zzB();
        zzfrj zzfrjVarZzo = zzfrj.zzo(context, zzfrs.zzg(zzfmjVarZzB), 8, zzmVar);
        com.google.android.gms.ads.internal.client.zzcl zzclVar = zzfmjVarZzB.zzo;
        if (zzclVar != null) {
            this.zzd.zzc().zzo(zzclVar);
        }
        zzcoo zzcooVar = this.zzb;
        zzdpm zzdpmVarZzo = zzcooVar.zzo();
        zzddl zzddlVar = new zzddl();
        zzddlVar.zza(context);
        zzddlVar.zzb(zzfmjVarZzB);
        zzdpmVarZzo.zzf(zzddlVar.zze());
        zzdkb zzdkbVar = new zzdkb();
        zzeva zzevaVar = this.zzd;
        zzdkbVar.zze(zzevaVar.zzc(), zzcooVar.zzb());
        zzdpmVarZzo.zzg(zzdkbVar.zzn());
        zzdpmVarZzo.zze(zzevaVar.zzb());
        zzfrt zzfrtVarZzc = null;
        zzdpmVarZzo.zzd(new zzcwn(null));
        zzdpn zzdpnVarZzh = zzdpmVarZzo.zzh();
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzfrtVarZzc = zzdpnVarZzh.zzc();
            zzfrtVarZzc.zzi(8);
            zzfrtVarZzc.zzc(zzmVar.zzp);
            zzfrtVarZzc.zzd(zzmVar.zzm);
        }
        zzfrt zzfrtVar = zzfrtVarZzc;
        zzcooVar.zzv().zza(1);
        zzher zzherVarZzc = zzfpl.zzc();
        ScheduledExecutorService scheduledExecutorServiceZzc = zzcooVar.zzc();
        zzdac zzdacVarZza = zzdpnVarZzh.zza();
        zzczn zzcznVar = new zzczn(zzherVarZzc, scheduledExecutorServiceZzc, zzdacVarZza.zzc(zzdacVarZza.zzb()));
        this.zzf = zzcznVar;
        zzcznVar.zza(new zzevh(this, zzevcVar, zzfrtVar, zzfrjVarZzo, zzdpnVarZzh));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zzb() {
        zzczn zzcznVar = this.zzf;
        return zzcznVar != null && zzcznVar.zzb();
    }

    public final /* synthetic */ void zzc() {
        this.zzd.zze().zzdK(zzfnl.zzd(4, null, null));
    }

    public final /* synthetic */ void zzd() {
        this.zzd.zze().zzdK(zzfnl.zzd(6, null, null));
    }

    public final /* synthetic */ zzcoo zze() {
        return this.zzb;
    }

    public final /* synthetic */ zzeva zzf() {
        return this.zzd;
    }

    public final /* synthetic */ zzfrw zzg() {
        return this.zze;
    }
}
