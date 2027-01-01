package com.google.android.gms.internal.pal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfs extends zzfj implements IInterface {
    public zzfs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.adshield.internal.IAdShieldCreator");
    }

    public final IBinder zze(String str, lp4 lp4Var) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString("h.3.2.2/n.android.3.2.2");
        zzfl.zze(parcelZza, lp4Var);
        Parcel parcelZzt = zzt(2, parcelZza);
        IBinder strongBinder = parcelZzt.readStrongBinder();
        parcelZzt.recycle();
        return strongBinder;
    }
}
