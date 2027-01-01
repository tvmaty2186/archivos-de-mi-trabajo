package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.RemoteException;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzot extends zzks implements zzou {
    public zzot() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzks
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 2:
                vb7.F(parcel.readStrongBinder());
                parcel.readString();
                zzkt.zzd(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                zzkt.zzd(parcel);
                break;
            case 5:
                parcel.createByteArray();
                zzkt.zzd(parcel);
                break;
            case 6:
                parcel.readInt();
                zzkt.zzd(parcel);
                break;
            case 7:
                parcel.readInt();
                zzkt.zzd(parcel);
                break;
            case 8:
                vb7.F(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                zzkt.zzd(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
