package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbfh;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzbm extends zzbfg implements zzbn {
    public zzbm() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            zzm zzmVar = (zzm) zzbfh.zzb(parcel, zzm.CREATOR);
            zzbfh.zzh(parcel);
            zze(zzmVar);
            parcel2.writeNoException();
        } else if (i2 == 2) {
            String strZzf = zzf();
            parcel2.writeNoException();
            parcel2.writeString(strZzf);
        } else if (i2 == 3) {
            boolean zZzg = zzg();
            parcel2.writeNoException();
            int i4 = zzbfh.zza;
            parcel2.writeInt(zZzg ? 1 : 0);
        } else if (i2 == 4) {
            String strZzh = zzh();
            parcel2.writeNoException();
            parcel2.writeString(strZzh);
        } else {
            if (i2 != 5) {
                return false;
            }
            zzm zzmVar2 = (zzm) zzbfh.zzb(parcel, zzm.CREATOR);
            int i5 = parcel.readInt();
            zzbfh.zzh(parcel);
            zzi(zzmVar2, i5);
            parcel2.writeNoException();
        }
        return true;
    }
}
