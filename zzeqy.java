package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqy implements zzipf {
    private final zzeqx zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;

    private zzeqy(zzeqx zzeqxVar, zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzeqxVar;
        this.zzb = zzipoVar;
        this.zzc = zzipoVar2;
        this.zzd = zzipoVar3;
        this.zze = zzipoVar4;
    }

    public static zzeqy zza(zzeqx zzeqxVar, zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzeqy(zzeqxVar, zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return this.zza.zzb((Clock) this.zzb.zzb(), ((zzeqr) this.zzc).zzb(), (zzeni) this.zzd.zzb(), (zzftx) this.zze.zzb());
    }
}
