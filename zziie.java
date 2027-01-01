package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziie {
    public static final boolean zza(Object obj) {
        return !((zziid) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zziid zziidVarZzc = (zziid) obj;
        zziid zziidVar = (zziid) obj2;
        if (!zziidVar.isEmpty()) {
            if (!zziidVarZzc.zze()) {
                zziidVarZzc = zziidVarZzc.zzc();
            }
            zziidVarZzc.zzb(zziidVar);
        }
        return zziidVarZzc;
    }
}
