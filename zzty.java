package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzty extends zzacv implements zzaeg {
    private zzty() {
        super(zztz.zzb);
    }

    public final zzty zza(zztt zzttVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zztz.zzh((zztz) this.zza, zzttVar);
        return this;
    }

    public final zzty zzb(zzui zzuiVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zztz.zzg((zztz) this.zza, zzuiVar);
        return this;
    }

    public final zzty zzc(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zztz) this.zza).zzg = zztq.zza(i2);
        return this;
    }

    public /* synthetic */ zzty(zztx zztxVar) {
        super(zztz.zzb);
    }
}
