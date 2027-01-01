package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbnt extends zzbfg implements zzbnu {
    public zzbnt() {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 2:
                lp4 lp4VarZza = zza();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, lp4VarZza);
                return true;
            case 3:
                String strZzb = zzb();
                parcel2.writeNoException();
                parcel2.writeString(strZzb);
                return true;
            case 4:
                List listZzc = zzc();
                parcel2.writeNoException();
                parcel2.writeList(listZzc);
                return true;
            case 5:
                String strZzd = zzd();
                parcel2.writeNoException();
                parcel2.writeString(strZzd);
                return true;
            case 6:
                zzbng zzbngVarZze = zze();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbngVarZze);
                return true;
            case 7:
                String strZzf = zzf();
                parcel2.writeNoException();
                parcel2.writeString(strZzf);
                return true;
            case 8:
                String strZzg = zzg();
                parcel2.writeNoException();
                parcel2.writeString(strZzg);
                return true;
            case 9:
                Bundle bundleZzh = zzh();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, bundleZzh);
                return true;
            case 10:
                zzi();
                parcel2.writeNoException();
                return true;
            case 11:
                com.google.android.gms.ads.internal.client.zzea zzeaVarZzj = zzj();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzeaVarZzj);
                return true;
            case 12:
                Bundle bundle = (Bundle) zzbfh.zzb(parcel, Bundle.CREATOR);
                zzbfh.zzh(parcel);
                zzk(bundle);
                parcel2.writeNoException();
                return true;
            case 13:
                Bundle bundle2 = (Bundle) zzbfh.zzb(parcel, Bundle.CREATOR);
                zzbfh.zzh(parcel);
                boolean zZzl = zzl(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zZzl ? 1 : 0);
                return true;
            case 14:
                Bundle bundle3 = (Bundle) zzbfh.zzb(parcel, Bundle.CREATOR);
                zzbfh.zzh(parcel);
                zzm(bundle3);
                parcel2.writeNoException();
                return true;
            case 15:
                zzbmz zzbmzVarZzn = zzn();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbmzVarZzn);
                return true;
            case 16:
                lp4 lp4VarZzo = zzo();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, lp4VarZzo);
                return true;
            case 17:
                String strZzp = zzp();
                parcel2.writeNoException();
                parcel2.writeString(strZzp);
                return true;
            default:
                return false;
        }
    }
}
