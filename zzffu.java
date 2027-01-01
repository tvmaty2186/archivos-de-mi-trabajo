package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzffu implements zzfdv {
    final zzher zza;
    final List zzb;

    public zzffu(zzbjb zzbjbVar, zzher zzherVar, List list) {
        this.zza = zzherVar;
        this.zzb = list;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfft
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new zzffv(this.zza.zzb);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 48;
    }
}
