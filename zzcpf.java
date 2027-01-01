package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcpf implements zzipf {
    private final zzipo zza;

    private zzcpf(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzcpf zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzcpf(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcw)).booleanValue() ? Collections.singleton(new zzdmb((zzedj) this.zza.zzb(), zzfpl.zzc())) : Collections.EMPTY_SET;
        zzipn.zzb(setSingleton);
        return setSingleton;
    }
}
