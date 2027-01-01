package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfbk implements zzfdv {
    private final zzher zza;
    private final zzeec zzb;

    public zzfbk(zzher zzherVar, zzeec zzeecVar) {
        this.zza = zzherVar;
        this.zzb = zzeecVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfbj
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 23;
    }

    public final /* synthetic */ zzfbl zzc() {
        zzeec zzeecVar = this.zzb;
        return new zzfbl(zzeecVar.zzg(), zzeecVar.zzd(), com.google.android.gms.ads.internal.zzt.zzo().zzk(), zzeecVar.zzq(), zzeecVar.zzm());
    }
}
