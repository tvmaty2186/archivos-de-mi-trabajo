package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcgd extends com.google.android.gms.ads.internal.util.zzb {
    final /* synthetic */ zzcgh zza;

    public zzcgd(zzcgh zzcghVar) {
        Objects.requireNonNull(zzcghVar);
        this.zza = zzcghVar;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        zzcgh zzcghVar = this.zza;
        zzbju zzbjuVar = new zzbju(zzcghVar.zzA(), zzcghVar.zzB().afmaVersion);
        synchronized (zzcghVar.zzz()) {
            try {
                com.google.android.gms.ads.internal.zzt.zzm();
                zzbjx.zza(zzcghVar.zzC(), zzbjuVar);
            } catch (IllegalArgumentException e) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Cannot config CSI reporter.", e);
            }
        }
    }
}
