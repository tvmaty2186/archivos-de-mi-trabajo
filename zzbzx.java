package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbzx extends zzbfg implements zzbzy {
    public zzbzx() {
        super("com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    public static zzbzy zza(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        return iInterfaceQueryLocalInterface instanceof zzbzy ? (zzbzy) iInterfaceQueryLocalInterface : new zzbzw(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                Intent intent = (Intent) zzbfh.zzb(parcel, Intent.CREATOR);
                zzbfh.zzh(parcel);
                zze(intent);
                break;
            case 2:
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                String string = parcel.readString();
                String string2 = parcel.readString();
                zzbfh.zzh(parcel);
                zzf(lp4VarF, string, string2);
                break;
            case 3:
                zzg();
                break;
            case 4:
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzh(lp4VarF2);
                break;
            case 5:
                String[] strArrCreateStringArray = parcel.createStringArray();
                int[] iArrCreateIntArray = parcel.createIntArray();
                lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzi(strArrCreateStringArray, iArrCreateIntArray, lp4VarF3);
                break;
            case 6:
                lp4 lp4VarF4 = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.offline.buffering.zza zzaVar = (com.google.android.gms.ads.internal.offline.buffering.zza) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.offline.buffering.zza.CREATOR);
                zzbfh.zzh(parcel);
                zzj(lp4VarF4, zzaVar);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
