package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdkf implements zzipf {
    private final zzdkc zza;

    private zzdkf(zzdkc zzdkcVar) {
        this.zza = zzdkcVar;
    }

    public static zzdkf zza(zzdkc zzdkcVar) {
        return new zzdkf(zzdkcVar);
    }

    public static Set zzc(zzdkc zzdkcVar) {
        Set set = Collections.EMPTY_SET;
        zzipn.zzb(set);
        return set;
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzc(this.zza);
    }
}
