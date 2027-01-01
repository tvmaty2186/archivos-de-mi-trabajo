package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzky extends zzks implements zzkz {
    public zzky() {
        super("com.google.android.gms.ads.adshield.internal.IAdShieldClient");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzks
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                String strZzj = zzj();
                parcel2.writeNoException();
                parcel2.writeString(strZzj);
                return true;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                zzkt.zzd(parcel);
                zzk(string, string2);
                parcel2.writeNoException();
                return true;
            case 3:
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                zzkt.zzd(parcel);
                boolean zZzl = zzl(lp4VarF);
                parcel2.writeNoException();
                parcel2.writeInt(zZzl ? 1 : 0);
                return true;
            case 4:
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                zzkt.zzd(parcel);
                boolean zZzm = zzm(lp4VarF2);
                parcel2.writeNoException();
                parcel2.writeInt(zZzm ? 1 : 0);
                return true;
            case 5:
                String string3 = parcel.readString();
                zzkt.zzd(parcel);
                zzn(string3);
                parcel2.writeNoException();
                return true;
            case 6:
                lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF4 = vb7.F(parcel.readStrongBinder());
                zzkt.zzd(parcel);
                lp4 lp4VarZzo = zzo(lp4VarF3, lp4VarF4);
                parcel2.writeNoException();
                zzkt.zzc(parcel2, lp4VarZzo);
                return true;
            case 7:
                lp4 lp4VarF5 = vb7.F(parcel.readStrongBinder());
                zzkt.zzd(parcel);
                String strZzp = zzp(lp4VarF5);
                parcel2.writeNoException();
                parcel2.writeString(strZzp);
                return true;
            case 8:
                lp4 lp4VarF6 = vb7.F(parcel.readStrongBinder());
                String string4 = parcel.readString();
                zzkt.zzd(parcel);
                String strZzr = zzr(lp4VarF6, string4);
                parcel2.writeNoException();
                parcel2.writeString(strZzr);
                return true;
            case 9:
                lp4 lp4VarF7 = vb7.F(parcel.readStrongBinder());
                zzkt.zzd(parcel);
                zzh(lp4VarF7);
                parcel2.writeNoException();
                return true;
            case 10:
                lp4 lp4VarF8 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF9 = vb7.F(parcel.readStrongBinder());
                zzkt.zzd(parcel);
                lp4 lp4VarZzs = zzs(lp4VarF8, lp4VarF9);
                parcel2.writeNoException();
                zzkt.zzc(parcel2, lp4VarZzs);
                return true;
            case 11:
                parcel.readString();
                int i4 = zzkt.zza;
                parcel.readInt();
                zzkt.zzd(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 12:
                lp4 lp4VarF10 = vb7.F(parcel.readStrongBinder());
                byte[] bArrCreateByteArray = parcel.createByteArray();
                zzkt.zzd(parcel);
                String strZzq = zzq(lp4VarF10, bArrCreateByteArray);
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 13:
                lp4 lp4VarF11 = vb7.F(parcel.readStrongBinder());
                zzkt.zzd(parcel);
                String strZze = zze(lp4VarF11);
                parcel2.writeNoException();
                parcel2.writeString(strZze);
                return true;
            case 14:
                lp4 lp4VarF12 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF13 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF14 = vb7.F(parcel.readStrongBinder());
                zzkt.zzd(parcel);
                String strZzf = zzf(lp4VarF12, lp4VarF13, lp4VarF14);
                parcel2.writeNoException();
                parcel2.writeString(strZzf);
                return true;
            case 15:
                lp4 lp4VarF15 = vb7.F(parcel.readStrongBinder());
                zzkt.zzd(parcel);
                zzg(lp4VarF15);
                parcel2.writeNoException();
                return true;
            case 16:
            default:
                return false;
            case 17:
                lp4 lp4VarF16 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF17 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF18 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF19 = vb7.F(parcel.readStrongBinder());
                zzkt.zzd(parcel);
                String strZzi = zzi(lp4VarF16, lp4VarF17, lp4VarF18, lp4VarF19);
                parcel2.writeNoException();
                parcel2.writeString(strZzi);
                return true;
            case 18:
                boolean zZzb = zzb();
                parcel2.writeNoException();
                int i5 = zzkt.zza;
                parcel2.writeInt(zZzb ? 1 : 0);
                return true;
            case 19:
                boolean zZzc = zzc();
                parcel2.writeNoException();
                int i6 = zzkt.zza;
                parcel2.writeInt(zZzc ? 1 : 0);
                return true;
            case 20:
                int iZzd = zzd();
                parcel2.writeNoException();
                parcel2.writeInt(iZzd);
                return true;
        }
    }
}
