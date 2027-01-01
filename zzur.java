package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzur extends zzacv implements zzaeg {
    private zzur() {
        super(zzus.zzb);
    }

    public final zzur zza(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzus) this.zza).zzf = i2;
        return this;
    }

    public final zzur zzb(zzuv zzuvVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzus.zzh((zzus) this.zza, zzuvVar);
        return this;
    }

    public /* synthetic */ zzur(zzuq zzuqVar) {
        super(zzus.zzb);
    }
}
