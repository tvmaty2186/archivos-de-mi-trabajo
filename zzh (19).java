package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzh {
    private int zza;
    private int zzb;
    private int zzc;

    @Nullable
    private byte[] zzd;
    private int zze;
    private int zzf;

    public /* synthetic */ zzh(zzi zziVar, byte[] bArr) {
        this.zza = zziVar.zzb;
        this.zzb = zziVar.zzc;
        this.zzc = zziVar.zzd;
        this.zzd = zziVar.zze;
        this.zze = zziVar.zzf;
        this.zzf = zziVar.zzg;
    }

    public final zzh zza(int i2) {
        this.zza = i2;
        return this;
    }

    public final zzh zzb(int i2) {
        this.zzb = i2;
        return this;
    }

    public final zzh zzc(int i2) {
        this.zzc = i2;
        return this;
    }

    public final zzh zzd(@Nullable byte[] bArr) {
        this.zzd = bArr;
        return this;
    }

    public final zzh zze(int i2) {
        this.zze = i2;
        return this;
    }

    public final zzh zzf(int i2) {
        this.zzf = i2;
        return this;
    }

    public final zzi zzg() {
        return new zzi(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
    }

    public zzh() {
        this.zza = -1;
        this.zzb = -1;
        this.zzc = -1;
        this.zze = -1;
        this.zzf = -1;
    }
}
