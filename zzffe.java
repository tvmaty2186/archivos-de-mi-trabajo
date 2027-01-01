package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.Tasks;
import defpackage.zu5;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzffe implements zzfdv {
    private final zzcgh zza;
    private final ScheduledExecutorService zzb;
    private final zzher zzc;

    public zzffe(String str, zzbht zzbhtVar, zzcgh zzcghVar, ScheduledExecutorService scheduledExecutorService, zzher zzherVar) {
        this.zza = zzcghVar;
        this.zzb = scheduledExecutorService;
        this.zzc = zzherVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeb)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeg)).booleanValue()) {
                zu5 zu5VarZza = zzgfk.zza(Tasks.forResult(null), null);
                zzher zzherVar = this.zzc;
                zu5 zu5VarZzj = zzheh.zzj(zu5VarZza, zzffd.zza, zzherVar);
                if (((Boolean) zzblf.zza.zze()).booleanValue()) {
                    zu5VarZzj = zzheh.zzi(zu5VarZzj, ((Long) zzblf.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
                }
                return zzheh.zzg(zu5VarZzj, Exception.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzffc
                    @Override // com.google.android.gms.internal.ads.zzgvq
                    public final /* synthetic */ Object apply(Object obj) {
                        return this.zza.zzc((Exception) obj);
                    }
                }, zzherVar);
            }
        }
        return zzheh.zza(new zzfff(null, -1));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 43;
    }

    public final /* synthetic */ zzfff zzc(Exception exc) {
        this.zza.zzh(exc, "AppSetIdInfoGmscoreSignal");
        return new zzfff(null, -1);
    }
}
