package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgfm implements zzipf {
    private final zzipo zza;

    private zzgfm(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzgfm zza(zzipo zzipoVar) {
        return new zzgfm(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzher zzherVarZzc = zzhey.zzc((ExecutorService) this.zza.zzb());
        zzipn.zzb(zzherVarZzc);
        return zzherVarZzc;
    }
}
