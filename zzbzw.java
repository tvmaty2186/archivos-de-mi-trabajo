package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbzw extends zzbff implements zzbzy {
    public zzbzw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zze(Intent intent) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zzc(parcelZzda, intent);
        zzdc(1, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzf(lp4 lp4Var, String str, String str2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzg() throws RemoteException {
        zzdc(3, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzh(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(4, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzi(String[] strArr, int[] iArr, lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeStringArray(strArr);
        parcelZzda.writeIntArray(iArr);
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(5, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzj(lp4 lp4Var, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzaVar);
        zzdc(6, parcelZzda);
    }
}
