package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Build;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcwl extends zzbhj {
    private final zzcwk zza;
    private final com.google.android.gms.ads.internal.client.zzbu zzb;
    private final zzfhp zzc;
    private boolean zzd;
    private final zzeaw zze;

    public zzcwl(zzcwk zzcwkVar, com.google.android.gms.ads.internal.client.zzbu zzbuVar, zzfhp zzfhpVar, zzeaw zzeawVar) {
        this.zza = zzcwkVar;
        this.zzb = zzbuVar;
        this.zzc = zzfhpVar;
        this.zze = zzeawVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzby)).booleanValue() && Build.VERSION.SDK_INT >= 35) {
            this.zzd = true;
        } else {
            this.zzd = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbz)).booleanValue();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final com.google.android.gms.ads.internal.client.zzbu zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzf(lp4 lp4Var, zzbhr zzbhrVar) {
        try {
            this.zzc.zzp(zzbhrVar);
            this.zza.zzb((Activity) vb7.G(lp4Var), zzbhrVar, this.zzd);
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdx zzg() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhV)).booleanValue()) {
            return this.zza.zzn();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzh(boolean z) {
        this.zzd = z;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzi(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        Preconditions.checkMainThread("setOnPaidEventListener must be called on the main UI thread.");
        if (this.zzc != null) {
            try {
                if (!zzdqVar.zzf()) {
                    this.zze.zzb();
                }
            } catch (RemoteException e) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("Error in making CSI ping for reporting paid event callback", e);
            }
            this.zzc.zzr(zzdqVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    @Nullable
    public final String zzj() {
        try {
            return this.zzb.zzt();
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final long zzk() {
        zzcwk zzcwkVar = this.zza;
        if (zzcwkVar == null || zzcwkVar.zzo() == null) {
            return 0L;
        }
        return zzcwkVar.zzo().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzl(long j) {
        zzcwk zzcwkVar = this.zza;
        if (zzcwkVar == null || zzcwkVar.zzo() == null) {
            return;
        }
        zzcwkVar.zzo().zzb(j);
    }
}
