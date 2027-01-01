package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzeuu implements zzevc {
    final /* synthetic */ zzeuv zza;

    public zzeuu(zzeuv zzeuvVar) {
        Objects.requireNonNull(zzeuvVar);
        this.zza = zzeuvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final void zza() {
        zzeuv zzeuvVar = this.zza;
        synchronized (zzeuvVar) {
            zzeuvVar.zzM(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzeuv zzeuvVar = this.zza;
        zzdnk zzdnkVar = (zzdnk) obj;
        synchronized (zzeuvVar) {
            zzeuvVar.zzM(zzdnkVar);
            zzeuvVar.zzL().zzj();
        }
    }
}
