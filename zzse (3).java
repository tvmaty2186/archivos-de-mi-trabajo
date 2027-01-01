package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzse {
    private final zzv zza;

    @Nullable
    private zzhcn zzb = null;
    private zzbf zzc = zzbf.zza;

    @Nullable
    private zzxt zzd = null;

    public zzse(zzv zzvVar) {
        this.zza = zzvVar;
    }

    public final zzse zza(@Nullable zzhcn zzhcnVar) {
        this.zzb = zzhcnVar;
        return this;
    }

    public final zzse zzb(zzbf zzbfVar) {
        this.zzc = zzbfVar;
        return this;
    }

    public final zzse zzc(@Nullable zzxt zzxtVar) {
        this.zzd = zzxtVar;
        return this;
    }

    public final zzsf zzd() {
        zzxt zzxtVar;
        if (!this.zzc.zzg() && (zzxtVar = this.zzd) != null) {
            zzgvz.zza(this.zzc.zze(zzxtVar.zza) != -1);
        }
        return new zzsf(this, null);
    }

    public final /* synthetic */ zzv zze() {
        return this.zza;
    }

    public final /* synthetic */ zzhcn zzf() {
        return this.zzb;
    }

    public final /* synthetic */ zzbf zzg() {
        return this.zzc;
    }

    public final /* synthetic */ zzxt zzh() {
        return this.zzd;
    }
}
