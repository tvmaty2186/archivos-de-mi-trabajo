package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzajc {
    protected final zzaia zza;

    public zzajc(zzaia zzaiaVar) {
        this.zza = zzaiaVar;
    }

    public abstract boolean zza(zzey zzeyVar) throws zzat;

    public abstract boolean zzb(zzey zzeyVar, long j) throws zzat;

    public final boolean zzf(zzey zzeyVar, long j) throws zzat {
        return zza(zzeyVar) && zzb(zzeyVar, j);
    }
}
