package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcbt extends zzbfg implements zzcbu {
    public zzcbt() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzcby zzcbwVar = null;
        zzcbz zzcbzVar = null;
        zzcby zzcbwVar2 = null;
        zzcby zzcbwVar3 = null;
        zzcby zzcbwVar4 = null;
        switch (i2) {
            case 1:
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, null);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                    if (iInterfaceQueryLocalInterface instanceof zzcbv) {
                    }
                }
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                return true;
            case 3:
            default:
                return false;
            case 4:
                zzcch zzcchVar = (zzcch) zzbfh.zzb(parcel, zzcch.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcbwVar = iInterfaceQueryLocalInterface2 instanceof zzcby ? (zzcby) iInterfaceQueryLocalInterface2 : new zzcbw(strongBinder2);
                }
                zzbfh.zzh(parcel);
                zze(zzcchVar, zzcbwVar);
                parcel2.writeNoException();
                return true;
            case 5:
                zzcch zzcchVar2 = (zzcch) zzbfh.zzb(parcel, zzcch.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcbwVar4 = iInterfaceQueryLocalInterface3 instanceof zzcby ? (zzcby) iInterfaceQueryLocalInterface3 : new zzcbw(strongBinder3);
                }
                zzbfh.zzh(parcel);
                zzf(zzcchVar2, zzcbwVar4);
                parcel2.writeNoException();
                return true;
            case 6:
                zzcch zzcchVar3 = (zzcch) zzbfh.zzb(parcel, zzcch.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcbwVar3 = iInterfaceQueryLocalInterface4 instanceof zzcby ? (zzcby) iInterfaceQueryLocalInterface4 : new zzcbw(strongBinder4);
                }
                zzbfh.zzh(parcel);
                zzg(zzcchVar3, zzcbwVar3);
                parcel2.writeNoException();
                return true;
            case 7:
                String string = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcbwVar2 = iInterfaceQueryLocalInterface5 instanceof zzcby ? (zzcby) iInterfaceQueryLocalInterface5 : new zzcbw(strongBinder5);
                }
                zzbfh.zzh(parcel);
                zzh(string, zzcbwVar2);
                parcel2.writeNoException();
                return true;
            case 8:
                zzcbq zzcbqVar = (zzcbq) zzbfh.zzb(parcel, zzcbq.CREATOR);
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
                    zzcbzVar = iInterfaceQueryLocalInterface6 instanceof zzcbz ? (zzcbz) iInterfaceQueryLocalInterface6 : new zzcbz(strongBinder6);
                }
                zzbfh.zzh(parcel);
                zzj(zzcbqVar, zzcbzVar);
                parcel2.writeNoException();
                return true;
            case 9:
                String string2 = parcel.readString();
                zzbfh.zzh(parcel);
                zzi(string2);
                parcel2.writeNoException();
                return true;
        }
    }
}
