package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzgbw extends zzbfg implements zzgbx {
    public zzgbw() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 2:
                vb7.F(parcel.readStrongBinder());
                parcel.readString();
                zzbfh.zzh(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                zzbfh.zzh(parcel);
                break;
            case 5:
                parcel.createByteArray();
                zzbfh.zzh(parcel);
                break;
            case 6:
                parcel.readInt();
                zzbfh.zzh(parcel);
                break;
            case 7:
                parcel.readInt();
                zzbfh.zzh(parcel);
                break;
            case 8:
                vb7.F(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                zzbfh.zzh(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
