package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfcd implements zzfdv {
    private final zzher zza;
    private final zzebz zzb;

    public zzfcd(zzher zzherVar, zzebz zzebzVar) {
        this.zza = zzherVar;
        this.zzb = zzebzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfcc
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 62;
    }

    public final /* synthetic */ zzfce zzc() {
        return new zzfce(this.zzb.zzb());
    }
}
