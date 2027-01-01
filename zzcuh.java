package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcuh implements zzhed {
    final /* synthetic */ zzftx zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzv zzc;
    final /* synthetic */ zzcuo zzd;

    public zzcuh(zzcuo zzcuoVar, zzftx zzftxVar, String str, com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        this.zza = zzftxVar;
        this.zzb = str;
        this.zzc = zzvVar;
        Objects.requireNonNull(zzcuoVar);
        this.zzd = zzcuoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(final Throwable th) {
        final zzftx zzftxVar = this.zza;
        final String str = this.zzb;
        final com.google.android.gms.ads.internal.util.client.zzv zzvVar = this.zzc;
        this.zzd.zzj().submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcug
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmc)).booleanValue();
                Throwable th2 = th;
                zzcuh zzcuhVar = this.zza;
                if (zBooleanValue) {
                    zzcuo zzcuoVar = zzcuhVar.zzd;
                    zzcbe zzcbeVarZzc = zzcbc.zzc(zzcuoVar.zzi());
                    zzcuoVar.zzb = zzcbeVarZzc;
                    zzcbeVarZzc.zzh(th2, "AttributionReporting.registerSourceAndPingClickUrl");
                } else {
                    zzcuo zzcuoVar2 = zzcuhVar.zzd;
                    zzcbe zzcbeVarZza = zzcbc.zza(zzcuoVar2.zzi());
                    zzcuoVar2.zza = zzcbeVarZza;
                    zzcbeVarZza.zzh(th2, "AttributionReportingSampled.registerSourceAndPingClickUrl");
                }
                com.google.android.gms.ads.internal.util.client.zzv zzvVar2 = zzvVar;
                zzftxVar.zzb(str, zzvVar2, null, null);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        final zzftx zzftxVar = this.zza;
        final String str = (String) obj;
        final com.google.android.gms.ads.internal.util.client.zzv zzvVar = this.zzc;
        this.zzd.zzj().submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcuf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzftxVar.zzb(str, zzvVar, null, null);
            }
        });
    }
}
