package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfid implements zzevd {
    private final Context zza;
    private final Executor zzb;
    private final zzcoo zzc;
    private final zzeun zzd;
    private final zzeur zze;
    private final ViewGroup zzf;

    @Nullable
    private zzbkm zzg;
    private final zzdhd zzh;
    private final zzfrw zzi;
    private final zzdji zzj;
    private final zzfmi zzk;

    @Nullable
    private zu5 zzl;
    private boolean zzm;

    @Nullable
    private com.google.android.gms.ads.internal.client.zze zzn;

    @Nullable
    private zzevc zzo;

    public zzfid(Context context, Executor executor, com.google.android.gms.ads.internal.client.zzr zzrVar, zzcoo zzcooVar, zzeun zzeunVar, zzeur zzeurVar, zzfmi zzfmiVar, zzdji zzdjiVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcooVar;
        this.zzd = zzeunVar;
        this.zze = zzeurVar;
        this.zzk = zzfmiVar;
        this.zzh = zzcooVar.zzd();
        this.zzi = zzcooVar.zzx();
        this.zzf = new FrameLayout(context);
        this.zzj = zzdjiVar;
        zzfmiVar.zzc(zzrVar);
        this.zzm = true;
        this.zzn = null;
        this.zzo = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
    public final void zzn() {
        this.zzl = null;
        final com.google.android.gms.ads.internal.client.zze zzeVar = this.zzn;
        this.zzn = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjH)).booleanValue() && zzeVar != null) {
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfia
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzm(zzeVar);
                }
            });
        }
        zzevc zzevcVar = this.zzo;
        if (zzevcVar != null) {
            zzevcVar.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zza(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, @Nullable zzevb zzevbVar, zzevc zzevcVar) throws RemoteException {
        zzcxv zzcxvVarZza;
        if (str == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Ad unit ID should not be null for banner ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfib
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzl();
                }
            });
            return false;
        }
        if (!zzb()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdq)).booleanValue()) {
                com.google.android.gms.ads.internal.client.zzay.zzc();
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue() && zzmVar.zzf) {
                this.zzc.zzw().zzc(true);
            }
            Bundle bundleZza = zzeah.zza(new Pair(zzeaf.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.zzz)), new Pair(zzeaf.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis())));
            zzfmi zzfmiVar = this.zzk;
            zzfmiVar.zzg(str);
            zzfmiVar.zza(zzmVar);
            zzfmiVar.zzv(bundleZza);
            Context context = this.zza;
            zzfmj zzfmjVarZzB = zzfmiVar.zzB();
            zzfrj zzfrjVarZzo = zzfrj.zzo(context, zzfrs.zzg(zzfmjVarZzB), 3, zzmVar);
            zzfrt zzfrtVarZze = null;
            if (!((Boolean) zzbly.zzf.zze()).booleanValue() || !zzfmiVar.zzf().zzk) {
                boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjH)).booleanValue();
                zzcoo zzcooVar = this.zzc;
                if (zBooleanValue) {
                    zzcxu zzcxuVarZzi = zzcooVar.zzi();
                    zzddl zzddlVar = new zzddl();
                    zzddlVar.zza(context);
                    zzddlVar.zzb(zzfmjVarZzB);
                    zzcxuVarZzi.zzl(zzddlVar.zze());
                    zzdkb zzdkbVar = new zzdkb();
                    zzeun zzeunVar = this.zzd;
                    Executor executor = this.zzb;
                    zzdkbVar.zzm(zzeunVar, executor);
                    zzdkbVar.zze(zzeunVar, executor);
                    zzcxuVarZzi.zzm(zzdkbVar.zzn());
                    zzcxuVarZzi.zzk(new zzest(this.zzg));
                    zzcxuVarZzi.zzd(new zzdpi(zzdro.zza, null));
                    zzcxuVarZzi.zzg(new zzcyq(this.zzh, this.zzj));
                    zzcxuVarZzi.zze(new zzcwn(this.zzf));
                    zzcxvVarZza = zzcxuVarZzi.zzh();
                } else {
                    zzcxu zzcxuVarZzi2 = zzcooVar.zzi();
                    zzddl zzddlVar2 = new zzddl();
                    zzddlVar2.zza(context);
                    zzddlVar2.zzb(zzfmjVarZzB);
                    zzcxuVarZzi2.zzl(zzddlVar2.zze());
                    zzdkb zzdkbVar2 = new zzdkb();
                    zzeun zzeunVar2 = this.zzd;
                    Executor executor2 = this.zzb;
                    zzdkbVar2.zzm(zzeunVar2, executor2);
                    zzdkbVar2.zzf(zzeunVar2, executor2);
                    zzdkbVar2.zzf(this.zze, executor2);
                    zzdkbVar2.zzg(zzeunVar2, executor2);
                    zzdkbVar2.zzh(zzeunVar2, executor2);
                    zzdkbVar2.zza(zzeunVar2, executor2);
                    zzdkbVar2.zzb(zzeunVar2, executor2);
                    zzdkbVar2.zzc(zzeunVar2, executor2);
                    zzdkbVar2.zze(zzeunVar2, executor2);
                    zzdkbVar2.zzk(zzeunVar2, executor2);
                    zzcxuVarZzi2.zzm(zzdkbVar2.zzn());
                    zzcxuVarZzi2.zzk(new zzest(this.zzg));
                    zzcxuVarZzi2.zzd(new zzdpi(zzdro.zza, null));
                    zzcxuVarZzi2.zzg(new zzcyq(this.zzh, this.zzj));
                    zzcxuVarZzi2.zze(new zzcwn(this.zzf));
                    zzcxvVarZza = zzcxuVarZzi2.zzh();
                }
                if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
                    zzfrtVarZze = zzcxvVarZza.zze();
                    zzfrtVarZze.zzi(3);
                    zzfrtVarZze.zzc(zzmVar.zzp);
                    zzfrtVarZze.zzd(zzmVar.zzm);
                }
                this.zzo = zzevcVar;
                zzdac zzdacVarZzc = zzcxvVarZza.zzc();
                zu5 zu5VarZzc = zzdacVarZzc.zzc(zzdacVarZzc.zzb());
                this.zzl = zu5VarZzc;
                zzheh.zzs(zu5VarZzc, new zzfhz(this, zzfrtVarZze, zzfrjVarZzo, zzcxvVarZza), this.zzb);
                return true;
            }
            zzeun zzeunVar3 = this.zzd;
            if (zzeunVar3 != null) {
                zzeunVar3.zzdK(zzfnl.zzd(7, null, null));
            }
        } else if (!this.zzk.zzC()) {
            this.zzm = true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zzb() {
        zu5 zu5Var = this.zzl;
        return (zu5Var == null || zu5Var.isDone()) ? false : true;
    }

    public final void zzc() {
        synchronized (this) {
            try {
                zu5 zu5Var = this.zzl;
                if (zu5Var != null && zu5Var.isDone()) {
                    try {
                        zzcwq zzcwqVar = (zzcwq) this.zzl.get();
                        this.zzl = null;
                        ViewGroup viewGroup = this.zzf;
                        viewGroup.removeAllViews();
                        zzcwqVar.zza();
                        ViewParent parent = zzcwqVar.zza().getParent();
                        if (parent instanceof ViewGroup) {
                            String strZze = zzcwqVar.zzn() != null ? zzcwqVar.zzn().zze() : "";
                            StringBuilder sb = new StringBuilder(String.valueOf(strZze).length() + 78);
                            sb.append("Banner view provided from ");
                            sb.append(strZze);
                            sb.append(" already has a parent view. Removing its old parent.");
                            String string = sb.toString();
                            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzi(string);
                            ((ViewGroup) parent).removeView(zzcwqVar.zza());
                        }
                        zzbji zzbjiVar = zzbjr.zzjH;
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                            zzdhs zzdhsVarZzq = zzcwqVar.zzq();
                            zzdhsVarZzq.zza(this.zzd);
                            zzdhsVarZzq.zzb(this.zze);
                        }
                        viewGroup.addView(zzcwqVar.zza());
                        zzevc zzevcVar = this.zzo;
                        if (zzevcVar != null) {
                            zzevcVar.zzb(zzcwqVar);
                        }
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                            Executor executor = this.zzb;
                            final zzeun zzeunVar = this.zzd;
                            Objects.requireNonNull(zzeunVar);
                            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfic
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    zzeunVar.zzg();
                                }
                            });
                        }
                        if (zzcwqVar.zzh() >= 0) {
                            this.zzm = false;
                            zzdhd zzdhdVar = this.zzh;
                            zzdhdVar.zzd(zzcwqVar.zzh());
                            zzdhdVar.zze(zzcwqVar.zzg());
                        } else {
                            this.zzm = true;
                            this.zzh.zzd(zzcwqVar.zzg());
                        }
                    } catch (InterruptedException e) {
                        e = e;
                        zzn();
                        com.google.android.gms.ads.internal.util.zze.zzb("Error occurred while refreshing the ad. Making a new ad request.", e);
                        this.zzm = true;
                        this.zzh.zzc();
                    } catch (ExecutionException e2) {
                        e = e2;
                        zzn();
                        com.google.android.gms.ads.internal.util.zze.zzb("Error occurred while refreshing the ad. Making a new ad request.", e);
                        this.zzm = true;
                        this.zzh.zzc();
                    }
                } else if (this.zzl != null) {
                    com.google.android.gms.ads.internal.util.zze.zza("Show timer went off but there is an ongoing ad request.");
                    this.zzm = true;
                } else {
                    com.google.android.gms.ads.internal.util.zze.zza("No ad request was in progress or an ad was cached when show timer went off. Hence requesting a new ad.");
                    this.zzm = true;
                    this.zzh.zzc();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ViewGroup zzd() {
        return this.zzf;
    }

    public final void zze(zzbkm zzbkmVar) {
        this.zzg = zzbkmVar;
    }

    public final void zzf(com.google.android.gms.ads.internal.client.zzbe zzbeVar) {
        this.zze.zza(zzbeVar);
    }

    public final zzfmi zzg() {
        return this.zzk;
    }

    public final boolean zzh() {
        Object parent = this.zzf.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        com.google.android.gms.ads.internal.zzt.zzc();
        return com.google.android.gms.ads.internal.util.zzs.zzab(view, view.getContext());
    }

    public final void zzi(zzdgy zzdgyVar) {
        this.zzh.zzq(zzdgyVar, this.zzb);
    }

    public final void zzj() {
        this.zzh.zzd(this.zzj.zzc());
    }

    public final void zzk() {
        this.zzh.zze(this.zzj.zzd());
    }

    public final /* synthetic */ void zzl() {
        this.zzd.zzdK(zzfnl.zzd(6, null, null));
    }

    public final /* synthetic */ void zzm(com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zzd.zzdK(zzeVar);
    }

    public final /* synthetic */ zzdhd zzo() {
        return this.zzh;
    }

    public final /* synthetic */ zzfrw zzp() {
        return this.zzi;
    }

    public final /* synthetic */ zzdji zzq() {
        return this.zzj;
    }

    public final /* synthetic */ boolean zzr() {
        return this.zzm;
    }

    public final /* synthetic */ void zzs(com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zzn = zzeVar;
    }
}
