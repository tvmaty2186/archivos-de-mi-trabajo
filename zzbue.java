package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbue implements zzbqs {
    final /* synthetic */ zzbtt zza;
    final /* synthetic */ com.google.android.gms.ads.internal.util.zzbv zzb;
    final /* synthetic */ zzbuy zzc;

    public zzbue(zzbuy zzbuyVar, zzbbo zzbboVar, zzbtt zzbttVar, com.google.android.gms.ads.internal.util.zzbv zzbvVar) {
        this.zza = zzbttVar;
        this.zzb = zzbvVar;
        Objects.requireNonNull(zzbuyVar);
        this.zzc = zzbuyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /requestReload handler: Trying to acquire lock");
        zzbuy zzbuyVar = this.zzc;
        synchronized (zzbuyVar.zzg()) {
            try {
                com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /requestReload handler: Lock acquired");
                com.google.android.gms.ads.internal.util.client.zzo.zzh("JS Engine is requesting an update");
                if (zzbuyVar.zzk() == 0) {
                    com.google.android.gms.ads.internal.util.client.zzo.zzh("Starting reload.");
                    zzbuyVar.zzl(2);
                    zzbuyVar.zza(null);
                }
                this.zza.zzn("/requestReload", (zzbqs) this.zzb.zza());
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /requestReload handler: Lock released");
    }
}
