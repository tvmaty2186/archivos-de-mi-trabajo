package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbuw implements zzche {
    final /* synthetic */ zzbux zza;

    public zzbuw(zzbux zzbuxVar) {
        Objects.requireNonNull(zzbuxVar);
        this.zza = zzbuxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzche
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        final zzbtt zzbttVar = (zzbtt) obj;
        zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbuv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                com.google.android.gms.ads.internal.util.zze.zza("maybeDestroy > Destroying engine.");
                zzbtt zzbttVar2 = zzbttVar;
                zzbttVar2.zzn("/result", zzbqr.zzo);
                zzbttVar2.zzj();
            }
        });
    }
}
