package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzflh extends zzcdl {
    private final zzfld zza;
    private final zzfku zzb;
    private final String zzc;
    private final zzfmc zzd;
    private final Context zze;
    private final VersionInfoParcel zzf;
    private final zzbbo zzg;
    private final zzeaw zzh;

    @Nullable
    private zzdwx zzi;
    private boolean zzj;

    public zzflh(@Nullable String str, zzfld zzfldVar, Context context, zzfku zzfkuVar, zzfmc zzfmcVar, VersionInfoParcel versionInfoParcel, zzbbo zzbboVar, zzeaw zzeawVar) {
        this.zzc = str;
        this.zza = zzfldVar;
        this.zzb = zzfkuVar;
        this.zzd = zzfmcVar;
        this.zze = context;
        this.zzf = versionInfoParcel;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzby)).booleanValue() || Build.VERSION.SDK_INT < 35) {
            this.zzj = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbx)).booleanValue();
        } else {
            this.zzj = true;
        }
        this.zzg = zzbboVar;
        this.zzh = zzeawVar;
    }

    private final synchronized void zzx(com.google.android.gms.ads.internal.client.zzm zzmVar, zzcdt zzcdtVar, int i2) throws RemoteException {
        try {
            if (!zzmVar.zzb()) {
                boolean z = false;
                if (((Boolean) zzblq.zzk.zze()).booleanValue()) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmY)).booleanValue()) {
                        z = true;
                    }
                }
                if (this.zzf.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmZ)).intValue() || !z) {
                    Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
                }
            }
            zzfku zzfkuVar = this.zzb;
            zzfkuVar.zzh(zzcdtVar);
            com.google.android.gms.ads.internal.zzt.zzc();
            if (com.google.android.gms.ads.internal.util.zzs.zzK(this.zze) && zzmVar.zzs == null) {
                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to load the ad because app ID is missing.");
                zzfkuVar.zzdK(zzfnl.zzd(4, null, null));
            } else {
                if (this.zzi != null) {
                    return;
                }
                zzfkw zzfkwVar = new zzfkw(null);
                zzfld zzfldVar = this.zza;
                zzfldVar.zzj(i2);
                zzfldVar.zza(zzmVar, this.zzc, zzfkwVar, new zzflg(this));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final synchronized void zza(lp4 lp4Var) throws RemoteException {
        zzj(lp4Var, this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final synchronized void zzb(com.google.android.gms.ads.internal.client.zzm zzmVar, zzcdt zzcdtVar) throws RemoteException {
        zzx(zzmVar, zzcdtVar, 2);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final synchronized void zzc(com.google.android.gms.ads.internal.client.zzm zzmVar, zzcdt zzcdtVar) throws RemoteException {
        zzx(zzmVar, zzcdtVar, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzd(zzcdp zzcdpVar) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        this.zzb.zzi(zzcdpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zze(com.google.android.gms.ads.internal.client.zzdn zzdnVar) {
        zzfku zzfkuVar = this.zzb;
        if (zzdnVar == null) {
            zzfkuVar.zzk(null);
        } else {
            zzfkuVar.zzk(new zzflf(this, zzdnVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final Bundle zzf() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzdwx zzdwxVar = this.zzi;
        return zzdwxVar != null ? zzdwxVar.zzg() : new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final synchronized void zzg(zzcea zzceaVar) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzfmc zzfmcVar = this.zzd;
        zzfmcVar.zza = zzceaVar.zza;
        zzfmcVar.zzb = zzceaVar.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final boolean zzh() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzdwx zzdwxVar = this.zzi;
        return (zzdwxVar == null || zzdwxVar.zzb()) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    @Nullable
    public final synchronized String zzi() throws RemoteException {
        zzdwx zzdwxVar = this.zzi;
        if (zzdwxVar == null || zzdwxVar.zzn() == null) {
            return null;
        }
        return zzdwxVar.zzn().zze();
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final synchronized void zzj(lp4 lp4Var, boolean z) throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (this.zzi == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Rewarded can not be shown before loaded");
            this.zzb.zzj(zzfnl.zzd(9, null, null));
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdP)).booleanValue()) {
                this.zzg.zzb().zzi(new Throwable().getStackTrace());
            }
            this.zzi.zza(z, (Activity) vb7.G(lp4Var));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    @Nullable
    public final zzcdj zzk() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzdwx zzdwxVar = this.zzi;
        if (zzdwxVar != null) {
            return zzdwxVar.zzc();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdx zzl() {
        zzdwx zzdwxVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhV)).booleanValue() && (zzdwxVar = this.zzi) != null) {
            return zzdwxVar.zzn();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    @Nullable
    public final String zzm() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzn(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        Preconditions.checkMainThread("setOnPaidEventListener must be called on the main UI thread.");
        try {
            if (!zzdqVar.zzf()) {
                this.zzh.zzb();
            }
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Error in making CSI ping for reporting paid event callback", e);
        }
        this.zzb.zzl(zzdqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final synchronized void zzo(boolean z) {
        Preconditions.checkMainThread("setImmersiveMode must be called on the main UI thread.");
        this.zzj = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final synchronized long zzp() {
        zzdwx zzdwxVar = this.zzi;
        if (zzdwxVar == null || zzdwxVar.zzo() == null) {
            return 0L;
        }
        return zzdwxVar.zzo().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final synchronized void zzq(long j) {
        zzdwx zzdwxVar = this.zzi;
        if (zzdwxVar == null || zzdwxVar.zzo() == null) {
            return;
        }
        zzdwxVar.zzo().zzb(j);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzr(zzcdu zzcduVar) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        this.zzb.zzp(zzcduVar);
    }

    public final void zzt(zzfut zzfutVar) {
        this.zzb.zzo(zzfutVar);
    }

    public final /* synthetic */ zzfmc zzu() {
        return this.zzd;
    }

    public final /* synthetic */ zzdwx zzv() {
        return this.zzi;
    }

    public final /* synthetic */ void zzw(zzdwx zzdwxVar) {
        this.zzi = zzdwxVar;
    }
}
