package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbhk;
import com.google.android.gms.internal.ads.zzbwf;
import com.google.android.gms.internal.ads.zzcdm;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzcg extends zzbfg implements zzch {
    public zzcg() {
        super("com.google.android.gms.ads.internal.client.IAdPreloader");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzcb zzbzVar = null;
        zzce zzccVar = null;
        switch (i2) {
            case 1:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzfp.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallback");
                    zzbzVar = iInterfaceQueryLocalInterface instanceof zzcb ? (zzcb) iInterfaceQueryLocalInterface : new zzbz(strongBinder);
                }
                zzbfh.zzh(parcel);
                zze(arrayListCreateTypedArrayList, zzbzVar);
                parcel2.writeNoException();
                return true;
            case 2:
                String string = parcel.readString();
                zzbfh.zzh(parcel);
                boolean zZzf = zzf(string);
                parcel2.writeNoException();
                parcel2.writeInt(zZzf ? 1 : 0);
                return true;
            case 3:
                String string2 = parcel.readString();
                zzbfh.zzh(parcel);
                zzcdm zzcdmVarZzg = zzg(string2);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzcdmVarZzg);
                return true;
            case 4:
                String string3 = parcel.readString();
                zzbfh.zzh(parcel);
                boolean zZzh = zzh(string3);
                parcel2.writeNoException();
                parcel2.writeInt(zZzh ? 1 : 0);
                return true;
            case 5:
                String string4 = parcel.readString();
                zzbfh.zzh(parcel);
                zzbhk zzbhkVarZzi = zzi(string4);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbhkVarZzi);
                return true;
            case 6:
                String string5 = parcel.readString();
                zzbfh.zzh(parcel);
                boolean zZzj = zzj(string5);
                parcel2.writeNoException();
                parcel2.writeInt(zZzj ? 1 : 0);
                return true;
            case 7:
                String string6 = parcel.readString();
                zzbfh.zzh(parcel);
                zzbu zzbuVarZzk = zzk(string6);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbuVarZzk);
                return true;
            case 8:
                zzbwf.zze(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                return true;
            case 9:
                String string7 = parcel.readString();
                zzfp zzfpVar = (zzfp) zzbfh.zzb(parcel, zzfp.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallbackV2");
                    zzccVar = iInterfaceQueryLocalInterface2 instanceof zzce ? (zzce) iInterfaceQueryLocalInterface2 : new zzcc(strongBinder2);
                }
                zzbfh.zzh(parcel);
                boolean zZzm = zzm(string7, zzfpVar, zzccVar);
                parcel2.writeNoException();
                parcel2.writeInt(zZzm ? 1 : 0);
                return true;
            case 10:
                int i4 = parcel.readInt();
                String string8 = parcel.readString();
                zzbfh.zzh(parcel);
                boolean zZzn = zzn(i4, string8);
                parcel2.writeNoException();
                parcel2.writeInt(zZzn ? 1 : 0);
                return true;
            case 11:
                String string9 = parcel.readString();
                zzbfh.zzh(parcel);
                zzbu zzbuVarZzo = zzo(string9);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbuVarZzo);
                return true;
            case 12:
                String string10 = parcel.readString();
                zzbfh.zzh(parcel);
                zzbhk zzbhkVarZzp = zzp(string10);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbhkVarZzp);
                return true;
            case 13:
                String string11 = parcel.readString();
                zzbfh.zzh(parcel);
                zzcdm zzcdmVarZzq = zzq(string11);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzcdmVarZzq);
                return true;
            case 14:
                int i5 = parcel.readInt();
                String string12 = parcel.readString();
                zzbfh.zzh(parcel);
                zzfp zzfpVarZzr = zzr(i5, string12);
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, zzfpVarZzr);
                return true;
            case 15:
                int i6 = parcel.readInt();
                zzbfh.zzh(parcel);
                Bundle bundleZzs = zzs(i6);
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, bundleZzs);
                return true;
            case 16:
                int i7 = parcel.readInt();
                String string13 = parcel.readString();
                zzbfh.zzh(parcel);
                int iZzt = zzt(i7, string13);
                parcel2.writeNoException();
                parcel2.writeInt(iZzt);
                return true;
            case 17:
                int i8 = parcel.readInt();
                String string14 = parcel.readString();
                zzbfh.zzh(parcel);
                boolean zZzu = zzu(i8, string14);
                parcel2.writeNoException();
                parcel2.writeInt(zZzu ? 1 : 0);
                return true;
            case 18:
                int i9 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzv(i9);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
