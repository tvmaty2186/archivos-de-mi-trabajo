package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdcy implements zzipf {
    private final zzipo zza;

    private zzdcy(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdcy zza(zzipo zzipoVar) {
        return new zzdcy(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdcx(((zzczs) this.zza).zza());
    }
}
