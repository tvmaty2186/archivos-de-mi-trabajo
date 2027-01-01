package com.google.android.gms.internal.ads;

import android.content.Context;
import defpackage.zu5;
import java.io.InputStreamReader;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzegv implements zzeib {
    private static final Pattern zzh = Pattern.compile("Received error HTTP response code: (.*)");
    private final zzefw zza;
    private final zzher zzb;
    private final zzfmj zzc;
    private final ScheduledExecutorService zzd;
    private final zzeko zze;
    private final zzfrt zzf;
    private final Context zzg;

    public zzegv(Context context, zzfmj zzfmjVar, zzefw zzefwVar, zzher zzherVar, ScheduledExecutorService scheduledExecutorService, zzeko zzekoVar, zzfrt zzfrtVar) {
        this.zzg = context;
        this.zzc = zzfmjVar;
        this.zza = zzefwVar;
        this.zzb = zzherVar;
        this.zzd = scheduledExecutorService;
        this.zze = zzekoVar;
        this.zzf = zzfrtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeib
    public final zu5 zza(zzcch zzcchVar) {
        Context context = this.zzg;
        zu5 zu5VarZza = this.zza.zza(zzcchVar);
        zzfrj zzfrjVarZzn = zzfrj.zzn(context, 11);
        zzfrs.zzb(zu5VarZza, zzfrjVarZzn);
        zu5 zu5VarZzj = zzheh.zzj(zu5VarZza, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzegu
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzb((zzeid) obj);
            }
        }, this.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgP)).booleanValue()) {
            zu5VarZzj = zzheh.zzh(zzheh.zzi(zu5VarZzj, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS, this.zzd), TimeoutException.class, zzegt.zza, zzcgv.zzh);
        }
        zzfrs.zzd(zu5VarZzj, this.zzf, zzfrjVarZzn);
        zzheh.zzs(zu5VarZzj, new zzegs(this), zzcgv.zzh);
        return zu5VarZzj;
    }

    public final /* synthetic */ zu5 zzb(zzeid zzeidVar) {
        return zzheh.zza(new zzfmb(new zzfly(this.zzc), zzfma.zza(new InputStreamReader(zzeidVar.zza()), zzeidVar.zzb().zzm)));
    }

    public final /* synthetic */ zzeko zzc() {
        return this.zze;
    }
}
