package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcdc extends zzbff implements zzcde {
    public zzcdc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zze(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(1, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzf(lp4 lp4Var, int i2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzg(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(3, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzh(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(4, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzi(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(5, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzj(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(6, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzk(lp4 lp4Var, zzcdf zzcdfVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzcdfVar);
        zzdc(7, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzl(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(8, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzm(lp4 lp4Var, int i2) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        parcelZzda.writeInt(i2);
        zzdc(9, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzn(lp4 lp4Var) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzo(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(11, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzp(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(13, parcelZzda);
    }
}
