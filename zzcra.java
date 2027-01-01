package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcra implements zzeja {
    private final zzcqc zza;
    private final zzcqz zzb;
    private zzehh zzc;

    public /* synthetic */ zzcra(zzcqc zzcqcVar, zzcqz zzcqzVar, byte[] bArr) {
        this.zza = zzcqcVar;
        this.zzb = zzcqzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeja
    public final zzejb zza() {
        zzipn.zzc(this.zzc, zzehh.class);
        return new zzcrb(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzeja
    public final /* bridge */ /* synthetic */ zzeja zzb(zzehh zzehhVar) {
        this.zzc = zzehhVar;
        return this;
    }
}
