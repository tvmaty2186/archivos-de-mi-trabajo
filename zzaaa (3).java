package com.google.ads.interactivemedia.v3.internal;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaaa implements zzvq {
    final /* synthetic */ Class zza;
    final /* synthetic */ Class zzb;
    final /* synthetic */ zzvp zzc;

    public zzaaa(Class cls, Class cls2, zzvp zzvpVar) {
        this.zza = cls;
        this.zzb = cls2;
        this.zzc = zzvpVar;
    }

    public final String toString() {
        zzvp zzvpVar = this.zzc;
        Class cls = this.zzb;
        String name = this.zza.getName();
        String name2 = cls.getName();
        String strValueOf = String.valueOf(zzvpVar);
        StringBuilder sb = new StringBuilder(js1.c(name.length(), 14, name2.length(), 9, strValueOf.length()) + 1);
        dv9.x(sb, "Factory[type=", name, Marker.ANY_NON_NULL_MARKER, name2);
        return ij6.q(sb, ",adapter=", strValueOf, "]");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvq
    public final zzvp zza(zzux zzuxVar, zzaaz zzaazVar) {
        Class clsZza = zzaazVar.zza();
        if (clsZza == this.zza || clsZza == this.zzb) {
            return this.zzc;
        }
        return null;
    }
}
