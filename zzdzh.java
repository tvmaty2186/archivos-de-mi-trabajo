package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdzh implements zzipf {
    private final zzipo zza;

    private zzdzh(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar2;
    }

    public static zzdzh zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdzh(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzher zzherVarZzc = zzfpl.zzc();
        Set setSingleton = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgr)).booleanValue() ? Collections.singleton(new zzdmb(((zzeaa) this.zza).zzb(), zzherVarZzc)) : Collections.EMPTY_SET;
        zzipn.zzb(setSingleton);
        return setSingleton;
    }
}
