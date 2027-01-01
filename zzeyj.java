package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.zu5;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeyj implements zzfdv {
    private final AtomicReference zza = new AtomicReference();
    private final AtomicReference zzb = new AtomicReference(Boolean.FALSE);
    private final Clock zzc;
    private final Executor zzd;
    private final zzfdv zze;
    private final long zzf;
    private final zzeaw zzg;

    public zzeyj(zzfdv zzfdvVar, long j, Clock clock, Executor executor, zzeaw zzeawVar) {
        this.zzc = clock;
        this.zze = zzfdvVar;
        this.zzf = j;
        this.zzd = executor;
        this.zzg = zzeawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        zzeyg zzeygVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznG)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznF)).booleanValue() && !((Boolean) this.zzb.getAndSet(Boolean.TRUE)).booleanValue()) {
                ScheduledExecutorService scheduledExecutorService = zzcgv.zzd;
                Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzeyi
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzc();
                    }
                };
                long j = this.zzf;
                scheduledExecutorService.scheduleWithFixedDelay(runnable, j, j, TimeUnit.MILLISECONDS);
            }
            synchronized (this) {
                try {
                    AtomicReference atomicReference = this.zza;
                    zzeygVar = (zzeyg) atomicReference.get();
                    if (zzeygVar == null) {
                        zzeyg zzeygVar2 = new zzeyg(this.zze.zza(), this.zzf, this.zzc);
                        atomicReference.set(zzeygVar2);
                        return zzeygVar2.zza;
                    }
                    if (!((Boolean) this.zzb.get()).booleanValue() && zzeygVar.zza()) {
                        zu5 zu5Var = zzeygVar.zza;
                        zzfdv zzfdvVar = this.zze;
                        zzeyg zzeygVar3 = new zzeyg(zzfdvVar.zza(), this.zzf, this.zzc);
                        this.zza.set(zzeygVar3);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznH)).booleanValue()) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznI)).booleanValue()) {
                                zzeav zzeavVarZza = this.zzg.zza();
                                zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "scs");
                                zzeavVarZza.zzc("sid", String.valueOf(zzfdvVar.zzb()));
                                zzeavVarZza.zzd();
                            }
                            return zu5Var;
                        }
                        zzeygVar = zzeygVar3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            AtomicReference atomicReference2 = this.zza;
            zzeygVar = (zzeyg) atomicReference2.get();
            if (zzeygVar == null || zzeygVar.zza()) {
                zzfdv zzfdvVar2 = this.zze;
                zzeyg zzeygVar4 = new zzeyg(zzfdvVar2.zza(), this.zzf, this.zzc);
                atomicReference2.set(zzeygVar4);
                zzeygVar = zzeygVar4;
            }
        }
        return zzeygVar.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return this.zze.zzb();
    }

    public final /* synthetic */ void zzc() {
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeyh
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzd();
            }
        });
    }

    public final /* synthetic */ void zzd() {
        this.zza.set(new zzeyg(this.zze.zza(), this.zzf, this.zzc));
    }
}
