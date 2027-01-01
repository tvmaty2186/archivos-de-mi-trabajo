package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbfl extends zzbff implements zzbfn {
    public zzbfl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.clearcut.IClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zze(lp4 lp4Var, String str) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        parcelZzda.writeString("GMA_SDK");
        zzdc(2, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zzf() throws RemoteException {
        zzdc(3, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zzg(int[] iArr) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeIntArray(null);
        zzdc(4, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zzh(byte[] bArr) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeByteArray(bArr);
        zzdc(5, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zzi(int i2) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeInt(0);
        zzdc(6, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbfn
    public final void zzj(int i2) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeInt(i2);
        zzdc(7, parcelZzda);
    }
}
