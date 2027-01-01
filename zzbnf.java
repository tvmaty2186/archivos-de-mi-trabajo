package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbnf extends zzbfg implements zzbng {
    public zzbnf() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    public static zzbng zzg(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        return iInterfaceQueryLocalInterface instanceof zzbng ? (zzbng) iInterfaceQueryLocalInterface : new zzbne(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                lp4 lp4VarZza = zza();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, lp4VarZza);
                return true;
            case 2:
                Uri uriZzb = zzb();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, uriZzb);
                return true;
            case 3:
                double dZzc = zzc();
                parcel2.writeNoException();
                parcel2.writeDouble(dZzc);
                return true;
            case 4:
                int iZzd = zzd();
                parcel2.writeNoException();
                parcel2.writeInt(iZzd);
                return true;
            case 5:
                int iZze = zze();
                parcel2.writeNoException();
                parcel2.writeInt(iZze);
                return true;
            case 6:
                Map mapZzf = zzf();
                parcel2.writeNoException();
                parcel2.writeMap(mapZzf);
                return true;
            default:
                return false;
        }
    }
}
