package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzru extends zzacv implements zzaeg {
    private zzru() {
        super(zzrv.zzb);
    }

    public final zzru zza(zzsb zzsbVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzrv.zzi((zzrv) this.zza, zzsbVar);
        return this;
    }

    public final zzru zzb(zzup zzupVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzrv.zzj((zzrv) this.zza, zzupVar);
        return this;
    }

    public final zzru zzc(int i2) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzrv) this.zza).zze = i2;
        return this;
    }

    public /* synthetic */ zzru(zzrt zzrtVar) {
        super(zzrv.zzb);
    }
}
