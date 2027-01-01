package com.google.android.gms.internal.pal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzgs extends zzfk implements zzgt {
    public zzgs() {
        super("com.google.android.gms.ads.signalsdk.ISignalSdkCallback");
    }

    @Override // com.google.android.gms.internal.pal.zzfk
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            Bundle bundle = (Bundle) zzfl.zza(parcel, Bundle.CREATOR);
            zzfl.zzb(parcel);
            zzc(bundle);
        } else {
            if (i2 != 2) {
                return false;
            }
            int i4 = parcel.readInt();
            zzfl.zzb(parcel);
            zzb(i4);
        }
        return true;
    }
}
