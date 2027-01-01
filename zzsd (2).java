package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzsd extends zzacv implements zzaeg {
    private zzsd() {
        super(zzse.zzb);
    }

    public final zzsd zza(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzse) this.zza).zzf = i2;
        return this;
    }

    public final zzsd zzb(zzsh zzshVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzse.zzh((zzse) this.zza, zzshVar);
        return this;
    }

    public /* synthetic */ zzsd(zzsc zzscVar) {
        super(zzse.zzb);
    }
}
