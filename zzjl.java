package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public enum zzjl {
    STORAGE(zzjj$zza.AD_STORAGE, zzjj$zza.ANALYTICS_STORAGE),
    DMA(zzjj$zza.AD_USER_DATA);

    private final zzjj$zza[] zzd;

    zzjl(zzjj$zza... zzjj_zzaArr) {
        this.zzd = zzjj_zzaArr;
    }

    public final zzjj$zza[] zza() {
        return this.zzd;
    }
}
