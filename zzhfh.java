package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhfh extends zzheo {
    final /* synthetic */ zzhfj zza;
    private final zzhdn zzb;

    public zzhfh(zzhfj zzhfjVar, zzhdn zzhdnVar) {
        Objects.requireNonNull(zzhfjVar);
        this.zza = zzhfjVar;
        this.zzb = zzhdnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzheo
    public final /* bridge */ /* synthetic */ Object zza() throws Exception {
        zzhdn zzhdnVar = this.zzb;
        zu5 zu5VarZza = zzhdnVar.zza();
        zzgvz.zzk(zu5VarZza, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzhdnVar);
        return zu5VarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzheo
    public final String zzc() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzheo
    public final boolean zzd() {
        return this.zza.isDone();
    }

    @Override // com.google.android.gms.internal.ads.zzheo
    public final /* synthetic */ void zzf(Object obj) {
        this.zza.zzk((zu5) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzheo
    public final void zzg(Throwable th) {
        this.zza.zzb(th);
    }
}
