package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaih implements zzahr {
    final /* synthetic */ zzaij zza;
    private final long zzb;

    public zzaih(zzaij zzaijVar, long j) {
        Objects.requireNonNull(zzaijVar);
        this.zza = zzaijVar;
        this.zzb = j;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        zzaij zzaijVar = this.zza;
        zzahp zzahpVarZzg = zzaijVar.zzh()[0].zzg(j);
        for (int i2 = 1; i2 < zzaijVar.zzh().length; i2++) {
            zzahp zzahpVarZzg2 = zzaijVar.zzh()[i2].zzg(j);
            if (zzahpVarZzg2.zza.zzc < zzahpVarZzg.zza.zzc) {
                zzahpVarZzg = zzahpVarZzg2;
            }
        }
        return zzahpVarZzg;
    }
}
