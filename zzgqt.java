package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgqt implements zzgqp {
    private final zzgho zza;
    private final zzgho zzb;
    private final zzioz zzc;
    private final zzgsw zzd;
    private final ExecutorService zze;

    public zzgqt(zzgho zzghoVar, zzgho zzghoVar2, zzioz zziozVar, ExecutorService executorService, zzgsw zzgswVar) {
        this.zza = zzghoVar;
        this.zzb = zzghoVar2;
        this.zzc = zziozVar;
        this.zzd = zzgswVar;
        this.zze = executorService;
    }

    private final zu5 zzi(zzgil zzgilVar) {
        zu5 zu5VarZzb = this.zza.zzb(zzgilVar);
        this.zzd.zze(20303, zu5VarZzb);
        return zu5VarZzb;
    }

    private final zu5 zzj(byte[] bArr) {
        zu5 zu5VarZzb = this.zzb.zzb(bArr);
        this.zzd.zze(20305, zu5VarZzb);
        return zu5VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zza() {
        return zzheh.zza(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zzb() {
        zu5 zu5VarZza = this.zza.zza();
        this.zzd.zze(20302, zu5VarZza);
        return zu5VarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zzc(final zzgil zzgilVar, byte[] bArr, byte[] bArr2) {
        zu5 zu5VarZzb = ((zzgho) this.zzc.zzb()).zzb(bArr);
        this.zzd.zze(20307, zu5VarZzb);
        return (zzhdy) zzheh.zzj(zzhdy.zzw(zzheh.zzl(zu5VarZzb, zzj(bArr2))), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgqr
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzh(zzgilVar, (List) obj);
            }
        }, zzhey.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final zu5 zzd(final zzgil zzgilVar, byte[] bArr) {
        return (zzhdy) zzheh.zzj(zzhdy.zzw(zzj(bArr)), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgqq
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzg(zzgilVar, (Void) obj);
            }
        }, zzhey.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgqp
    public final zu5 zze() {
        zu5 zu5VarZza = this.zzb.zza();
        this.zzd.zze(20304, zu5VarZza);
        return zu5VarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzgqp
    public final zu5 zzf() {
        zu5 zu5VarZzd = zzheh.zzd(zzgqs.zza, this.zze);
        this.zzd.zze(20312, zu5VarZzd);
        return zu5VarZzd;
    }

    public final /* synthetic */ zu5 zzg(zzgil zzgilVar, Void r2) {
        return zzi(zzgilVar);
    }

    public final /* synthetic */ zu5 zzh(zzgil zzgilVar, List list) {
        return zzi(zzgilVar);
    }
}
