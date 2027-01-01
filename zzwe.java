package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzwe extends zzacv implements zzaeg {
    private zzwe() {
        super(zzwf.zzb);
    }

    public final zzwe zza(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzwf) this.zza).zzg = i2;
        return this;
    }

    public final zzwe zzb(String str) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzwf.zzd((zzwf) this.zza, str);
        return this;
    }

    public final zzwe zzc(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzwf) this.zza).zzh = zzwu.zza(i2);
        return this;
    }

    public final zzwe zzd(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzwf) this.zza).zzf = zzvq.zza(i2);
        return this;
    }

    public /* synthetic */ zzwe(zzwc zzwcVar) {
        super(zzwf.zzb);
    }
}
