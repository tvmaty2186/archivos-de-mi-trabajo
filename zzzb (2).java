package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzzb extends zzxg {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzzb(zzze zzzeVar, zzbf zzbfVar) {
        super(zzbfVar);
        Objects.requireNonNull(zzzeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxg, com.google.android.gms.internal.ads.zzbf
    public final zzbe zzb(int i2, zzbe zzbeVar, long j) {
        this.zzb.zzb(i2, zzbeVar, j);
        zzbeVar.zzk = true;
        return zzbeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxg, com.google.android.gms.internal.ads.zzbf
    public final zzbd zzd(int i2, zzbd zzbdVar, boolean z) {
        this.zzb.zzd(i2, zzbdVar, z);
        zzbdVar.zzf = true;
        return zzbdVar;
    }
}
