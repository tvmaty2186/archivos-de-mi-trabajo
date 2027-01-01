package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzmg extends zzks implements zzmh {
    public zzmg() {
        super("com.google.android.gms.ads.signalsdk.INetworkRequestCallback");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzks
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            zzmp zzmpVar = (zzmp) zzkt.zza(parcel, zzmp.CREATOR);
            zzkt.zzd(parcel);
            zzb(zzmpVar);
        } else {
            if (i2 != 2) {
                return false;
            }
            int i4 = parcel.readInt();
            zzkt.zzd(parcel);
            zzc(i4);
        }
        return true;
    }
}
