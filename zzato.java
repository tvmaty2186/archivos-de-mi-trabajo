package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzato {
    private int zza;
    private int zzb;

    public zzato(int i2, int i3, float f) {
        this.zza = 2500;
    }

    public final int zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final void zzc(zzauj zzaujVar) throws zzauj {
        int i2 = this.zzb + 1;
        this.zzb = i2;
        int i3 = this.zza;
        this.zza = i3 + i3;
        if (i2 > 1) {
            throw zzaujVar;
        }
    }

    public zzato() {
        throw null;
    }
}
