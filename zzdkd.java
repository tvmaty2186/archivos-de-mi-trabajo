package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdkd implements zzipf {
    private final zzdkc zza;
    private final zzipo zzb;

    private zzdkd(zzdkc zzdkcVar, zzipo zzipoVar) {
        this.zza = zzdkcVar;
        this.zzb = zzipoVar;
    }

    public static zzdkd zza(zzdkc zzdkcVar, zzipo zzipoVar) {
        return new zzdkd(zzdkcVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdee zzdeeVarZzp = this.zza.zzp(((zzipr) this.zzb).zzb());
        zzipn.zzb(zzdeeVarZzp);
        return zzdeeVarZzp;
    }
}
