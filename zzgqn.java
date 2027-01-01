package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgqn implements zzgqh {
    private final zzgof zza;
    private final ExecutorService zzb;
    private final zzgsw zzc;

    public zzgqn(zzgof zzgofVar, ExecutorService executorService, zzgsw zzgswVar) {
        this.zza = zzgofVar;
        this.zzb = executorService;
        this.zzc = zzgswVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zza() {
        return zzheh.zza(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zzb() {
        zu5 zu5VarZzd = zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgqm
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzf();
            }
        }, this.zzb);
        this.zzc.zze(15302, zu5VarZzd);
        return zu5VarZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zzc(final zzgil zzgilVar, final byte[] bArr, final byte[] bArr2) {
        zu5 zu5VarZzd = zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgql
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.zza.zzi(zzgilVar, bArr, bArr2);
                return null;
            }
        }, this.zzb);
        this.zzc.zze(15321, zu5VarZzd);
        return zu5VarZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zzd(final zzgil zzgilVar, final byte[] bArr) {
        zu5 zu5VarZzd = zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgqk
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.zza.zzh(zzgilVar, bArr);
                return null;
            }
        }, this.zzb);
        this.zzc.zze(15305, zu5VarZzd);
        return zu5VarZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqh
    public final zu5 zze() {
        zu5 zu5VarZzd = zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgqj
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzg();
            }
        }, this.zzb);
        this.zzc.zze(15314, zu5VarZzd);
        return zu5VarZzd;
    }

    public final /* synthetic */ zzgil zzf() {
        zzgil zzgilVarZzc = this.zza.zzc(1);
        return zzgilVarZzc == null ? zzgil.zzi() : zzgilVarZzc;
    }

    public final /* synthetic */ zzgbh zzg() {
        return this.zza.zzb(1);
    }

    public final /* synthetic */ Void zzh(zzgil zzgilVar, byte[] bArr) {
        this.zza.zza(zzgilVar, null, bArr);
        return null;
    }

    public final /* synthetic */ Void zzi(zzgil zzgilVar, byte[] bArr, byte[] bArr2) {
        this.zza.zza(zzgilVar, bArr, bArr2);
        return null;
    }
}
