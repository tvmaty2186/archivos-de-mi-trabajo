package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzebm implements zzipf {
    private final zzipo zza;

    private zzebm(zzebl zzeblVar, zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzebm zza(zzebl zzeblVar, zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzebm(zzeblVar, zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setZza = zzebl.zza((zzebv) this.zza.zzb(), zzfpl.zzc());
        zzipn.zzb(setZza);
        return setZza;
    }
}
