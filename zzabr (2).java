package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzabr {

    @Nullable
    private zzabq zza;

    @Nullable
    private zzaca zzb;

    public void zzb(zzabq zzabqVar, zzaca zzacaVar) {
        zzgvz.zzh(this.zza == null);
        this.zza = zzabqVar;
        this.zzb = zzacaVar;
    }

    public void zzc(@Nullable zzbl zzblVar) {
        throw null;
    }

    public void zzd() {
        this.zza = null;
        this.zzb = null;
    }

    public boolean zzf() {
        throw null;
    }

    public void zzg(zzd zzdVar) {
        throw null;
    }

    @Nullable
    public zznj zzi() {
        throw null;
    }

    public abstract void zzs(@Nullable Object obj);

    public abstract zzabs zzt(zznk[] zznkVarArr, zzzx zzzxVar, zzxt zzxtVar, zzbf zzbfVar) throws zzjr;

    public final void zzu(@Nullable zzbl zzblVar) {
        zzabq zzabqVar = this.zza;
        if (zzabqVar != null) {
            zzabqVar.zzr(zzblVar);
        }
    }

    public final zzaca zzv() {
        zzaca zzacaVar = this.zzb;
        zzacaVar.getClass();
        return zzacaVar;
    }
}
