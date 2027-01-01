package com.google.android.gms.internal.pal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzadr extends zzadt {
    public /* synthetic */ zzadr(zzadq zzadqVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.pal.zzadt
    public final List zza(Object obj, long j) {
        zzadf zzadfVar = (zzadf) zzafs.zzf(obj, j);
        if (zzadfVar.zzc()) {
            return zzadfVar;
        }
        int size = zzadfVar.size();
        zzadf zzadfVarZzd = zzadfVar.zzd(size == 0 ? 10 : size + size);
        zzafs.zzs(obj, j, zzadfVarZzd);
        return zzadfVarZzd;
    }

    @Override // com.google.android.gms.internal.pal.zzadt
    public final void zzb(Object obj, long j) {
        ((zzadf) zzafs.zzf(obj, j)).zzb();
    }

    @Override // com.google.android.gms.internal.pal.zzadt
    public final void zzc(Object obj, Object obj2, long j) {
        zzadf zzadfVarZzd = (zzadf) zzafs.zzf(obj, j);
        zzadf zzadfVar = (zzadf) zzafs.zzf(obj2, j);
        int size = zzadfVarZzd.size();
        int size2 = zzadfVar.size();
        if (size > 0 && size2 > 0) {
            if (!zzadfVarZzd.zzc()) {
                zzadfVarZzd = zzadfVarZzd.zzd(size2 + size);
            }
            zzadfVarZzd.addAll(zzadfVar);
        }
        if (size > 0) {
            zzadfVar = zzadfVarZzd;
        }
        zzafs.zzs(obj, j, zzadfVar);
    }

    private zzadr() {
        super(null);
    }
}
