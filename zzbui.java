package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbui implements zzchc {
    final /* synthetic */ zzbux zza;
    final /* synthetic */ zzfrj zzb;
    final /* synthetic */ zzbuy zzc;

    public zzbui(zzbuy zzbuyVar, zzbux zzbuxVar, zzfrj zzfrjVar) {
        this.zza = zzbuxVar;
        this.zzb = zzfrjVar;
        Objects.requireNonNull(zzbuyVar);
        this.zzc = zzbuyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Trying to acquire lock");
        zzbuy zzbuyVar = this.zzc;
        synchronized (zzbuyVar.zzg()) {
            try {
                com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Lock acquired");
                zzbuyVar.zzl(1);
                com.google.android.gms.ads.internal.util.zze.zza("Failed loading new engine. Marking new engine destroyable.");
                this.zza.zzc();
                if (((Boolean) zzbll.zzd.zze()).booleanValue() && zzbuyVar.zzh() != null) {
                    zzfrw zzfrwVarZzh = zzbuyVar.zzh();
                    zzfrj zzfrjVar = this.zzb;
                    zzfrjVar.zzk("Failed loading new engine");
                    zzfrjVar.zzd(false);
                    zzfrwVarZzh.zzb(zzfrjVar.zzm());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Lock released");
    }
}
