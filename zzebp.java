package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzebp implements zzipf {
    private final zzebl zza;
    private final zzipo zzb;

    private zzebp(zzebl zzeblVar, zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzeblVar;
        this.zzb = zzipoVar;
    }

    public static zzebp zza(zzebl zzeblVar, zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzebp(zzeblVar, zzipoVar, zzipoVar2);
    }

    public static Set zzc(zzebl zzeblVar, zzebv zzebvVar, Executor executor) {
        Set setZzd = zzebl.zzd(zzebvVar, executor);
        zzipn.zzb(setZzd);
        return setZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc(this.zza, (zzebv) this.zzb.zzb(), zzfpl.zzc());
    }
}
