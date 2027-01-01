package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqj implements zzcxu {
    private final zzcqc zza;
    private zzfjl zzb;
    private zzfip zzc;
    private zzdkc zzd;
    private zzddm zze;
    private zzest zzf;
    private zzcyq zzg;
    private zzeqx zzh;
    private zzcwn zzi;
    private zzdpi zzj;

    public /* synthetic */ zzcqj(zzcqc zzcqcVar, byte[] bArr) {
        this.zza = zzcqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu, com.google.android.gms.internal.ads.zzddj
    /* JADX INFO: renamed from: zza */
    public final zzcxv zzh() {
        zzipn.zzc(this.zzd, zzdkc.class);
        zzipn.zzc(this.zze, zzddm.class);
        zzipn.zzc(this.zzf, zzest.class);
        zzipn.zzc(this.zzg, zzcyq.class);
        if (this.zzh == null) {
            this.zzh = zzeqz.zza();
        }
        zzipn.zzc(this.zzi, zzcwn.class);
        zzipn.zzc(this.zzj, zzdpi.class);
        return new zzcqk(this.zza, this.zzi, this.zzj, new zzdae(), new zzfnp(), new zzdch(), new zzebl(), this.zzd, this.zze, this.zzh, this.zzf, this.zzg, null, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzcxu
    public final /* synthetic */ zzcxu zzb(@Nullable zzfip zzfipVar) {
        this.zzc = zzfipVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu
    public final /* synthetic */ zzcxu zzc(@Nullable zzfjl zzfjlVar) {
        this.zzb = zzfjlVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu
    public final /* bridge */ /* synthetic */ zzcxu zzd(zzdpi zzdpiVar) {
        this.zzj = zzdpiVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu
    public final /* bridge */ /* synthetic */ zzcxu zze(zzcwn zzcwnVar) {
        this.zzi = zzcwnVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu
    public final /* bridge */ /* synthetic */ zzcxu zzf(zzeqx zzeqxVar) {
        this.zzh = zzeqxVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu
    public final /* bridge */ /* synthetic */ zzcxu zzg(zzcyq zzcyqVar) {
        this.zzg = zzcyqVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu, com.google.android.gms.internal.ads.zzddj
    public final /* synthetic */ zzddj zzi(@Nullable zzfip zzfipVar) {
        this.zzc = zzfipVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu, com.google.android.gms.internal.ads.zzddj
    public final /* synthetic */ zzddj zzj(@Nullable zzfjl zzfjlVar) {
        this.zzb = zzfjlVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu
    public final /* bridge */ /* synthetic */ zzcxu zzk(zzest zzestVar) {
        this.zzf = zzestVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu
    public final /* bridge */ /* synthetic */ zzcxu zzl(zzddm zzddmVar) {
        this.zze = zzddmVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcxu
    public final /* bridge */ /* synthetic */ zzcxu zzm(zzdkc zzdkcVar) {
        this.zzd = zzdkcVar;
        return this;
    }
}
