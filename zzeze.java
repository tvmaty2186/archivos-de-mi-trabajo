package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeze implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzeze(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar2;
        this.zzb = zzipoVar4;
    }

    public static zzeze zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzeze(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeyj(zzfbq.zzc(), ((Long) zzblh.zzf.zze()).longValue(), (Clock) this.zza.zzb(), zzfpl.zzc(), (zzeaw) this.zzb.zzb());
    }
}
