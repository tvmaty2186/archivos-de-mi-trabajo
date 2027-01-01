package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzwd extends zzacv implements zzaeg {
    private zzwd() {
        super(zzwg.zzb);
    }

    public final zzwd zza(zzwf zzwfVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzwg.zze((zzwg) this.zza, zzwfVar);
        return this;
    }

    public final zzwd zzb(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzwg) this.zza).zze = i2;
        return this;
    }

    public /* synthetic */ zzwd(zzwc zzwcVar) {
        super(zzwg.zzb);
    }
}
