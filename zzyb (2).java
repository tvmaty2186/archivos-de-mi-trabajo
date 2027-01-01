package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzyb implements zzvq {
    @Override // com.google.ads.interactivemedia.v3.internal.zzvq
    public final zzvp zza(zzux zzuxVar, zzaaz zzaazVar) {
        Class clsZza = zzaazVar.zza();
        if (!Enum.class.isAssignableFrom(clsZza) || clsZza == Enum.class) {
            return null;
        }
        if (!clsZza.isEnum()) {
            clsZza = clsZza.getSuperclass();
        }
        return new zzyc(clsZza, null);
    }
}
