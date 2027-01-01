package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdac {
    private final zzehd zza;
    private final zzfmj zzb;
    private final zzfqv zzc;
    private final zzcsw zzd;
    private final zzeqv zze;
    private final zzdjr zzf;

    @Nullable
    private zzfmb zzg;
    private final zzeio zzh;
    private final zzddh zzi;
    private final Executor zzj;
    private final zzehz zzk;
    private final zzeni zzl;

    public zzdac(zzehd zzehdVar, zzfmj zzfmjVar, zzfqv zzfqvVar, zzcsw zzcswVar, zzeqv zzeqvVar, zzdjr zzdjrVar, @Nullable zzfmb zzfmbVar, zzeio zzeioVar, zzddh zzddhVar, Executor executor, zzehz zzehzVar, zzeni zzeniVar) {
        this.zza = zzehdVar;
        this.zzb = zzfmjVar;
        this.zzc = zzfqvVar;
        this.zzd = zzcswVar;
        this.zze = zzeqvVar;
        this.zzf = zzdjrVar;
        this.zzg = zzfmbVar;
        this.zzh = zzeioVar;
        this.zzi = zzddhVar;
        this.zzj = executor;
        this.zzk = zzehzVar;
        this.zzl = zzeniVar;
    }

    public final zu5 zza(zu5 zu5Var) {
        if (this.zzg != null) {
            zzfqv zzfqvVar = this.zzc;
            zzfqp zzfqpVar = zzfqp.SERVER_TRANSACTION;
            Objects.requireNonNull(zzfqvVar);
            return zzfqg.zza(zzheh.zza(this.zzg), zzfqpVar, zzfqvVar).zzi();
        }
        com.google.android.gms.ads.internal.zzt.zzj().zzb();
        zzfqm zzfqmVarZza = this.zzc.zza(zzfqp.SERVER_TRANSACTION, zu5Var);
        final zzehz zzehzVar = this.zzk;
        Objects.requireNonNull(zzehzVar);
        return zzfqmVarZza.zzc(new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdab
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return zzehzVar.zza((zzcch) obj);
            }
        }).zzi();
    }

    public final zu5 zzb() {
        zzfmj zzfmjVar = this.zzb;
        if (!zzfmjVar.zzv) {
            com.google.android.gms.ads.internal.client.zzm zzmVar = zzfmjVar.zzd;
            if (zzmVar.zzx != null || zzmVar.zzs != null) {
                zzfqv zzfqvVar = this.zzc;
                zzfqp zzfqpVar = zzfqp.PRELOADED_LOADER;
                Objects.requireNonNull(zzfqvVar);
                return zzfqg.zza(this.zza.zza(), zzfqpVar, zzfqvVar).zzi();
            }
        }
        return zza(this.zzi.zzb());
    }

    public final zu5 zzc(zu5 zu5Var) {
        zzfqm zzfqmVarZzc = this.zzc.zza(zzfqp.RENDERER, zu5Var).zzb(new zzfpv() { // from class: com.google.android.gms.internal.ads.zzdaa
            @Override // com.google.android.gms.internal.ads.zzfpv
            public final /* synthetic */ Object zza(Object obj) throws Exception {
                zzfmb zzfmbVar = (zzfmb) obj;
                this.zza.zzi(zzfmbVar);
                return zzfmbVar;
            }
        }).zzc(this.zze);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgP)).booleanValue()) {
            zzfqmVarZzc = zzfqmVarZzc.zzh(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS);
        }
        return zzfqmVarZzc.zzi();
    }

    public final zzdjr zzd() {
        return this.zzf;
    }

    public final zu5 zze(final zzfof zzfofVar) {
        zzfqc zzfqcVarZzi = this.zzc.zza(zzfqp.GET_CACHE_KEY, this.zzi.zzb()).zzc(new zzhdo() { // from class: com.google.android.gms.internal.ads.zzczz
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzj(zzfofVar, (zzcch) obj);
            }
        }).zzi();
        zzheh.zzs(zzfqcVarZzi, new zzczx(this), this.zzj);
        return zzfqcVarZzi;
    }

    public final zu5 zzf(zzcch zzcchVar) {
        zzfqc zzfqcVarZzi = this.zzc.zza(zzfqp.NOTIFY_CACHE_HIT, this.zzh.zzb(zzcchVar)).zzi();
        zzheh.zzs(zzfqcVarZzi, new zzczy(this), this.zzj);
        return zzfqcVarZzi;
    }

    public final com.google.android.gms.ads.internal.client.zze zzg(Throwable th) {
        return zzfnl.zzb(th, this.zzl);
    }

    public final void zzh(zzfmb zzfmbVar) {
        this.zzg = zzfmbVar;
    }

    public final /* synthetic */ zzfmb zzi(zzfmb zzfmbVar) throws Exception {
        this.zzd.zza(zzfmbVar);
        return zzfmbVar;
    }

    public final /* synthetic */ zu5 zzj(zzfof zzfofVar, zzcch zzcchVar) {
        zzcchVar.zzi = zzfofVar;
        return this.zzh.zza(zzcchVar);
    }

    public final /* synthetic */ zzdjr zzk() {
        return this.zzf;
    }
}
