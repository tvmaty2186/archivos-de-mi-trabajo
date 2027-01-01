package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdnp implements zzipf {
    private final zzipo zza;

    private zzdnp(zzdno zzdnoVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdnp zza(zzdno zzdnoVar, zzipo zzipoVar) {
        return new zzdnp(zzdnoVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = Collections.singleton(new zzdmb((zzdcr) this.zza.zzb(), zzcgv.zzh));
        zzipn.zzb(setSingleton);
        return setSingleton;
    }
}
