package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzvy extends zzacv implements zzaeg {
    private zzvy() {
        super(zzwb.zzb);
    }

    public final zzvy zza(zzwa zzwaVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzwb.zzi((zzwb) this.zza, zzwaVar);
        return this;
    }

    public final zzvy zzb(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzwb) this.zza).zze = i2;
        return this;
    }

    public /* synthetic */ zzvy(zzvx zzvxVar) {
        super(zzwb.zzb);
    }
}
