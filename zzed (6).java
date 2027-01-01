package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzed {
    public final Object zza;
    private zzr zzb = new zzr();
    private boolean zzc;
    private boolean zzd;

    public zzed(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzed.class != obj.getClass()) {
            return false;
        }
        return this.zza.equals(((zzed) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zza(int i2, zzeb zzebVar) {
        if (this.zzd) {
            return;
        }
        if (i2 != -1) {
            this.zzb.zza(i2);
        }
        this.zzc = true;
        zzebVar.zza(this.zza);
    }

    public final void zzb(zzec zzecVar) {
        if (this.zzd || !this.zzc) {
            return;
        }
        zzs zzsVarZzc = this.zzb.zzc();
        this.zzb = new zzr();
        this.zzc = false;
        zzecVar.zza(this.zza, zzsVarZzc);
    }

    public final /* synthetic */ void zzc(zzec zzecVar) {
        this.zzd = true;
        if (zzecVar == null || !this.zzc) {
            return;
        }
        this.zzc = false;
        zzecVar.zza(this.zza, this.zzb.zzc());
    }
}
