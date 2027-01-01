package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfqe {
    final /* synthetic */ zzfqn zza;
    private final Object zzb;
    private final List zzc;

    public /* synthetic */ zzfqe(zzfqn zzfqnVar, Object obj, List list, byte[] bArr) {
        Objects.requireNonNull(zzfqnVar);
        this.zza = zzfqnVar;
        this.zzb = obj;
        this.zzc = list;
    }

    public final zzfqm zza(Callable callable) {
        List list = this.zzc;
        zzhef zzhefVarZzp = zzheh.zzp(list);
        zu5 zu5VarZza = zzhefVarZzp.zza(zzfqd.zza, zzcgv.zzh);
        zzfqn zzfqnVar = this.zza;
        return new zzfqm(zzfqnVar, this.zzb, null, zu5VarZza, list, zzhefVarZzp.zza(callable, zzfqnVar.zze()), null);
    }
}
