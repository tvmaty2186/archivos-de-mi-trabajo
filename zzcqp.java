package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqp implements zzecg {
    private final zzcqc zza;
    private final zzcqs zzb;
    private Long zzc;
    private String zzd;

    public /* synthetic */ zzcqp(zzcqc zzcqcVar, zzcqs zzcqsVar, byte[] bArr) {
        this.zza = zzcqcVar;
        this.zzb = zzcqsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzecg
    public final zzech zza() {
        zzipn.zzc(this.zzc, Long.class);
        zzipn.zzc(this.zzd, String.class);
        return new zzcqq(this.zza, this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzecg
    public final /* bridge */ /* synthetic */ zzecg zzb(String str) {
        str.getClass();
        this.zzd = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzecg
    public final /* bridge */ /* synthetic */ zzecg zzc(long j) {
        this.zzc = Long.valueOf(j);
        return this;
    }
}
