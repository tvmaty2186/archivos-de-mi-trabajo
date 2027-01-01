package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzccv extends zzbfg implements zzccw {
    public zzccv() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            zzcda zzcdaVar = (zzcda) zzbfh.zzb(parcel, zzcda.CREATOR);
            zzbfh.zzh(parcel);
            zza(zzcdaVar);
            parcel2.writeNoException();
        } else if (i2 != 2) {
            zzccz zzccxVar = null;
            zzccu zzccuVar = null;
            if (i2 == 3) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    zzccxVar = iInterfaceQueryLocalInterface instanceof zzccz ? (zzccz) iInterfaceQueryLocalInterface : new zzccx(strongBinder);
                }
                zzbfh.zzh(parcel);
                zzc(zzccxVar);
                parcel2.writeNoException();
            } else if (i2 != 34) {
                switch (i2) {
                    case 5:
                        boolean zZzd = zzd();
                        parcel2.writeNoException();
                        int i4 = zzbfh.zza;
                        parcel2.writeInt(zZzd ? 1 : 0);
                        break;
                    case 6:
                        zze();
                        parcel2.writeNoException();
                        break;
                    case 7:
                        zzf();
                        parcel2.writeNoException();
                        break;
                    case 8:
                        zzg();
                        parcel2.writeNoException();
                        break;
                    case 9:
                        lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                        zzbfh.zzh(parcel);
                        zzh(lp4VarF);
                        parcel2.writeNoException();
                        break;
                    case 10:
                        lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                        zzbfh.zzh(parcel);
                        zzi(lp4VarF2);
                        parcel2.writeNoException();
                        break;
                    case 11:
                        lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                        zzbfh.zzh(parcel);
                        zzj(lp4VarF3);
                        parcel2.writeNoException();
                        break;
                    case 12:
                        String strZzk = zzk();
                        parcel2.writeNoException();
                        parcel2.writeString(strZzk);
                        break;
                    case 13:
                        String string = parcel.readString();
                        zzbfh.zzh(parcel);
                        zzl(string);
                        parcel2.writeNoException();
                        break;
                    case 14:
                        com.google.android.gms.ads.internal.client.zzby zzbyVarZza = com.google.android.gms.ads.internal.client.zzbx.zza(parcel.readStrongBinder());
                        zzbfh.zzh(parcel);
                        zzm(zzbyVarZza);
                        parcel2.writeNoException();
                        break;
                    case 15:
                        Bundle bundleZzn = zzn();
                        parcel2.writeNoException();
                        zzbfh.zzd(parcel2, bundleZzn);
                        break;
                    case 16:
                        IBinder strongBinder2 = parcel.readStrongBinder();
                        if (strongBinder2 != null) {
                            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                            zzccuVar = iInterfaceQueryLocalInterface2 instanceof zzccu ? (zzccu) iInterfaceQueryLocalInterface2 : new zzccu(strongBinder2);
                        }
                        zzbfh.zzh(parcel);
                        zzt(zzccuVar);
                        parcel2.writeNoException();
                        break;
                    case 17:
                        parcel.readString();
                        zzbfh.zzh(parcel);
                        parcel2.writeNoException();
                        break;
                    case 18:
                        lp4 lp4VarF4 = vb7.F(parcel.readStrongBinder());
                        zzbfh.zzh(parcel);
                        zzo(lp4VarF4);
                        parcel2.writeNoException();
                        break;
                    case 19:
                        String string2 = parcel.readString();
                        zzbfh.zzh(parcel);
                        zzp(string2);
                        parcel2.writeNoException();
                        break;
                    case 20:
                        boolean zZzr = zzr();
                        parcel2.writeNoException();
                        int i5 = zzbfh.zza;
                        parcel2.writeInt(zZzr ? 1 : 0);
                        break;
                    case 21:
                        com.google.android.gms.ads.internal.client.zzdx zzdxVarZzs = zzs();
                        parcel2.writeNoException();
                        zzbfh.zze(parcel2, zzdxVarZzs);
                        break;
                    default:
                        return false;
                }
            } else {
                boolean zZza = zzbfh.zza(parcel);
                zzbfh.zzh(parcel);
                zzq(zZza);
                parcel2.writeNoException();
            }
        } else {
            zzb();
            parcel2.writeNoException();
        }
        return true;
    }
}
