package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import defpackage.zu5;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzegq {
    private final ScheduledExecutorService zza;
    private final zzher zzb;
    private final zzher zzc;
    private final zzehp zzd;
    private final zzioz zze;

    public zzegq(ScheduledExecutorService scheduledExecutorService, zzher zzherVar, zzher zzherVar2, zzehp zzehpVar, zzioz zziozVar) {
        this.zza = scheduledExecutorService;
        this.zzb = zzherVar;
        this.zzc = zzherVar2;
        this.zzd = zzehpVar;
        this.zze = zziozVar;
    }

    public final zu5 zza(final zzcch zzcchVar) {
        zu5 zu5VarSubmit;
        String str = zzcchVar.zzd;
        com.google.android.gms.ads.internal.zzt.zzc();
        if (com.google.android.gms.ads.internal.util.zzs.zzF(str)) {
            zu5VarSubmit = zzheh.zzc(new zzeic(1));
        } else {
            zu5VarSubmit = (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziK)).booleanValue() || ((Boolean) zzbmd.zza.zze()).booleanValue()) ? this.zzc.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzegn
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.zza.zzc(zzcchVar);
                }
            }) : this.zzd.zza(zzcchVar);
        }
        final int callingUid = Binder.getCallingUid();
        return (zzhdy) zzheh.zzh((zzhdy) zzheh.zzi(zzhdy.zzw(zu5VarSubmit), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS, this.zza), Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzegp
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzb(zzcchVar, callingUid, (Throwable) obj);
            }
        }, this.zzb);
    }

    public final /* synthetic */ zu5 zzb(final zzcch zzcchVar, int i2, Throwable th) {
        Bundle bundle;
        if (zzcchVar != null && (bundle = zzcchVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzheh.zzj(((zzejt) this.zze.zzb()).zzd(zzcchVar, i2), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzego
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return zzheh.zza(new zzeid((InputStream) obj, zzcchVar));
            }
        }, this.zzb);
    }

    public final /* synthetic */ zzeid zzc(zzcch zzcchVar) {
        return (zzeid) this.zzd.zza(zzcchVar).get(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS);
    }
}
