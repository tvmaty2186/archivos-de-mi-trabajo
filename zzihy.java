package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzihy {
    public static final List zza(Object obj, long j) {
        zziho zzihoVar = (zziho) zzijr.zzl(obj, j);
        if (zzihoVar.zza()) {
            return zzihoVar;
        }
        int size = zzihoVar.size();
        zziho zzihoVarZzh = zzihoVar.zzh(size == 0 ? 10 : size + size);
        zzijr.zzm(obj, j, zzihoVarZzh);
        return zzihoVarZzh;
    }
}
