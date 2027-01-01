package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzxw implements zzvq {
    private final zzwn zza;

    public zzxw(zzwn zzwnVar) {
        this.zza = zzwnVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvq
    public final zzvp zza(zzux zzuxVar, zzaaz zzaazVar) {
        Type typeZzb = zzaazVar.zzb();
        Class clsZza = zzaazVar.zza();
        if (!Collection.class.isAssignableFrom(clsZza)) {
            return null;
        }
        Type typeZze = zzwt.zze(typeZzb, clsZza);
        return new zzxv(new zzzc(zzuxVar, zzuxVar.zzb(zzaaz.zzc(typeZze)), typeZze), this.zza.zzb(zzaazVar, false));
    }
}
