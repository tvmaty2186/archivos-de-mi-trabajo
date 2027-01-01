package com.google.android.gms.internal.ads;

import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhdd extends zzhdf {
    public zzhdd(zu5 zu5Var, zzhdo zzhdoVar) {
        super(zu5Var, zzhdoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhdf
    public final /* synthetic */ void zze(Object obj) {
        zzk((zu5) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzhdf
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Object obj2) throws Exception {
        zzhdo zzhdoVar = (zzhdo) obj;
        zu5 zu5VarZza = zzhdoVar.zza(obj2);
        zzgvz.zzk(zu5VarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzhdoVar);
        return zu5VarZza;
    }
}
