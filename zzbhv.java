package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbhv implements zzbgl {
    final /* synthetic */ zzbhy zza;

    public zzbhv(zzbhy zzbhyVar) {
        Objects.requireNonNull(zzbhyVar);
        this.zza = zzbhyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbgl
    public final void zza(boolean z) {
        zzbhy zzbhyVar = this.zza;
        if (z) {
            zzbhyVar.zzf();
        } else {
            zzbhyVar.zzg();
        }
    }
}
