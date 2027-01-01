package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcrf implements zzdxb {
    private final zzcqc zza;
    private zzfjl zzb;
    private zzfip zzc;
    private zzdkc zzd;
    private zzddm zze;

    public /* synthetic */ zzcrf(zzcqc zzcqcVar, byte[] bArr) {
        this.zza = zzcqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdxb, com.google.android.gms.internal.ads.zzddj
    /* JADX INFO: renamed from: zza */
    public final zzdxc zzh() {
        zzipn.zzc(this.zzd, zzdkc.class);
        zzipn.zzc(this.zze, zzddm.class);
        return new zzcrg(this.zza, new zzdae(), new zzfnp(), new zzdch(), new zzebl(), this.zzd, this.zze, zzeqz.zza(), null, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzdxb
    public final /* synthetic */ zzdxb zzb(@Nullable zzfip zzfipVar) {
        this.zzc = zzfipVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdxb
    public final /* synthetic */ zzdxb zzc(@Nullable zzfjl zzfjlVar) {
        this.zzb = zzfjlVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdxb
    public final /* bridge */ /* synthetic */ zzdxb zzd(zzddm zzddmVar) {
        this.zze = zzddmVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdxb
    public final /* bridge */ /* synthetic */ zzdxb zze(zzdkc zzdkcVar) {
        this.zzd = zzdkcVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdxb, com.google.android.gms.internal.ads.zzddj
    public final /* synthetic */ zzddj zzi(@Nullable zzfip zzfipVar) {
        this.zzc = zzfipVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdxb, com.google.android.gms.internal.ads.zzddj
    public final /* synthetic */ zzddj zzj(@Nullable zzfjl zzfjlVar) {
        this.zzb = zzfjlVar;
        return this;
    }
}
