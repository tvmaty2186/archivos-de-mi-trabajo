package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbnw extends zzbfg implements zzbnx {
    public zzbnw() {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    public static zzbnx zza(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        return iInterfaceQueryLocalInterface instanceof zzbnx ? (zzbnx) iInterfaceQueryLocalInterface : new zzbnv(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                String string = parcel.readString();
                zzbfh.zzh(parcel);
                String strZze = zze(string);
                parcel2.writeNoException();
                parcel2.writeString(strZze);
                return true;
            case 2:
                String string2 = parcel.readString();
                zzbfh.zzh(parcel);
                zzbng zzbngVarZzf = zzf(string2);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbngVarZzf);
                return true;
            case 3:
                List<String> listZzg = zzg();
                parcel2.writeNoException();
                parcel2.writeStringList(listZzg);
                return true;
            case 4:
                String strZzh = zzh();
                parcel2.writeNoException();
                parcel2.writeString(strZzh);
                return true;
            case 5:
                String string3 = parcel.readString();
                zzbfh.zzh(parcel);
                zzi(string3);
                parcel2.writeNoException();
                return true;
            case 6:
                zzj();
                parcel2.writeNoException();
                return true;
            case 7:
                com.google.android.gms.ads.internal.client.zzea zzeaVarZzk = zzk();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzeaVarZzk);
                return true;
            case 8:
                zzl();
                parcel2.writeNoException();
                return true;
            case 9:
                lp4 lp4VarZzm = zzm();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, lp4VarZzm);
                return true;
            case 10:
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                boolean zZzn = zzn(lp4VarF);
                parcel2.writeNoException();
                parcel2.writeInt(zZzn ? 1 : 0);
                return true;
            case 11:
                parcel2.writeNoException();
                int i4 = zzbfh.zza;
                parcel2.writeStrongBinder(null);
                return true;
            case 12:
                boolean zZzo = zzo();
                parcel2.writeNoException();
                int i5 = zzbfh.zza;
                parcel2.writeInt(zZzo ? 1 : 0);
                return true;
            case 13:
                boolean zZzp = zzp();
                parcel2.writeNoException();
                int i6 = zzbfh.zza;
                parcel2.writeInt(zZzp ? 1 : 0);
                return true;
            case 14:
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzq(lp4VarF2);
                parcel2.writeNoException();
                return true;
            case 15:
                zzr();
                parcel2.writeNoException();
                return true;
            case 16:
                zzbnd zzbndVarZzs = zzs();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbndVarZzs);
                return true;
            case 17:
                lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                boolean zZzt = zzt(lp4VarF3);
                parcel2.writeNoException();
                parcel2.writeInt(zZzt ? 1 : 0);
                return true;
            default:
                return false;
        }
    }
}
