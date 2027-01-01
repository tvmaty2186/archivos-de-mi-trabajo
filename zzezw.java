package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzezw implements zzipf {
    private final zzipo zza;

    private zzezw(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar2;
    }

    public static zzezw zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzezw(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfch(zzfat.zzc(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoe)).intValue(), (ScheduledExecutorService) this.zza.zzb());
    }
}
