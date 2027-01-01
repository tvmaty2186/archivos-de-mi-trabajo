package com.google.ads.interactivemedia.v3.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzoc extends zzkr implements IInterface {
    public zzoc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    public final zzoa zze(zzny zznyVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzkt.zzb(parcelZza, zznyVar);
        Parcel parcelZzu = zzu(1, parcelZza);
        zzoa zzoaVar = (zzoa) zzkt.zza(parcelZzu, zzoa.CREATOR);
        parcelZzu.recycle();
        return zzoaVar;
    }

    public final zzoj zzf(zzoh zzohVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzkt.zzb(parcelZza, zzohVar);
        Parcel parcelZzu = zzu(3, parcelZza);
        zzoj zzojVar = (zzoj) zzkt.zza(parcelZzu, zzoj.CREATOR);
        parcelZzu.recycle();
        return zzojVar;
    }
}
