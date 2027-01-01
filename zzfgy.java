package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzfgy implements zzevd {
    protected final zzcoo zza;
    private final Context zzb;
    private final Executor zzc;
    private final zzfhp zzd;
    private final zzfjh zze;
    private final VersionInfoParcel zzf;
    private final ViewGroup zzg;
    private final zzfrw zzh;
    private final zzfmi zzi;
    private zu5 zzj;

    public zzfgy(Context context, Executor executor, zzcoo zzcooVar, zzfjh zzfjhVar, zzfhp zzfhpVar, zzfmi zzfmiVar, VersionInfoParcel versionInfoParcel) {
        this.zzb = context;
        this.zzc = executor;
        this.zza = zzcooVar;
        this.zze = zzfjhVar;
        this.zzd = zzfhpVar;
        this.zzi = zzfmiVar;
        this.zzf = versionInfoParcel;
        this.zzg = new FrameLayout(context);
        this.zzh = zzcooVar.zzx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final synchronized zzddj zzg(zzfjf zzfjfVar) {
        zzfgv zzfgvVar = (zzfgv) zzfjfVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjI)).booleanValue()) {
            zzcwn zzcwnVar = new zzcwn(this.zzg);
            zzddl zzddlVar = new zzddl();
            zzddlVar.zza(this.zzb);
            zzddlVar.zzb(zzfgvVar.zza);
            zzddm zzddmVarZze = zzddlVar.zze();
            zzdkb zzdkbVar = new zzdkb();
            zzfhp zzfhpVar = this.zzd;
            Executor executor = this.zzc;
            zzdkbVar.zzd(zzfhpVar, executor);
            zzdkbVar.zzg(zzfhpVar, executor);
            return zzc(zzcwnVar, zzddmVarZze, zzdkbVar.zzn());
        }
        zzfhp zzfhpVarZzn = zzfhp.zzn(this.zzd);
        zzdkb zzdkbVar2 = new zzdkb();
        Executor executor2 = this.zzc;
        zzdkbVar2.zzc(zzfhpVarZzn, executor2);
        zzdkbVar2.zzi(zzfhpVarZzn, executor2);
        zzdkbVar2.zzj(zzfhpVarZzn, executor2);
        zzdkbVar2.zzk(zzfhpVarZzn, executor2);
        zzdkbVar2.zzd(zzfhpVarZzn, executor2);
        zzdkbVar2.zzg(zzfhpVarZzn, executor2);
        zzdkbVar2.zzl(zzfhpVarZzn);
        zzcwn zzcwnVar2 = new zzcwn(this.zzg);
        zzddl zzddlVar2 = new zzddl();
        zzddlVar2.zza(this.zzb);
        zzddlVar2.zzb(zzfgvVar.zza);
        return zzc(zzcwnVar2, zzddlVar2.zze(), zzdkbVar2.zzn());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    @Override // com.google.android.gms.internal.ads.zzevd
    public final synchronized boolean zza(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzevb zzevbVar, zzevc zzevcVar) throws Throwable {
        Throwable th;
        boolean z;
        zzfrt zzfrtVar;
        zzcwa zzcwaVar;
        try {
            try {
                if (!zzmVar.zzb()) {
                    if (((Boolean) zzblq.zzd.zze()).booleanValue()) {
                        try {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmY)).booleanValue()) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        z = false;
                    }
                    if (this.zzf.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmZ)).intValue() || !z) {
                        Preconditions.checkMainThread("loadAd must be called on the main UI thread.");
                    }
                }
                if (str == null) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzf("Ad unit ID should not be null for app open ad.");
                    this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfgx
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zze();
                        }
                    });
                    return false;
                }
                if (this.zzj != null) {
                    return false;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdq)).booleanValue()) {
                    com.google.android.gms.ads.internal.client.zzay.zzc();
                }
                if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzcwaVar = (zzcwa) this.zze.zzd()) == null) {
                    zzfrtVar = null;
                } else {
                    zzfrt zzfrtVarZzd = zzcwaVar.zzd();
                    zzfrtVarZzd.zzi(7);
                    zzfrtVarZzd.zzc(zzmVar.zzp);
                    zzfrtVarZzd.zzd(zzmVar.zzm);
                    zzfrtVar = zzfrtVarZzd;
                }
                Context context = this.zzb;
                boolean z2 = zzmVar.zzf;
                zzfng.zzb(context, z2);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue() && z2) {
                    this.zza.zzw().zzc(true);
                }
                Bundle bundleZza = zzeah.zza(new Pair(zzeaf.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.zzz)), new Pair(zzeaf.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis())));
                zzfmi zzfmiVar = this.zzi;
                zzfmiVar.zzg(str);
                zzfmiVar.zzc(com.google.android.gms.ads.internal.client.zzr.zzd());
                zzfmiVar.zza(zzmVar);
                zzfmiVar.zzv(bundleZza);
                zzfmj zzfmjVarZzB = zzfmiVar.zzB();
                zzfrj zzfrjVarZzo = zzfrj.zzo(context, zzfrs.zzg(zzfmjVarZzB), 7, zzmVar);
                zzfgv zzfgvVar = new zzfgv(null);
                zzfgvVar.zza = zzfmjVarZzB;
                zu5 zu5VarZzc = this.zze.zzc(new zzfji(zzfgvVar, null), new zzfjg() { // from class: com.google.android.gms.internal.ads.zzfgw
                    @Override // com.google.android.gms.internal.ads.zzfjg
                    public final /* synthetic */ zzddj zza(zzfjf zzfjfVar) {
                        return this.zza.zzf(zzfjfVar);
                    }
                }, null);
                this.zzj = zu5VarZzc;
                zzheh.zzs(zu5VarZzc, new zzfgu(this, zzevcVar, zzfrtVar, zzfrjVarZzo, zzfgvVar), this.zzc);
                return true;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zzb() {
        zu5 zu5Var = this.zzj;
        return (zu5Var == null || zu5Var.isDone()) ? false : true;
    }

    public abstract zzddj zzc(zzcwn zzcwnVar, zzddm zzddmVar, zzdkc zzdkcVar);

    public final void zzd(com.google.android.gms.ads.internal.client.zzx zzxVar) {
        this.zzi.zzp(zzxVar);
    }

    public final /* synthetic */ void zze() {
        this.zzd.zzdK(zzfnl.zzd(6, null, null));
    }

    public final /* synthetic */ Executor zzh() {
        return this.zzc;
    }

    public final /* synthetic */ zzfhp zzi() {
        return this.zzd;
    }

    public final /* synthetic */ zzfjh zzj() {
        return this.zze;
    }

    public final /* synthetic */ zzfrw zzk() {
        return this.zzh;
    }

    public final /* synthetic */ void zzl(zu5 zu5Var) {
        this.zzj = null;
    }
}
