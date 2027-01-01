package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzsa extends zzacv implements zzaeg {
    private zzsa() {
        super(zzsb.zzb);
    }

    public final zzsa zza(zzaby zzabyVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzsb) this.zza).zzg = zzabyVar;
        return this;
    }

    public final zzsa zzb(zzsh zzshVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzsb.zzj((zzsb) this.zza, zzshVar);
        return this;
    }

    public final zzsa zzc(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzsb) this.zza).zze = 0;
        return this;
    }

    public /* synthetic */ zzsa(zzrz zzrzVar) {
        super(zzsb.zzb);
    }
}
