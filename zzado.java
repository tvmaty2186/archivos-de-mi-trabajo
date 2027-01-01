package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzado implements zzafh {
    final /* synthetic */ zzadu zza;

    public zzado(zzadu zzaduVar) {
        Objects.requireNonNull(zzaduVar);
        this.zza = zzaduVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafh
    public final void zza() {
        zznh zznhVarZzbe = this.zza.zzbe();
        if (zznhVarZzbe != null) {
            zznhVarZzbe.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafh
    public final void zzb() {
        zzadu zzaduVar = this.zza;
        if (zzaduVar.zzbs() != null) {
            zzaduVar.zzbr();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafh
    public final void zzc() {
        zzadu zzaduVar = this.zza;
        if (zzaduVar.zzbs() != null) {
            zzaduVar.zzaB(0, 1);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafh
    public final void zzd(zzbv zzbvVar) {
    }
}
