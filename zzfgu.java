package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfgu implements zzhed {
    final /* synthetic */ zzevc zza;
    final /* synthetic */ zzfrt zzb;
    final /* synthetic */ zzfrj zzc;
    final /* synthetic */ zzfgv zzd;
    final /* synthetic */ zzfgy zze;

    public zzfgu(zzfgy zzfgyVar, zzevc zzevcVar, zzfrt zzfrtVar, zzfrj zzfrjVar, zzfgv zzfgvVar) {
        this.zza = zzevcVar;
        this.zzb = zzfrtVar;
        this.zzc = zzfrjVar;
        this.zzd = zzfgvVar;
        Objects.requireNonNull(zzfgyVar);
        this.zze = zzfgyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfrt zzfrtVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgY)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzb("App open ad failed to load", th);
        }
        zzfgy zzfgyVar = this.zze;
        zzcwa zzcwaVar = (zzcwa) zzfgyVar.zzj().zzd();
        final com.google.android.gms.ads.internal.client.zze zzeVarZzb = zzcwaVar == null ? zzfnl.zzb(th, null) : zzcwaVar.zza().zzg(th);
        synchronized (zzfgyVar) {
            try {
                zzfgyVar.zzl(null);
                if (zzcwaVar != null) {
                    zzcwaVar.zze().zzdK(zzeVarZzb);
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjI)).booleanValue()) {
                        zzfgyVar.zzh().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfgt
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zze.zzi().zzdK(zzeVarZzb);
                            }
                        });
                    }
                } else {
                    zzfgyVar.zzi().zzdK(zzeVarZzb);
                    ((zzcwa) zzfgyVar.zzg(this.zzd).zzh()).zza().zzd().zzo();
                }
                zzfng.zza(zzeVarZzb.zza, th, "AppOpenAdLoader.onFailure");
                this.zza.zza();
                if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zzb) == null) {
                    zzfrw zzfrwVarZzk = zzfgyVar.zzk();
                    zzfrj zzfrjVar = this.zzc;
                    zzfrjVar.zzh(zzeVarZzb);
                    zzfrjVar.zzj(th);
                    zzfrjVar.zzd(false);
                    zzfrwVarZzk.zzb(zzfrjVar.zzm());
                } else {
                    zzfrtVar.zzf(zzeVarZzb);
                    zzfrj zzfrjVar2 = this.zzc;
                    zzfrjVar2.zzj(th);
                    zzfrjVar2.zzd(false);
                    zzfrtVar.zza(zzfrjVar2);
                    zzfrtVar.zzh();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfrt zzfrtVar;
        zzfgy zzfgyVar = this.zze;
        zzcyy zzcyyVar = (zzcyy) obj;
        synchronized (zzfgyVar) {
            if (zzcyyVar != null) {
                try {
                    zzcyyVar.zzt();
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzfgyVar.zzl(null);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjI)).booleanValue()) {
                zzcyyVar.zzq().zzc(zzfgyVar.zzi());
            }
            this.zza.zzb(zzcyyVar);
            if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zzb) == null) {
                zzfrw zzfrwVarZzk = zzfgyVar.zzk();
                zzfrj zzfrjVar = this.zzc;
                zzfrjVar.zzg(zzcyyVar.zzr().zzb);
                zzfrjVar.zzi(zzcyyVar.zzn().zze());
                zzfrjVar.zzd(true);
                zzfrwVarZzk.zzb(zzfrjVar.zzm());
            } else {
                zzfrtVar.zze(zzcyyVar.zzr().zzb);
                zzfrtVar.zzg(zzcyyVar.zzn().zze());
                zzfrj zzfrjVar2 = this.zzc;
                zzfrjVar2.zzd(true);
                zzfrtVar.zza(zzfrjVar2);
                zzfrtVar.zzh();
            }
        }
    }
}
