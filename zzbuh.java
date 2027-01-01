package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbuh implements zzche {
    final /* synthetic */ zzbux zza;
    final /* synthetic */ zzfrj zzb;
    final /* synthetic */ zzbuy zzc;

    public zzbuh(zzbuy zzbuyVar, zzbux zzbuxVar, zzfrj zzfrjVar) {
        this.zza = zzbuxVar;
        this.zzb = zzfrjVar;
        Objects.requireNonNull(zzbuyVar);
        this.zzc = zzbuyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzche
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Trying to acquire lock");
        zzbuy zzbuyVar = this.zzc;
        synchronized (zzbuyVar.zzg()) {
            try {
                com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Lock acquired");
                zzbuyVar.zzl(0);
                if (zzbuyVar.zzi() != null && this.zza != zzbuyVar.zzi()) {
                    com.google.android.gms.ads.internal.util.zze.zza("New JS engine is loaded, marking previous one as destroyable.");
                    zzbuyVar.zzi().zzc();
                }
                zzbuyVar.zzj(this.zza);
                if (((Boolean) zzbll.zzd.zze()).booleanValue() && zzbuyVar.zzh() != null) {
                    zzfrw zzfrwVarZzh = zzbuyVar.zzh();
                    zzfrj zzfrjVar = this.zzb;
                    zzfrjVar.zzd(true);
                    zzfrwVarZzh.zzb(zzfrjVar.zzm());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Lock released");
    }
}
