package com.google.ads.interactivemedia.v3.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzadk {
    public static final List zza(Object obj, long j) {
        zzada zzadaVar = (zzada) zzafe.zzn(obj, j);
        if (zzadaVar.zza()) {
            return zzadaVar;
        }
        int size = zzadaVar.size();
        zzada zzadaVarZzg = zzadaVar.zzg(size == 0 ? 10 : size + size);
        zzafe.zzo(obj, j, zzadaVarZzg);
        return zzadaVarZzg;
    }
}
