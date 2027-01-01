package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzddn implements zzipf {
    private final zzddm zza;
    private final zzipo zzb;

    private zzddn(zzddm zzddmVar, zzipo zzipoVar) {
        this.zza = zzddmVar;
        this.zzb = zzipoVar;
    }

    public static zzddn zza(zzddm zzddmVar, zzipo zzipoVar) {
        return new zzddn(zzddmVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return this.zza.zzg((String) this.zzb.zzb());
    }
}
