package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzevh implements zzhed {
    final /* synthetic */ zzevc zza;
    final /* synthetic */ zzfrt zzb;
    final /* synthetic */ zzfrj zzc;
    final /* synthetic */ zzdpn zzd;
    final /* synthetic */ zzevk zze;

    public zzevh(zzevk zzevkVar, zzevc zzevcVar, zzfrt zzfrtVar, zzfrj zzfrjVar, zzdpn zzdpnVar) {
        this.zza = zzevcVar;
        this.zzb = zzfrtVar;
        this.zzc = zzfrjVar;
        this.zzd = zzdpnVar;
        Objects.requireNonNull(zzevkVar);
        this.zze = zzevkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfrt zzfrtVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgY)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzb("Native ad failed to load", th);
        }
        zzdpn zzdpnVar = this.zzd;
        final com.google.android.gms.ads.internal.client.zze zzeVarZzg = zzdpnVar.zza().zzg(th);
        zzdpnVar.zzb().zzdK(zzeVarZzg);
        zzevk zzevkVar = this.zze;
        zzevkVar.zze().zzb().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzevf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zze.zzf().zze().zzdK(zzeVarZzg);
            }
        });
        zzfng.zza(zzeVarZzg.zza, th, "NativeAdLoader.onFailure");
        this.zza.zza();
        if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zzb) == null) {
            zzfrw zzfrwVarZzg = zzevkVar.zzg();
            zzfrj zzfrjVar = this.zzc;
            zzfrjVar.zzh(zzeVarZzg);
            zzfrjVar.zzj(th);
            zzfrjVar.zzd(false);
            zzfrwVarZzg.zzb(zzfrjVar.zzm());
            return;
        }
        zzfrtVar.zzf(zzeVarZzg);
        zzfrj zzfrjVar2 = this.zzc;
        zzfrjVar2.zzj(th);
        zzfrjVar2.zzd(false);
        zzfrtVar.zza(zzfrjVar2);
        zzfrtVar.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfrt zzfrtVar;
        zzevk zzevkVar = this.zze;
        zzcyy zzcyyVar = (zzcyy) obj;
        synchronized (zzevkVar) {
            if (zzcyyVar != null) {
                try {
                    zzcyyVar.zzt();
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzcyyVar.zzq().zza(zzevkVar.zzf().zzc());
            this.zza.zzb(zzcyyVar);
            zzevkVar.zze().zzb().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzevg
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zze.zzf().zzd().zzg();
                }
            });
            if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zzb) == null) {
                zzfrw zzfrwVarZzg = zzevkVar.zzg();
                zzfrj zzfrjVar = this.zzc;
                zzfrjVar.zzg(zzcyyVar.zzr().zzb);
                zzfrjVar.zzi(zzcyyVar.zzn().zze());
                zzfrjVar.zzd(true);
                zzfrwVarZzg.zzb(zzfrjVar.zzm());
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
