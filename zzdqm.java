package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdqm extends zzbnc {
    private final zzdre zza;
    private lp4 zzb;

    public zzdqm(zzdre zzdreVar) {
        this.zza = zzdreVar;
    }

    private static float zza(lp4 lp4Var) {
        Drawable drawable;
        if (lp4Var == null || (drawable = (Drawable) vb7.G(lp4Var)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            return 0.0f;
        }
        return drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final float zze() throws RemoteException {
        zzcoj zzcojVarZzN;
        int i2;
        int i3;
        zzdre zzdreVar = this.zza;
        if (zzdreVar.zzab() != 0.0f) {
            return zzdreVar.zzab();
        }
        if (zzdreVar.zzy() != null) {
            try {
                return zzdreVar.zzy().zzm();
            } catch (RemoteException e) {
                int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Remote exception getting video controller aspect ratio.", e);
                return 0.0f;
            }
        }
        lp4 lp4Var = this.zzb;
        if (lp4Var != null) {
            return zza(lp4Var);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzok)).booleanValue() && zzdreVar.zzU() != null && (zzcojVarZzN = zzdreVar.zzU().zzN()) != null && (i2 = zzcojVarZzN.zzb) >= 0 && (i3 = zzcojVarZzN.zza) > 0) {
            return i2 / i3;
        }
        zzbng zzbngVarZzD = zzdreVar.zzD();
        if (zzbngVarZzD == null) {
            return 0.0f;
        }
        float fZzd = (zzbngVarZzD.zzd() == -1 || zzbngVarZzD.zze() == -1) ? 0.0f : zzbngVarZzD.zzd() / zzbngVarZzD.zze();
        return fZzd == 0.0f ? zza(zzbngVarZzD.zza()) : fZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final void zzf(lp4 lp4Var) {
        this.zzb = lp4Var;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    @Nullable
    public final lp4 zzg() throws RemoteException {
        lp4 lp4Var = this.zzb;
        if (lp4Var != null) {
            return lp4Var;
        }
        zzbng zzbngVarZzD = this.zza.zzD();
        if (zzbngVarZzD == null) {
            return null;
        }
        return zzbngVarZzD.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final float zzh() throws RemoteException {
        zzdre zzdreVar = this.zza;
        if (zzdreVar.zzy() != null) {
            return zzdreVar.zzy().zzj();
        }
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final float zzi() throws RemoteException {
        zzdre zzdreVar = this.zza;
        if (zzdreVar.zzy() != null) {
            return zzdreVar.zzy().zzk();
        }
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzea zzj() throws RemoteException {
        return this.zza.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final boolean zzk() throws RemoteException {
        return this.zza.zzy() != null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final boolean zzl() throws RemoteException {
        return this.zza.zzV();
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final void zzm(zzbol zzbolVar) {
        zzdre zzdreVar = this.zza;
        if (zzdreVar.zzy() instanceof zzcnf) {
            ((zzcnf) zzdreVar.zzy()).zzu(zzbolVar);
        }
    }
}
