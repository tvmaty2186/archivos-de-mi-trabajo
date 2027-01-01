package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbno extends zzbfg implements zzbnp {
    public zzbno() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
            zzbfh.zzh(parcel);
            zza(lp4VarF);
        } else if (i2 == 2) {
            zzb();
        } else {
            if (i2 != 3) {
                return false;
            }
            lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
            zzbfh.zzh(parcel);
            zzc(lp4VarF2);
        }
        parcel2.writeNoException();
        return true;
    }
}
