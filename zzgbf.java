package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgbf extends zzbff implements IInterface {
    public zzgbf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    public final zzgbd zze(zzgbb zzgbbVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zzc(parcelZzda, zzgbbVar);
        Parcel parcelZzdb = zzdb(1, parcelZzda);
        zzgbd zzgbdVar = (zzgbd) zzbfh.zzb(parcelZzdb, zzgbd.CREATOR);
        parcelZzdb.recycle();
        return zzgbdVar;
    }

    public final void zzf(zzgay zzgayVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zzc(parcelZzda, zzgayVar);
        zzdc(2, parcelZzda);
    }

    public final zzgbm zzg(zzgbk zzgbkVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zzc(parcelZzda, zzgbkVar);
        Parcel parcelZzdb = zzdb(3, parcelZzda);
        zzgbm zzgbmVar = (zzgbm) zzbfh.zzb(parcelZzdb, zzgbm.CREATOR);
        parcelZzdb.recycle();
        return zzgbmVar;
    }
}
