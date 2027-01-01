package com.google.android.gms.ads.internal.util;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbfh;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbn extends zzbfg implements zzbo {
    public zzbn() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
            String string = parcel.readString();
            String string2 = parcel.readString();
            zzbfh.zzh(parcel);
            boolean zZze = zze(lp4VarF, string, string2);
            parcel2.writeNoException();
            parcel2.writeInt(zZze ? 1 : 0);
        } else if (i2 == 2) {
            lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
            zzbfh.zzh(parcel);
            zzf(lp4VarF2);
            parcel2.writeNoException();
        } else {
            if (i2 != 3) {
                return false;
            }
            lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
            com.google.android.gms.ads.internal.offline.buffering.zza zzaVar = (com.google.android.gms.ads.internal.offline.buffering.zza) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.offline.buffering.zza.CREATOR);
            zzbfh.zzh(parcel);
            boolean zZzg = zzg(lp4VarF3, zzaVar);
            parcel2.writeNoException();
            parcel2.writeInt(zZzg ? 1 : 0);
        }
        return true;
    }
}
