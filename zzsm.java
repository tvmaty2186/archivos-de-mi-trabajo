package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzsm extends zzacv implements zzaeg {
    private zzsm() {
        super(zzsn.zzb);
    }

    public final zzsm zza(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzsn) this.zza).zzf = i2;
        return this;
    }

    public final zzsm zzb(zzsq zzsqVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzsn.zzg((zzsn) this.zza, zzsqVar);
        return this;
    }

    public /* synthetic */ zzsm(zzsl zzslVar) {
        super(zzsn.zzb);
    }
}
