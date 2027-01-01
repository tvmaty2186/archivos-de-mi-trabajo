package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgrg implements zzgqp {
    private final ExecutorService zza;
    private final zzgsw zzb;

    public zzgrg(ExecutorService executorService, zzgsw zzgswVar) {
        this.zza = executorService;
        this.zzb = zzgswVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zza() {
        return zzheh.zza(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zzb() {
        zu5 zu5VarZzd = zzheh.zzd(zzgrf.zza, this.zza);
        this.zzb.zze(20311, zu5VarZzd);
        return zu5VarZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zzc(zzgil zzgilVar, byte[] bArr, byte[] bArr2) {
        return zzheh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zzd(zzgil zzgilVar, byte[] bArr) {
        return zzheh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzgqp
    public final zu5 zze() {
        return zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzgqp
    public final zu5 zzf() {
        zu5 zu5VarZzd = zzheh.zzd(zzgre.zza, this.zza);
        this.zzb.zze(20312, zu5VarZzd);
        return zu5VarZzd;
    }
}
