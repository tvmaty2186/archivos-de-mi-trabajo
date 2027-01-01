package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzvf extends zzacv implements zzaeg {
    private zzvf() {
        super(zzvg.zzb);
    }

    public final zzvf zza(zzaby zzabyVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzvg) this.zza).zzg = zzabyVar;
        return this;
    }

    public final zzvf zzb(zzvj zzvjVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzvg.zzi((zzvg) this.zza, zzvjVar);
        return this;
    }

    public final zzvf zzc(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzvg) this.zza).zze = 0;
        return this;
    }

    public /* synthetic */ zzvf(zzve zzveVar) {
        super(zzvg.zzb);
    }
}
