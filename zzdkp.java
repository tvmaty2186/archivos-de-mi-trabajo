package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdkp implements zzipf {
    private final zzdkc zza;

    private zzdkp(zzdkc zzdkcVar) {
        this.zza = zzdkcVar;
    }

    public static zzdkp zza(zzdkc zzdkcVar) {
        return new zzdkp(zzdkcVar);
    }

    public static Set zzc(zzdkc zzdkcVar) {
        return zzdkcVar.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return this.zza.zzm();
    }
}
