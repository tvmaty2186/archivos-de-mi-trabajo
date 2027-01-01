package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdod implements zzipf {
    private final zzipo zza;

    private zzdod(zzdno zzdnoVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdod zza(zzdno zzdnoVar, zzipo zzipoVar) {
        return new zzdod(zzdnoVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = Collections.singleton(new zzdmb((zzdcr) this.zza.zzb(), zzcgv.zzh));
        zzipn.zzb(setSingleton);
        return setSingleton;
    }
}
