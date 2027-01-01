package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdav implements zzipf {
    private final zzipo zza;

    private zzdav(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzdav zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdav(zzipoVar, zzipoVar2);
    }

    public static zzdmb zzc(zzcva zzcvaVar, Executor executor) {
        return new zzdmb(zzcvaVar, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc((zzcva) this.zza.zzb(), zzfpl.zzc());
    }
}
