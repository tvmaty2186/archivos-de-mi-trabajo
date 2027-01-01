package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzerf implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzerf(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzerf zzc(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzerf(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzere zzb() {
        return new zzere((Context) this.zza.zzb(), (zzdxc) this.zzb.zzb());
    }
}
