package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcpg implements zzipf {
    private final zzipo zza;

    private zzcpg(zzcoq zzcoqVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzcpg zza(zzcoq zzcoqVar, zzipo zzipoVar) {
        return new zzcpg(zzcoqVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzepi((zzdyn) this.zza.zzb());
    }
}
