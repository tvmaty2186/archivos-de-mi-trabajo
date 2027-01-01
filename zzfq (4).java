package com.google.android.gms.internal.pal;

import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzfq extends zzfk implements zzfr {
    public zzfq() {
        super("com.google.android.gms.ads.adshield.internal.IAdShieldClient");
    }

    @Override // com.google.android.gms.internal.pal.zzfk
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                parcel2.writeNoException();
                parcel2.writeString(zzj());
                return true;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                zzfl.zzb(parcel);
                zzn(string, string2);
                parcel2.writeNoException();
                return true;
            case 3:
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                zzfl.zzb(parcel);
                boolean zZzp = zzp(lp4VarF);
                parcel2.writeNoException();
                zzfl.zzc(parcel2, zZzp);
                return true;
            case 4:
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                zzfl.zzb(parcel);
                boolean zZzq = zzq(lp4VarF2);
                parcel2.writeNoException();
                zzfl.zzc(parcel2, zZzq);
                return true;
            case 5:
                String string3 = parcel.readString();
                zzfl.zzb(parcel);
                zzo(string3);
                parcel2.writeNoException();
                return true;
            case 6:
                lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF4 = vb7.F(parcel.readStrongBinder());
                zzfl.zzb(parcel);
                lp4 lp4VarZzd = zzd(lp4VarF3, lp4VarF4);
                parcel2.writeNoException();
                zzfl.zze(parcel2, lp4VarZzd);
                return true;
            case 7:
                lp4 lp4VarF5 = vb7.F(parcel.readStrongBinder());
                zzfl.zzb(parcel);
                String strZzf = zzf(lp4VarF5);
                parcel2.writeNoException();
                parcel2.writeString(strZzf);
                return true;
            case 8:
                lp4 lp4VarF6 = vb7.F(parcel.readStrongBinder());
                String string4 = parcel.readString();
                zzfl.zzb(parcel);
                String strZze = zze(lp4VarF6, string4);
                parcel2.writeNoException();
                parcel2.writeString(strZze);
                return true;
            case 9:
                lp4 lp4VarF7 = vb7.F(parcel.readStrongBinder());
                zzfl.zzb(parcel);
                zzl(lp4VarF7);
                parcel2.writeNoException();
                return true;
            case 10:
                lp4 lp4VarF8 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF9 = vb7.F(parcel.readStrongBinder());
                zzfl.zzb(parcel);
                lp4 lp4VarZzc = zzc(lp4VarF8, lp4VarF9);
                parcel2.writeNoException();
                zzfl.zze(parcel2, lp4VarZzc);
                return true;
            case 11:
                String string5 = parcel.readString();
                boolean zZzf = zzfl.zzf(parcel);
                zzfl.zzb(parcel);
                boolean zZzr = zzr(string5, zZzf);
                parcel2.writeNoException();
                zzfl.zzc(parcel2, zZzr);
                return true;
            case 12:
                lp4 lp4VarF10 = vb7.F(parcel.readStrongBinder());
                byte[] bArrCreateByteArray = parcel.createByteArray();
                zzfl.zzb(parcel);
                String strZzg = zzg(lp4VarF10, bArrCreateByteArray);
                parcel2.writeNoException();
                parcel2.writeString(strZzg);
                return true;
            case 13:
                lp4 lp4VarF11 = vb7.F(parcel.readStrongBinder());
                zzfl.zzb(parcel);
                String strZzi = zzi(lp4VarF11);
                parcel2.writeNoException();
                parcel2.writeString(strZzi);
                return true;
            case 14:
                lp4 lp4VarF12 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF13 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF14 = vb7.F(parcel.readStrongBinder());
                zzfl.zzb(parcel);
                String strZzk = zzk(lp4VarF12, lp4VarF13, lp4VarF14);
                parcel2.writeNoException();
                parcel2.writeString(strZzk);
                return true;
            case 15:
                lp4 lp4VarF15 = vb7.F(parcel.readStrongBinder());
                zzfl.zzb(parcel);
                zzm(lp4VarF15);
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
                zzfl.zzb(parcel);
                String strZzh = zzh(lp4VarF16, lp4VarF17, lp4VarF18, lp4VarF19);
                parcel2.writeNoException();
                parcel2.writeString(strZzh);
                return true;
            case 18:
                parcel2.writeNoException();
                zzfl.zzc(parcel2, true);
                return true;
            case 19:
                parcel2.writeNoException();
                zzfl.zzc(parcel2, true);
                return true;
            case 20:
                int iZzb = zzb();
                parcel2.writeNoException();
                parcel2.writeInt(iZzb);
                return true;
        }
    }
}
