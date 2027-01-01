package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.mediation.Adapter;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbxk extends zzbwl {
    private final Adapter zza;
    private final zzcde zzb;

    public zzbxk(Adapter adapter, zzcde zzcdeVar) {
        this.zza = adapter;
        this.zzb = zzcdeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zze() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzl(new vb7(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzf() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzj(new vb7(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzg(int i2) throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzm(new vb7(this.zza), i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzi() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzh(new vb7(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzj() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzg(new vb7(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzo() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzi(new vb7(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzr(zzcdj zzcdjVar) throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzk(new vb7(this.zza), new zzcdf(zzcdjVar.zze(), zzcdjVar.zzf()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzt() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzo(new vb7(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzz() throws RemoteException {
        zzcde zzcdeVar = this.zzb;
        if (zzcdeVar != null) {
            zzcdeVar.zzp(new vb7(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzh() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzk() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzn() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzq() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzu() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzp(@Nullable zzcdf zzcdfVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzs(int i2) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzv(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzx(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzy(com.google.android.gms.ads.internal.client.zze zzeVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzl(String str, String str2) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzm(zzbnx zzbnxVar, String str) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzw(int i2, String str) throws RemoteException {
    }
}
