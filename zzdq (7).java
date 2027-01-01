package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdq {
    public static final zzdq zza = new zzdq(0, 0, false);
    private final int zzb;
    private final int zzc;
    private final boolean zzd;

    private zzdq(int i2, int i3, boolean z) {
        this.zzd = z;
        this.zzb = i2;
        this.zzc = i3;
    }

    public final int zza() {
        zzgvz.zzh(this.zzd);
        return this.zzb;
    }

    public final int zzb() {
        zzgvz.zzh(this.zzd);
        return this.zzc;
    }

    public final boolean zzc() {
        return this.zzd;
    }

    public zzdq(int i2, int i3) {
        this(i2, i3, true);
    }
}
