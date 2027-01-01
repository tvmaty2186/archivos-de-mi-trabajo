package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzlz {
    public zzna zza;
    public int zzb;
    public boolean zzc;
    public int zzd;
    private boolean zze;

    public zzlz(zzna zznaVar) {
        this.zza = zznaVar;
    }

    public final void zza(int i2) {
        this.zze = 1 == ((this.zze ? 1 : 0) | i2);
        this.zzb += i2;
    }

    public final void zzb(zzna zznaVar) {
        this.zze |= this.zza != zznaVar;
        this.zza = zznaVar;
    }

    public final void zzc(int i2) {
        if (this.zzc && this.zzd != 5) {
            zzgvz.zza(i2 == 5);
            return;
        }
        this.zze = true;
        this.zzc = true;
        this.zzd = i2;
    }

    public final /* synthetic */ boolean zzd() {
        return this.zze;
    }
}
