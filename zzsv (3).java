package com.google.ads.interactivemedia.v3.internal;

import defpackage.j2b;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzsv extends zzsx {
    public zzsv(zu5 zu5Var, zzte zzteVar) {
        super(zu5Var, zzteVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsx
    public final /* synthetic */ void zze(Object obj) {
        zzk((zu5) obj);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsx
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Object obj2) throws Exception {
        zzte zzteVar = (zzte) obj;
        zu5 zu5VarZza = zzteVar.zza(obj2);
        if (zu5VarZza != null) {
            return zu5VarZza;
        }
        j2b.o(zzps.zzc("AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzteVar));
        return null;
    }
}
