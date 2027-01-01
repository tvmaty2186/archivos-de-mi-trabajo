package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzcdj;
import com.google.android.gms.internal.ads.zzcdl;
import com.google.android.gms.internal.ads.zzcdp;
import com.google.android.gms.internal.ads.zzcdt;
import com.google.android.gms.internal.ads.zzcdu;
import com.google.android.gms.internal.ads.zzcea;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfm extends zzcdl {
    private static void zzt(final zzcdt zzcdtVar) {
        com.google.android.gms.ads.internal.util.client.zzo.zzf("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new Runnable() { // from class: com.google.android.gms.ads.internal.client.zzfl
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcdt zzcdtVar2 = zzcdtVar;
                if (zzcdtVar2 != null) {
                    try {
                        zzcdtVar2.zzf(1);
                    } catch (RemoteException e) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
                    }
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzb(zzm zzmVar, zzcdt zzcdtVar) throws RemoteException {
        zzt(zzcdtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzc(zzm zzmVar, zzcdt zzcdtVar) throws RemoteException {
        zzt(zzcdtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final Bundle zzf() throws RemoteException {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final boolean zzh() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final String zzi() throws RemoteException {
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    @Nullable
    public final zzcdj zzk() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final zzdx zzl() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    @Nullable
    public final String zzm() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final long zzp() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zza(lp4 lp4Var) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzd(zzcdp zzcdpVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zze(zzdn zzdnVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzg(zzcea zzceaVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzn(zzdq zzdqVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzo(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzq(long j) {
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzr(zzcdu zzcduVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzcdm
    public final void zzj(lp4 lp4Var, boolean z) {
    }
}
