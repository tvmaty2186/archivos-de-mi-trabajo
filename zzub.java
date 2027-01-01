package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzub extends zzacv implements zzaeg {
    private zzub() {
        super(zzuc.zzb);
    }

    public final zzub zza(zzaby zzabyVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzuc) this.zza).zzg = zzabyVar;
        return this;
    }

    public final zzub zzb(zzuf zzufVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzuc.zzi((zzuc) this.zza, zzufVar);
        return this;
    }

    public final zzub zzc(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzuc) this.zza).zze = 0;
        return this;
    }

    public /* synthetic */ zzub(zzua zzuaVar) {
        super(zzuc.zzb);
    }
}
