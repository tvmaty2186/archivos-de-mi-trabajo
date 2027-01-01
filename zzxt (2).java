package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzxt {
    public final Object zza;
    public final int zzb;
    public final int zzc;
    public final long zzd;
    public final int zze;

    private zzxt(Object obj, int i2, int i3, long j, int i4) {
        this.zza = obj;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = j;
        this.zze = i4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzxt)) {
            return false;
        }
        zzxt zzxtVar = (zzxt) obj;
        return zzc(zzxtVar) && this.zze == zzxtVar.zze;
    }

    public final int hashCode() {
        return ((((((((this.zza.hashCode() + 527) * 31) + this.zzb) * 31) + this.zzc) * 31) + ((int) this.zzd)) * 31) + this.zze;
    }

    public final zzxt zza(Object obj) {
        return this.zza.equals(obj) ? this : new zzxt(obj, this.zzb, this.zzc, this.zzd, this.zze);
    }

    public final boolean zzb() {
        return this.zzb != -1;
    }

    public final boolean zzc(zzxt zzxtVar) {
        if (zzxtVar == null) {
            return false;
        }
        if (this == zzxtVar) {
            return true;
        }
        return this.zza.equals(zzxtVar.zza) && this.zzb == zzxtVar.zzb && this.zzc == zzxtVar.zzc && this.zzd == zzxtVar.zzd;
    }

    public zzxt(Object obj, int i2, int i3, long j) {
        this(obj, i2, i3, j, -1);
    }

    public zzxt(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public zzxt(Object obj, long j, int i2) {
        this(obj, -1, -1, j, i2);
    }
}
