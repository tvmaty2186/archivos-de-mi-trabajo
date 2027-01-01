package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzadp implements zzafi {
    final /* synthetic */ zzvu zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzadu zzd;

    public zzadp(zzadu zzaduVar, zzvu zzvuVar, int i2, long j) {
        this.zza = zzvuVar;
        this.zzb = i2;
        this.zzc = j;
        Objects.requireNonNull(zzaduVar);
        this.zzd = zzaduVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafi
    public final void zza(long j) {
        this.zzd.zzaD(this.zza, this.zzb, this.zzc, j);
    }

    @Override // com.google.android.gms.internal.ads.zzafi
    public final void zzb() {
        this.zzd.zzaA(this.zza, this.zzb, this.zzc);
    }
}
