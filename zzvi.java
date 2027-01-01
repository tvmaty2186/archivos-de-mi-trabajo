package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzvi extends zzacv implements zzaeg {
    private zzvi() {
        super(zzvj.zzb);
    }

    public final zzvi zza(zzvd zzvdVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzvj.zzj((zzvj) this.zza, zzvdVar);
        return this;
    }

    public final zzvi zzb(zzaby zzabyVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzvj) this.zza).zzg = zzabyVar;
        return this;
    }

    public final zzvi zzc(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzvj) this.zza).zze = 0;
        return this;
    }

    public /* synthetic */ zzvi(zzvh zzvhVar) {
        super(zzvj.zzb);
    }
}
