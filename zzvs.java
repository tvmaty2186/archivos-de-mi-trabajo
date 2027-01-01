package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzvs extends zzacv implements zzaeg {
    private zzvs() {
        super(zzvt.zzb);
    }

    public final zzvs zza(String str) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzvt.zzg((zzvt) this.zza, str);
        return this;
    }

    public final zzvs zzb(zzaby zzabyVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzvt) this.zza).zzf = zzabyVar;
        return this;
    }

    public final zzvs zzc(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzvt) this.zza).zzg = zzwu.zza(i2);
        return this;
    }

    public /* synthetic */ zzvs(zzvr zzvrVar) {
        super(zzvt.zzb);
    }
}
