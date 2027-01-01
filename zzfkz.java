package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfkz implements zzhed {
    final /* synthetic */ zzevc zza;
    final /* synthetic */ zzfrt zzb;
    final /* synthetic */ zzfrj zzc;
    final /* synthetic */ zzflc zzd;
    final /* synthetic */ zzfld zze;

    public zzfkz(zzfld zzfldVar, zzevc zzevcVar, zzfrt zzfrtVar, zzfrj zzfrjVar, zzflc zzflcVar) {
        this.zza = zzevcVar;
        this.zzb = zzfrtVar;
        this.zzc = zzfrjVar;
        this.zzd = zzflcVar;
        Objects.requireNonNull(zzfldVar);
        this.zze = zzfldVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfrt zzfrtVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgY)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzb("Rewarded ad failed to load", th);
        }
        zzfld zzfldVar = this.zze;
        zzdxc zzdxcVar = (zzdxc) zzfldVar.zzh().zzd();
        final com.google.android.gms.ads.internal.client.zze zzeVarZzb = zzdxcVar == null ? zzfnl.zzb(th, null) : zzdxcVar.zza().zzg(th);
        synchronized (zzfldVar) {
            try {
                if (zzdxcVar != null) {
                    zzdxcVar.zze().zzdK(zzeVarZzb);
                    zzfldVar.zzf().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfky
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zze.zzg().zzdK(zzeVarZzb);
                        }
                    });
                } else {
                    zzfldVar.zzg().zzdK(zzeVarZzb);
                    zzfldVar.zze(this.zzd).zzh().zza().zzd().zzo();
                }
                zzfng.zza(zzeVarZzb.zza, th, "RewardedAdLoader.onFailure");
                this.zza.zza();
                if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zzb) == null) {
                    zzfrw zzfrwVarZzi = zzfldVar.zzi();
                    zzfrj zzfrjVar = this.zzc;
                    zzfrjVar.zzh(zzeVarZzb);
                    zzfrjVar.zzj(th);
                    zzfrjVar.zzd(false);
                    zzfrwVarZzi.zzb(zzfrjVar.zzm());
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
        zzfld zzfldVar = this.zze;
        zzdwx zzdwxVar = (zzdwx) obj;
        synchronized (zzfldVar) {
            if (zzdwxVar != null) {
                try {
                    zzdwxVar.zzt();
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzdwxVar.zzq().zzd(zzfldVar.zzg());
            this.zza.zzb(zzdwxVar);
            Executor executorZzf = zzfldVar.zzf();
            final zzfku zzfkuVarZzg = zzfldVar.zzg();
            Objects.requireNonNull(zzfkuVarZzg);
            executorZzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfkx
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfkuVarZzg.zzg();
                }
            });
            zzfldVar.zzg().onAdMetadataChanged();
            if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zzb) == null) {
                zzfrw zzfrwVarZzi = zzfldVar.zzi();
                zzfrj zzfrjVar = this.zzc;
                zzfrjVar.zzg(zzdwxVar.zzr().zzb);
                zzfrjVar.zzi(zzdwxVar.zzn().zze());
                zzfrjVar.zzd(true);
                zzfrwVarZzi.zzb(zzfrjVar.zzm());
            } else {
                zzfrtVar.zze(zzdwxVar.zzr().zzb);
                zzfrtVar.zzg(zzdwxVar.zzn().zze());
                zzfrj zzfrjVar2 = this.zzc;
                zzfrjVar2.zzd(true);
                zzfrtVar.zza(zzfrjVar2);
                zzfrtVar.zzh();
            }
        }
    }
}
