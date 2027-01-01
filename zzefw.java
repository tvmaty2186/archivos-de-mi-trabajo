package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import defpackage.zu5;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzefw {
    private final zzher zza;
    private final zzher zzb;
    private final zzehg zzc;
    private final zzioz zzd;

    public zzefw(zzher zzherVar, zzher zzherVar2, zzehg zzehgVar, zzioz zziozVar) {
        this.zza = zzherVar;
        this.zzb = zzherVar2;
        this.zzc = zzehgVar;
        this.zzd = zziozVar;
    }

    public final zu5 zza(final zzcch zzcchVar) {
        zu5 zu5VarZzh;
        String str = zzcchVar.zzd;
        com.google.android.gms.ads.internal.zzt.zzc();
        if (com.google.android.gms.ads.internal.util.zzs.zzF(str)) {
            zu5VarZzh = zzheh.zzc(new zzeic(1));
        } else {
            zu5VarZzh = zzheh.zzh(this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzefv
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.zza.zzb(zzcchVar);
                }
            }), ExecutionException.class, zzefs.zza, this.zzb);
        }
        final int callingUid = Binder.getCallingUid();
        return zzheh.zzh(zu5VarZzh, zzeic.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeft
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc(zzcchVar, callingUid, (zzeic) obj);
            }
        }, this.zzb);
    }

    public final /* synthetic */ zzeid zzb(zzcch zzcchVar) {
        return (zzeid) this.zzc.zza(zzcchVar).get(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS);
    }

    public final /* synthetic */ zu5 zzc(final zzcch zzcchVar, int i2, zzeic zzeicVar) {
        Bundle bundle;
        if (zzcchVar != null && (bundle = zzcchVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzheh.zzj(((zzejt) this.zzd.zzb()).zza(zzcchVar, i2), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzefu
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return zzheh.zza(new zzeid((InputStream) obj, zzcchVar));
            }
        }, this.zzb);
    }
}
