package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcbx extends zzbfg implements zzcby {
    public zzcbx() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) zzbfh.zzb(parcel, ParcelFileDescriptor.CREATOR);
            zzbfh.zzh(parcel);
            zze(parcelFileDescriptor);
        } else if (i2 == 2) {
            com.google.android.gms.ads.internal.util.zzba zzbaVar = (com.google.android.gms.ads.internal.util.zzba) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.util.zzba.CREATOR);
            zzbfh.zzh(parcel);
            zzf(zzbaVar);
        } else {
            if (i2 != 3) {
                return false;
            }
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) zzbfh.zzb(parcel, ParcelFileDescriptor.CREATOR);
            zzcch zzcchVar = (zzcch) zzbfh.zzb(parcel, zzcch.CREATOR);
            zzbfh.zzh(parcel);
            zzg(parcelFileDescriptor2, zzcchVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
