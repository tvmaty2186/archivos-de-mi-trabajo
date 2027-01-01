package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqu implements zzdoq {
    private final zzcqc zza;
    private zzfjl zzb;
    private zzfip zzc;
    private zzdkc zzd;
    private zzddm zze;
    private zzest zzf;

    public /* synthetic */ zzcqu(zzcqc zzcqcVar, byte[] bArr) {
        this.zza = zzcqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdoq, com.google.android.gms.internal.ads.zzddj
    /* JADX INFO: renamed from: zza */
    public final zzdor zzh() {
        zzipn.zzc(this.zzd, zzdkc.class);
        zzipn.zzc(this.zze, zzddm.class);
        zzipn.zzc(this.zzf, zzest.class);
        return new zzcqv(this.zza, new zzdae(), new zzfnp(), new zzdch(), new zzebl(), this.zzd, this.zze, zzeqz.zza(), this.zzf, null, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzdoq
    public final /* synthetic */ zzdoq zzb(@Nullable zzfip zzfipVar) {
        this.zzc = zzfipVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdoq
    public final /* synthetic */ zzdoq zzc(@Nullable zzfjl zzfjlVar) {
        this.zzb = zzfjlVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdoq
    public final /* bridge */ /* synthetic */ zzdoq zzd(zzest zzestVar) {
        this.zzf = zzestVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdoq
    public final /* bridge */ /* synthetic */ zzdoq zze(zzddm zzddmVar) {
        this.zze = zzddmVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdoq
    public final /* bridge */ /* synthetic */ zzdoq zzf(zzdkc zzdkcVar) {
        this.zzd = zzdkcVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdoq, com.google.android.gms.internal.ads.zzddj
    public final /* synthetic */ zzddj zzi(@Nullable zzfip zzfipVar) {
        this.zzc = zzfipVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdoq, com.google.android.gms.internal.ads.zzddj
    public final /* synthetic */ zzddj zzj(@Nullable zzfjl zzfjlVar) {
        this.zzb = zzfjlVar;
        return this;
    }
}
