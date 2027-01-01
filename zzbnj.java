package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzbnj extends zzbfg implements zzbnk {
    public zzbnj() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    public static zzbnk zzdH(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
        return iInterfaceQueryLocalInterface instanceof zzbnk ? (zzbnk) iInterfaceQueryLocalInterface : new zzbni(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbnd zzbnbVar;
        switch (i2) {
            case 1:
                String string = parcel.readString();
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zza(string, lp4VarF);
                parcel2.writeNoException();
                return true;
            case 2:
                String string2 = parcel.readString();
                zzbfh.zzh(parcel);
                lp4 lp4VarZzb = zzb(string2);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, lp4VarZzb);
                return true;
            case 3:
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzc(lp4VarF2);
                parcel2.writeNoException();
                return true;
            case 4:
                zzd();
                parcel2.writeNoException();
                return true;
            case 5:
                vb7.F(parcel.readStrongBinder());
                parcel.readInt();
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                return true;
            case 6:
                lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzdC(lp4VarF3);
                parcel2.writeNoException();
                return true;
            case 7:
                lp4 lp4VarF4 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzdE(lp4VarF4);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbnbVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
                    zzbnbVar = iInterfaceQueryLocalInterface instanceof zzbnd ? (zzbnd) iInterfaceQueryLocalInterface : new zzbnb(strongBinder);
                }
                zzbfh.zzh(parcel);
                zzdF(zzbnbVar);
                parcel2.writeNoException();
                return true;
            case 9:
                lp4 lp4VarF5 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzdD(lp4VarF5);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
