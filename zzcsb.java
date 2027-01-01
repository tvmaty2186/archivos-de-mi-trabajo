package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcsb implements zzipf {
    private final zzipo zza;

    private zzcsb(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzcsb zza(zzipo zzipoVar) {
        return new zzcsb(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new com.google.android.gms.ads.internal.util.zzbl(((zzcox) this.zza).zza());
    }
}
