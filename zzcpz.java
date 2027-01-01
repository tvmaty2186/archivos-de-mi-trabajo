package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcpz implements zzdpm {
    private final zzcqc zza;
    private zzfjl zzb;
    private zzfip zzc;
    private zzdkc zzd;
    private zzddm zze;
    private zzdpi zzf;
    private zzcwn zzg;

    public /* synthetic */ zzcpz(zzcqc zzcqcVar, byte[] bArr) {
        this.zza = zzcqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdpm, com.google.android.gms.internal.ads.zzddj
    /* JADX INFO: renamed from: zza */
    public final zzdpn zzh() {
        zzipn.zzc(this.zzd, zzdkc.class);
        zzipn.zzc(this.zze, zzddm.class);
        zzipn.zzc(this.zzf, zzdpi.class);
        zzipn.zzc(this.zzg, zzcwn.class);
        return new zzcqa(this.zza, this.zzg, this.zzf, new zzdae(), new zzfnp(), new zzdch(), new zzebl(), this.zzd, this.zze, zzeqz.zza(), null, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzdpm
    public final /* synthetic */ zzdpm zzb(@Nullable zzfip zzfipVar) {
        this.zzc = zzfipVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdpm
    public final /* synthetic */ zzdpm zzc(@Nullable zzfjl zzfjlVar) {
        this.zzb = zzfjlVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdpm
    public final /* bridge */ /* synthetic */ zzdpm zzd(zzcwn zzcwnVar) {
        this.zzg = zzcwnVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdpm
    public final /* bridge */ /* synthetic */ zzdpm zze(zzdpi zzdpiVar) {
        this.zzf = zzdpiVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdpm
    public final /* bridge */ /* synthetic */ zzdpm zzf(zzddm zzddmVar) {
        this.zze = zzddmVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdpm
    public final /* bridge */ /* synthetic */ zzdpm zzg(zzdkc zzdkcVar) {
        this.zzd = zzdkcVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdpm, com.google.android.gms.internal.ads.zzddj
    public final /* synthetic */ zzddj zzi(@Nullable zzfip zzfipVar) {
        this.zzc = zzfipVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdpm, com.google.android.gms.internal.ads.zzddj
    public final /* synthetic */ zzddj zzj(@Nullable zzfjl zzfjlVar) {
        this.zzb = zzfjlVar;
        return this;
    }
}
