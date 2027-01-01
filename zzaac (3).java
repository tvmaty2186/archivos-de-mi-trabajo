package com.google.ads.interactivemedia.v3.internal;

import defpackage.dv9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaac implements zzvq {
    final /* synthetic */ Class zza;
    final /* synthetic */ zzvp zzb;

    public zzaac(Class cls, zzvp zzvpVar) {
        this.zza = cls;
        this.zzb = zzvpVar;
    }

    public final String toString() {
        zzvp zzvpVar = this.zzb;
        String name = this.zza.getName();
        String strValueOf = String.valueOf(zzvpVar);
        StringBuilder sb = new StringBuilder(name.length() + 31 + strValueOf.length() + 1);
        dv9.x(sb, "Factory[typeHierarchy=", name, ",adapter=", strValueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvq
    public final zzvp zza(zzux zzuxVar, zzaaz zzaazVar) {
        Class cls = this.zza;
        Class<?> clsZza = zzaazVar.zza();
        if (cls.isAssignableFrom(clsZza)) {
            return new zzaab(this, this.zzb, clsZza);
        }
        return null;
    }
}
