package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfjt implements zzevd {
    private final Context zza;
    private final Executor zzb;
    private final zzcoo zzc;
    private final zzeun zzd;
    private final zzfku zze;

    @Nullable
    private zzbkm zzf;
    private final zzfrw zzg;
    private final zzfmi zzh;
    private zu5 zzi;

    public zzfjt(Context context, Executor executor, zzcoo zzcooVar, zzeun zzeunVar, zzfku zzfkuVar, zzfmi zzfmiVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcooVar;
        this.zzd = zzeunVar;
        this.zzh = zzfmiVar;
        this.zze = zzfkuVar;
        this.zzg = zzcooVar.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zza(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzevb zzevbVar, zzevc zzevcVar) {
        zzdor zzdorVarZzh;
        zzfrt zzfrtVarZzc;
        if (str == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Ad unit ID should not be null for interstitial ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfjs
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzd();
                }
            });
            return false;
        }
        if (zzb()) {
            return false;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdq)).booleanValue()) {
            com.google.android.gms.ads.internal.client.zzay.zzc();
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue() && zzmVar.zzf) {
            this.zzc.zzw().zzc(true);
        }
        com.google.android.gms.ads.internal.client.zzr zzrVar = ((zzfjm) zzevbVar).zza;
        Bundle bundleZza = zzeah.zza(new Pair(zzeaf.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.zzz)), new Pair(zzeaf.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis())));
        zzfmi zzfmiVar = this.zzh;
        zzfmiVar.zzg(str);
        zzfmiVar.zzc(zzrVar);
        zzfmiVar.zza(zzmVar);
        zzfmiVar.zzv(bundleZza);
        Context context = this.zza;
        zzfmj zzfmjVarZzB = zzfmiVar.zzB();
        zzfrj zzfrjVarZzo = zzfrj.zzo(context, zzfrs.zzg(zzfmjVarZzB), 4, zzmVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjJ)).booleanValue()) {
            zzdoq zzdoqVarZzm = this.zzc.zzm();
            zzddl zzddlVar = new zzddl();
            zzddlVar.zza(context);
            zzddlVar.zzb(zzfmjVarZzB);
            zzdoqVarZzm.zze(zzddlVar.zze());
            zzdkb zzdkbVar = new zzdkb();
            zzeun zzeunVar = this.zzd;
            Executor executor = this.zzb;
            zzdkbVar.zzm(zzeunVar, executor);
            zzdkbVar.zze(zzeunVar, executor);
            zzdoqVarZzm.zzf(zzdkbVar.zzn());
            zzdoqVarZzm.zzd(new zzest(this.zzf));
            zzdorVarZzh = zzdoqVarZzm.zzh();
        } else {
            zzdkb zzdkbVar2 = new zzdkb();
            zzfku zzfkuVar = this.zze;
            if (zzfkuVar != null) {
                Executor executor2 = this.zzb;
                zzdkbVar2.zza(zzfkuVar, executor2);
                zzdkbVar2.zzb(zzfkuVar, executor2);
                zzdkbVar2.zzc(zzfkuVar, executor2);
            }
            zzdoq zzdoqVarZzm2 = this.zzc.zzm();
            zzddl zzddlVar2 = new zzddl();
            zzddlVar2.zza(context);
            zzddlVar2.zzb(zzfmjVarZzB);
            zzdoqVarZzm2.zze(zzddlVar2.zze());
            zzeun zzeunVar2 = this.zzd;
            Executor executor3 = this.zzb;
            zzdkbVar2.zzm(zzeunVar2, executor3);
            zzdkbVar2.zza(zzeunVar2, executor3);
            zzdkbVar2.zzb(zzeunVar2, executor3);
            zzdkbVar2.zzc(zzeunVar2, executor3);
            zzdkbVar2.zzf(zzeunVar2, executor3);
            zzdkbVar2.zzg(zzeunVar2, executor3);
            zzdkbVar2.zze(zzeunVar2, executor3);
            zzdkbVar2.zzk(zzeunVar2, executor3);
            zzdkbVar2.zzd(zzeunVar2, executor3);
            zzdoqVarZzm2.zzf(zzdkbVar2.zzn());
            zzdoqVarZzm2.zzd(new zzest(this.zzf));
            zzdorVarZzh = zzdoqVarZzm2.zzh();
        }
        zzdor zzdorVar = zzdorVarZzh;
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzfrtVarZzc = zzdorVar.zzc();
            zzfrtVarZzc.zzi(4);
            zzfrtVarZzc.zzc(zzmVar.zzp);
            zzfrtVarZzc.zzd(zzmVar.zzm);
        } else {
            zzfrtVarZzc = null;
        }
        zzfrt zzfrtVar = zzfrtVarZzc;
        zzdac zzdacVarZzb = zzdorVar.zzb();
        zu5 zu5VarZzc = zzdacVarZzb.zzc(zzdacVarZzb.zzb());
        this.zzi = zu5VarZzc;
        zzheh.zzs(zu5VarZzc, new zzfjr(this, zzevcVar, zzfrtVar, zzfrjVarZzo, zzdorVar), this.zzb);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zzb() {
        zu5 zu5Var = this.zzi;
        return (zu5Var == null || zu5Var.isDone()) ? false : true;
    }

    public final void zzc(zzbkm zzbkmVar) {
        this.zzf = zzbkmVar;
    }

    public final /* synthetic */ void zzd() {
        this.zzd.zzdK(zzfnl.zzd(6, null, null));
    }

    public final /* synthetic */ Executor zze() {
        return this.zzb;
    }

    public final /* synthetic */ zzeun zzf() {
        return this.zzd;
    }

    public final /* synthetic */ zzfku zzg() {
        return this.zze;
    }

    public final /* synthetic */ zzfrw zzh() {
        return this.zzg;
    }

    public final /* synthetic */ void zzi(zu5 zu5Var) {
        this.zzi = null;
    }
}
