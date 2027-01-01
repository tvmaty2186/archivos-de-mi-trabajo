package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzepy {
    private final Context zza;
    private final zzfrt zzb;
    private final Executor zzc;
    private final ScheduledExecutorService zzd;
    private final zzczb zze;
    private final zzeqo zzf;
    private final zzftt zzg;
    private final zzhfd zzh = zzhfd.zze();
    private final AtomicBoolean zzi = new AtomicBoolean();
    private zzepz zzj;
    private zzfmb zzk;

    public zzepy(Context context, zzfrt zzfrtVar, Executor executor, ScheduledExecutorService scheduledExecutorService, zzczb zzczbVar, zzeqo zzeqoVar, zzftt zzfttVar) {
        this.zza = context;
        this.zzb = zzfrtVar;
        this.zzc = executor;
        this.zzd = scheduledExecutorService;
        this.zze = zzczbVar;
        this.zzf = zzeqoVar;
        this.zzg = zzfttVar;
    }

    private final synchronized zu5 zzd(zzflq zzflqVar) {
        Iterator it = zzflqVar.zza.iterator();
        while (true) {
            if (!it.hasNext()) {
                return zzheh.zzc(new zzefo(3));
            }
            zzend zzendVarZza = this.zze.zza(zzflqVar.zzb, (String) it.next());
            if (zzendVarZza != null && zzendVarZza.zza(this.zzk, zzflqVar)) {
                zu5 zu5VarZzi = zzheh.zzi(zzendVarZza.zzb(this.zzk, zzflqVar), zzflqVar.zzR, TimeUnit.MILLISECONDS, this.zzd);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzky)).booleanValue()) {
                    zzfrj zzfrjVarZzn = zzfrj.zzn(this.zza, 12);
                    zzfrjVarZzn.zzi(zzflqVar.zzE);
                    zzfrjVarZzn.zza();
                    zzfrs.zzd(zu5VarZzi, this.zzb, zzfrjVarZzn);
                }
                return zu5VarZzi;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final void zzb(@Nullable zzflq zzflqVar) {
        zu5 zu5VarZzd = zzd(zzflqVar);
        this.zzf.zze(this.zzk, zzflqVar, zu5VarZzd, this.zzg);
        zzheh.zzs(zu5VarZzd, new zzepx(this, zzflqVar), this.zzc);
    }

    public final synchronized zu5 zza(zzfmb zzfmbVar) {
        try {
            if (!this.zzi.getAndSet(true)) {
                List list = zzfmbVar.zzb.zza;
                if (list.isEmpty()) {
                    this.zzh.zzb(new zzeqs(3, zzeqv.zzb(zzfmbVar)));
                } else {
                    this.zzk = zzfmbVar;
                    zzeqo zzeqoVar = this.zzf;
                    this.zzj = new zzepz(zzfmbVar, zzeqoVar, this.zzh);
                    zzeqoVar.zzc(list);
                    zzflq zzflqVarZza = this.zzj.zza();
                    while (zzflqVarZza != null) {
                        zzb(zzflqVarZza);
                        zzflqVarZza = this.zzj.zza();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.zzh;
    }

    public final /* synthetic */ zzepz zzc() {
        return this.zzj;
    }
}
