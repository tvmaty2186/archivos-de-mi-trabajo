package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgnz implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzgnz(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzgnz zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzgnz(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzgav.zzb((Context) this.zza.zzb(), (zzfzx) this.zzb.zzb());
    }
}
