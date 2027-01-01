package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeyp implements zzfdv {
    private final zzher zza;
    private final zzdys zzb;
    private final String zzc;
    private final zzfmj zzd;

    public zzeyp(zzher zzherVar, zzdys zzdysVar, zzfmj zzfmjVar, String str) {
        this.zza = zzherVar;
        this.zzb = zzdysVar;
        this.zzd = zzfmjVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzeyo
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 17;
    }

    public final /* synthetic */ zzeyq zzc() {
        zzfmj zzfmjVar = this.zzd;
        zzdys zzdysVar = this.zzb;
        return new zzeyq(zzdysVar.zzb(zzfmjVar.zzg, this.zzc), zzdysVar.zzc());
    }
}
