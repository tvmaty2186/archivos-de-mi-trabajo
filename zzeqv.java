package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import defpackage.jl5;
import defpackage.k5c;
import defpackage.zu5;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqv implements zzhdo {
    private final zzfqv zza;
    private final zzdee zzb;
    private final zzftt zzc;
    private final zzftx zzd;
    private final Executor zze;
    private final ScheduledExecutorService zzf;
    private final zzczb zzg;
    private final zzeqo zzh;
    private final zzeni zzi;
    private final Context zzj;
    private final zzfrt zzk;
    private final zzepy zzl;
    private final zzear zzm;

    public zzeqv(Context context, zzfqv zzfqvVar, zzeqo zzeqoVar, zzdee zzdeeVar, zzftt zzfttVar, zzftx zzftxVar, zzczb zzczbVar, Executor executor, ScheduledExecutorService scheduledExecutorService, zzeni zzeniVar, zzfrt zzfrtVar, zzepy zzepyVar, zzear zzearVar) {
        this.zzj = context;
        this.zza = zzfqvVar;
        this.zzh = zzeqoVar;
        this.zzb = zzdeeVar;
        this.zzc = zzfttVar;
        this.zzd = zzftxVar;
        this.zzg = zzczbVar;
        this.zze = executor;
        this.zzf = scheduledExecutorService;
        this.zzi = zzeniVar;
        this.zzk = zzfrtVar;
        this.zzl = zzepyVar;
        this.zzm = zzearVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    public static String zzb(zzfmb zzfmbVar) {
        String strJ = "No fill.";
        String str = true != ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgO)).booleanValue() ? "No ad config." : "No fill.";
        zzflt zzfltVar = zzfmbVar.zzb.zzb;
        int i2 = zzfltVar.zzf;
        if (i2 == 0) {
            strJ = str;
        } else if (i2 < 200 || i2 >= 300) {
            strJ = (i2 < 300 || i2 >= 400) ? jl5.j(new StringBuilder(String.valueOf(i2).length() + 35), "Received error HTTP response code: ", i2) : "No location header to follow redirect or too many redirects.";
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgN)).booleanValue()) {
                strJ = str;
            }
        }
        zzfls zzflsVar = zzfltVar.zzj;
        return zzflsVar != null ? zzflsVar.zza() : strJ;
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* synthetic */ zu5 zza(Object obj) throws Exception {
        int i2;
        Bundle bundle;
        final zzfmb zzfmbVar = (zzfmb) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle = zzfmbVar.zzb.zzd) != null) {
            this.zzm.zzg(bundle);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcW)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_START.zza(), this.zzm);
        }
        String strZzb = zzb(zzfmbVar);
        zzeni zzeniVar = this.zzi;
        zzfma zzfmaVar = zzfmbVar.zzb;
        zzflt zzfltVar = zzfmaVar.zzb;
        zzeniVar.zza(zzfltVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjP)).booleanValue() && (i2 = zzfltVar.zzf) != 0 && (i2 < 200 || i2 >= 300)) {
            return zzheh.zzc(new zzeqs(3, strZzb));
        }
        String str = zzfltVar.zzq;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue() || TextUtils.isEmpty(str)) {
            for (zzflq zzflqVar : zzfmaVar.zza) {
                zzeniVar.zzb(zzflqVar);
                Iterator it = zzflqVar.zza.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zzeniVar.zze(zzflqVar, 0L, zzfnl.zzd(1, null, null));
                        break;
                    }
                    zzend zzendVarZza = this.zzg.zza(zzflqVar.zzb, (String) it.next());
                    if (zzendVarZza != null && zzendVarZza.zza(zzfmbVar, zzflqVar)) {
                        break;
                    }
                }
            }
        } else {
            zzeniVar.zzc(str, zzfmaVar.zza);
        }
        zzdee zzdeeVar = this.zzb;
        zzcus zzcusVar = new zzcus(zzfmbVar, this.zzd, this.zzc);
        Executor executor = this.zze;
        zzdeeVar.zzq(zzcusVar, executor);
        if (zzfltVar.zzr > 1) {
            return this.zzl.zza(zzfmbVar);
        }
        String strZzb2 = zzb(zzfmbVar);
        zzfqv zzfqvVar = this.zza;
        zzfqp zzfqpVar = zzfqp.RENDER_CONFIG_INIT;
        Objects.requireNonNull(zzfqvVar);
        zzfqc zzfqcVarZzi = zzfqg.zza(zzheh.zzc(new zzeqs(3, strZzb2)), zzfqpVar, zzfqvVar).zzi();
        final zzeqo zzeqoVar = this.zzh;
        zzeqoVar.zza();
        int i3 = 0;
        for (final zzflq zzflqVar2 : zzfmaVar.zza) {
            for (String str2 : zzflqVar2.zza) {
                final zzend zzendVarZza2 = this.zzg.zza(zzflqVar2.zzb, str2);
                if (zzendVarZza2 != null && zzendVarZza2.zza(zzfmbVar, zzflqVar2)) {
                    zzfqm zzfqmVarZza = zzfqvVar.zza(zzfqp.RENDER_CONFIG_WATERFALL, zzfqcVarZzi);
                    StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 15 + String.valueOf(str2).length());
                    sb.append("render-config-");
                    sb.append(i3);
                    sb.append("-");
                    sb.append(str2);
                    zzfqcVarZzi = zzfqmVarZza.zza(sb.toString()).zzg(Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzequ
                        @Override // com.google.android.gms.internal.ads.zzhdo
                        public final /* synthetic */ zu5 zza(Object obj2) {
                            return this.zza.zzc(zzflqVar2, zzfmbVar, zzendVarZza2, (Throwable) obj2);
                        }
                    }).zzi();
                    break;
                }
            }
            i3++;
        }
        zzfqcVarZzi.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeqt
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzeqoVar.zzb();
            }
        }, executor);
        return zzfqcVarZzi;
    }

    public final /* synthetic */ zu5 zzc(zzflq zzflqVar, zzfmb zzfmbVar, zzend zzendVar, Throwable th) {
        zzfrj zzfrjVarZzn = zzfrj.zzn(this.zzj, 12);
        zzfrjVarZzn.zzi(zzflqVar.zzE);
        zzfrjVarZzn.zza();
        zu5 zu5VarZzi = zzheh.zzi(zzendVar.zzb(zzfmbVar, zzflqVar), zzflqVar.zzR, TimeUnit.MILLISECONDS, this.zzf);
        this.zzh.zze(zzfmbVar, zzflqVar, zu5VarZzi, this.zzc);
        zzfrs.zzd(zu5VarZzi, this.zzk, zzfrjVarZzn);
        return zu5VarZzi;
    }
}
