package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfld implements zzevd {
    private final Context zza;
    private final Executor zzb;
    private final zzcoo zzc;
    private final zzfku zzd;
    private final zzfjh zze;
    private final zzfmc zzf;
    private final zzfrw zzg;
    private final zzfmi zzh;
    private zu5 zzi;

    public zzfld(Context context, Executor executor, zzcoo zzcooVar, zzfjh zzfjhVar, zzfku zzfkuVar, zzfmi zzfmiVar, zzfmc zzfmcVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcooVar;
        this.zze = zzfjhVar;
        this.zzd = zzfkuVar;
        this.zzh = zzfmiVar;
        this.zzf = zzfmcVar;
        this.zzg = zzcooVar.zzx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzk, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final zzdxb zze(zzfjf zzfjfVar) {
        zzdxb zzdxbVarZzp = this.zzc.zzp();
        zzddl zzddlVar = new zzddl();
        zzddlVar.zza(this.zza);
        zzddlVar.zzb(((zzflc) zzfjfVar).zza);
        zzddlVar.zzf(this.zzf);
        zzdxbVarZzp.zzd(zzddlVar.zze());
        zzdxbVarZzp.zze(new zzdkb().zzn());
        return zzdxbVarZzp;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zza(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzevb zzevbVar, zzevc zzevcVar) throws RemoteException {
        zzfrt zzfrtVar;
        zzcda zzcdaVar = new zzcda(zzmVar, str);
        String str2 = zzcdaVar.zzb;
        if (str2 == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Ad unit ID should not be null for rewarded video ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzflb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzc();
                }
            });
            return false;
        }
        zu5 zu5Var = this.zzi;
        if (zu5Var != null && !zu5Var.isDone()) {
            return false;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdq)).booleanValue()) {
            com.google.android.gms.ads.internal.client.zzay.zzc();
        }
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzfjh zzfjhVar = this.zze;
            if (zzfjhVar.zzd() != null) {
                zzfrt zzfrtVarZzd = ((zzdxc) zzfjhVar.zzd()).zzd();
                zzfrtVarZzd.zzi(5);
                com.google.android.gms.ads.internal.client.zzm zzmVar2 = zzcdaVar.zza;
                zzfrtVarZzd.zzc(zzmVar2.zzp);
                zzfrtVarZzd.zzd(zzmVar2.zzm);
                zzfrtVar = zzfrtVarZzd;
            } else {
                zzfrtVar = null;
            }
        } else {
            zzfrtVar = null;
        }
        Context context = this.zza;
        com.google.android.gms.ads.internal.client.zzm zzmVar3 = zzcdaVar.zza;
        boolean z = zzmVar3.zzf;
        zzfng.zzb(context, z);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue() && z) {
            this.zzc.zzw().zzc(true);
        }
        Bundle bundleZza = zzeah.zza(new Pair(zzeaf.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar3.zzz)), new Pair(zzeaf.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis())));
        zzfmi zzfmiVar = this.zzh;
        zzfmiVar.zzg(str2);
        zzfmiVar.zzc(com.google.android.gms.ads.internal.client.zzr.zzc());
        zzfmiVar.zza(zzmVar3);
        zzfmiVar.zzv(bundleZza);
        zzfmj zzfmjVarZzB = zzfmiVar.zzB();
        zzfrj zzfrjVarZzo = zzfrj.zzo(context, zzfrs.zzg(zzfmjVarZzB), 5, zzmVar3);
        zzflc zzflcVar = new zzflc(null);
        zzflcVar.zza = zzfmjVarZzB;
        zu5 zu5VarZzc = this.zze.zzc(new zzfji(zzflcVar, null), new zzfjg() { // from class: com.google.android.gms.internal.ads.zzfla
            @Override // com.google.android.gms.internal.ads.zzfjg
            public final /* synthetic */ zzddj zza(zzfjf zzfjfVar) {
                return this.zza.zzd(zzfjfVar);
            }
        }, null);
        this.zzi = zu5VarZzc;
        zzheh.zzs(zu5VarZzc, new zzfkz(this, zzevcVar, zzfrtVar, zzfrjVarZzo, zzflcVar), this.zzb);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zzb() {
        throw null;
    }

    public final /* synthetic */ void zzc() {
        this.zzd.zzdK(zzfnl.zzd(6, null, null));
    }

    public final /* synthetic */ Executor zzf() {
        return this.zzb;
    }

    public final /* synthetic */ zzfku zzg() {
        return this.zzd;
    }

    public final /* synthetic */ zzfjh zzh() {
        return this.zze;
    }

    public final /* synthetic */ zzfrw zzi() {
        return this.zzg;
    }

    public final void zzj(int i2) {
        this.zzh.zzj().zza(i2);
    }
}
