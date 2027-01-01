package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzkz implements zzkw {
    private static <E> zzkm<E> zzc(Object obj, long j) {
        return (zzkm) zzmz.zze(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzkw
    public final <E> void zza(Object obj, Object obj2, long j) {
        zzkm zzkmVarZzc = zzc(obj, j);
        zzkm zzkmVarZzc2 = zzc(obj2, j);
        int size = zzkmVarZzc.size();
        int size2 = zzkmVarZzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzkmVarZzc.zzc()) {
                zzkmVarZzc = zzkmVarZzc.zza(size2 + size);
            }
            zzkmVarZzc.addAll(zzkmVarZzc2);
        }
        if (size > 0) {
            zzkmVarZzc2 = zzkmVarZzc;
        }
        zzmz.zza(obj, j, zzkmVarZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzkw
    public final void zzb(Object obj, long j) {
        zzc(obj, j).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzkw
    public final <L> List<L> zza(Object obj, long j) {
        zzkm zzkmVarZzc = zzc(obj, j);
        if (zzkmVarZzc.zzc()) {
            return zzkmVarZzc;
        }
        int size = zzkmVarZzc.size();
        zzkm zzkmVarZza = zzkmVarZzc.zza(size == 0 ? 10 : size << 1);
        zzmz.zza(obj, j, zzkmVarZza);
        return zzkmVarZza;
    }
}
