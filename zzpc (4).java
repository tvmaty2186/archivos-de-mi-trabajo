package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzpc implements zzvq {
    @Override // com.google.ads.interactivemedia.v3.internal.zzvq
    public final zzvp zza(zzux zzuxVar, zzaaz zzaazVar) {
        Class clsZza = zzaazVar.zza();
        zzpa zzpaVar = (zzpa) clsZza.getAnnotation(zzpa.class);
        if (zzpaVar == null || clsZza == zzpaVar.zza()) {
            return null;
        }
        return zzuxVar.zzb(zzaaz.zzd(zzpaVar.zza()));
    }
}
