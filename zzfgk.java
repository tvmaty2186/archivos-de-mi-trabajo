package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfgk implements zzfdv {
    private final zzcgh zza;
    private final boolean zzb;
    private final ScheduledExecutorService zzc;
    private final zzher zzd;
    private final int zze;

    public zzfgk(zzcgh zzcghVar, boolean z, zzcfx zzcfxVar, zzher zzherVar, String str, ScheduledExecutorService scheduledExecutorService, int i2) {
        this.zza = zzcghVar;
        this.zzb = z;
        this.zzd = zzherVar;
        this.zzc = scheduledExecutorService;
        this.zze = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzik)).booleanValue() && this.zzb) {
            return zzheh.zza(new zzfgl(null));
        }
        if (!Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzim)).split(",")).contains(String.valueOf(this.zze))) {
            return zzheh.zza(new zzfgl(null));
        }
        zu5 zu5VarZza = zzheh.zza(null);
        zzher zzherVar = this.zzd;
        return zzheh.zzg(zzheh.zzi(zzheh.zzk(zu5VarZza, zzfgj.zza, zzherVar), ((Long) zzbmh.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzc), Exception.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzfgi
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzc((Exception) obj);
            }
        }, zzherVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 50;
    }

    public final /* synthetic */ zzfgl zzc(Exception exc) {
        this.zza.zzh(exc, "TrustlessTokenSignal");
        return new zzfgl(null);
    }
}
