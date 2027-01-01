package com.google.ads.interactivemedia.v3.internal;

import defpackage.ij6;
import defpackage.zg0;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzza implements zzvq {
    private final zzaaz zza;
    private final boolean zzb;
    private final zzvj zzc;
    private final zzvb zzd;

    public zzza(Object obj, zzaaz zzaazVar, boolean z, Class cls) {
        zzvj zzvjVar = obj instanceof zzvj ? (zzvj) obj : null;
        this.zzc = zzvjVar;
        zzvb zzvbVar = obj instanceof zzvb ? (zzvb) obj : null;
        this.zzd = zzvbVar;
        if (zzvjVar != null || zzvbVar != null) {
            this.zza = zzaazVar;
            this.zzb = z;
        } else {
            Objects.requireNonNull(obj);
            String name = obj.getClass().getName();
            zg0.p(ij6.q(new StringBuilder(name.length() + 63), "Type adapter ", name, " must implement JsonSerializer or JsonDeserializer"));
            throw null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvq
    public final zzvp zza(zzux zzuxVar, zzaaz zzaazVar) {
        zzaaz zzaazVar2 = this.zza;
        if (zzaazVar2.equals(zzaazVar) || (this.zzb && zzaazVar2.zzb() == zzaazVar.zza())) {
            return new zzzb(this.zzc, this.zzd, zzuxVar, zzaazVar, this, true);
        }
        return null;
    }
}
