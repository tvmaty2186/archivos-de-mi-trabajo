package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcfp extends zzbfg implements zzcfq {
    public zzcfp() {
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    public static zzcfq zza(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        return iInterfaceQueryLocalInterface instanceof zzcfq ? (zzcfq) iInterfaceQueryLocalInterface : new zzcfo(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzcfn zzcflVar = null;
        switch (i2) {
            case 1:
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                zzcfu zzcfuVar = (zzcfu) zzbfh.zzb(parcel, zzcfu.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
                    zzcflVar = iInterfaceQueryLocalInterface instanceof zzcfn ? (zzcfn) iInterfaceQueryLocalInterface : new zzcfl(strongBinder);
                }
                zzbfh.zzh(parcel);
                zze(lp4VarF, zzcfuVar, zzcflVar);
                parcel2.writeNoException();
                return true;
            case 2:
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzf(lp4VarF2);
                parcel2.writeNoException();
                return true;
            case 3:
                vb7.F(parcel.readStrongBinder());
                vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 4:
                vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                zzcau zzcauVarZza = zzcat.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzg(arrayListCreateTypedArrayList, lp4VarF3, zzcauVarZza);
                parcel2.writeNoException();
                return true;
            case 6:
                ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(Uri.CREATOR);
                lp4 lp4VarF4 = vb7.F(parcel.readStrongBinder());
                zzcau zzcauVarZza2 = zzcat.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzh(arrayListCreateTypedArrayList2, lp4VarF4, zzcauVarZza2);
                parcel2.writeNoException();
                return true;
            case 7:
                zzcax zzcaxVar = (zzcax) zzbfh.zzb(parcel, zzcax.CREATOR);
                zzbfh.zzh(parcel);
                zzi(zzcaxVar);
                parcel2.writeNoException();
                return true;
            case 8:
                lp4 lp4VarF5 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzj(lp4VarF5);
                parcel2.writeNoException();
                return true;
            case 9:
                ArrayList arrayListCreateTypedArrayList3 = parcel.createTypedArrayList(Uri.CREATOR);
                lp4 lp4VarF6 = vb7.F(parcel.readStrongBinder());
                zzcau zzcauVarZza3 = zzcat.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzk(arrayListCreateTypedArrayList3, lp4VarF6, zzcauVarZza3);
                parcel2.writeNoException();
                return true;
            case 10:
                ArrayList arrayListCreateTypedArrayList4 = parcel.createTypedArrayList(Uri.CREATOR);
                lp4 lp4VarF7 = vb7.F(parcel.readStrongBinder());
                zzcau zzcauVarZza4 = zzcat.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzl(arrayListCreateTypedArrayList4, lp4VarF7, zzcauVarZza4);
                parcel2.writeNoException();
                return true;
            case 11:
                lp4 lp4VarF8 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF9 = vb7.F(parcel.readStrongBinder());
                String string = parcel.readString();
                lp4 lp4VarF10 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                lp4 lp4VarZzm = zzm(lp4VarF8, lp4VarF9, string, lp4VarF10);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, lp4VarZzm);
                return true;
            default:
                return false;
        }
    }
}
