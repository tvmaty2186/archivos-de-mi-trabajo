package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzffq implements zzfdv {
    public zzffq(zzcfw zzcfwVar, zzher zzherVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        final zu5 zu5VarZza = zzheh.zza(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhb)).booleanValue()) {
            zu5VarZza = zzheh.zza(null);
        }
        final zu5 zu5VarZza2 = zzheh.zza(null);
        return zzheh.zzo(zu5VarZza, zu5VarZza2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzffp
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new zzffr((String) zu5VarZza.get(), (String) zu5VarZza2.get());
            }
        }, zzcgv.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 47;
    }
}
