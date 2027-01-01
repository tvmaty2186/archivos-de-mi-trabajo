package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeei implements zzipf {
    private final zzipo zza;

    private zzeei(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzeei zza(zzipo zzipoVar) {
        return new zzeei(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeff(((zzcox) this.zza).zza());
    }
}
