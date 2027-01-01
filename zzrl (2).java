package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzrl extends zzacv implements zzaeg {
    private zzrl() {
        super(zzrm.zzb);
    }

    public final zzrl zza(zzaby zzabyVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzrm) this.zza).zzf = zzabyVar;
        return this;
    }

    public final zzrl zzb(zzrs zzrsVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzrm.zzj((zzrm) this.zza, zzrsVar);
        return this;
    }

    public final zzrl zzc(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzrm) this.zza).zze = 0;
        return this;
    }

    public /* synthetic */ zzrl(zzrk zzrkVar) {
        super(zzrm.zzb);
    }
}
