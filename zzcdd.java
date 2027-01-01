package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcdd extends zzbfg implements zzcde {
    public zzcdd() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    public static zzcde zzdT(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
        return iInterfaceQueryLocalInterface instanceof zzcde ? (zzcde) iInterfaceQueryLocalInterface : new zzcdc(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zze(lp4VarF);
                break;
            case 2:
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzf(lp4VarF2, i4);
                break;
            case 3:
                lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzg(lp4VarF3);
                break;
            case 4:
                lp4 lp4VarF4 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzh(lp4VarF4);
                break;
            case 5:
                lp4 lp4VarF5 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzi(lp4VarF5);
                break;
            case 6:
                lp4 lp4VarF6 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzj(lp4VarF6);
                break;
            case 7:
                lp4 lp4VarF7 = vb7.F(parcel.readStrongBinder());
                zzcdf zzcdfVar = (zzcdf) zzbfh.zzb(parcel, zzcdf.CREATOR);
                zzbfh.zzh(parcel);
                zzk(lp4VarF7, zzcdfVar);
                break;
            case 8:
                lp4 lp4VarF8 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzl(lp4VarF8);
                break;
            case 9:
                lp4 lp4VarF9 = vb7.F(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzm(lp4VarF9, i5);
                break;
            case 10:
                lp4 lp4VarF10 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzn(lp4VarF10);
                break;
            case 11:
                lp4 lp4VarF11 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzo(lp4VarF11);
                break;
            case 12:
                zzbfh.zzh(parcel);
                break;
            case 13:
                lp4 lp4VarF12 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzp(lp4VarF12);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
