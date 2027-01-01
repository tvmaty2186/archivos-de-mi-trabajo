package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbxs extends zzbfg implements zzbxt {
    public zzbxs() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
            zzbfh.zzh(parcel);
            zze(lp4VarF);
        } else if (i2 == 2) {
            String string = parcel.readString();
            zzbfh.zzh(parcel);
            zzf(string);
        } else if (i2 == 3) {
            com.google.android.gms.ads.internal.client.zze zzeVar = (com.google.android.gms.ads.internal.client.zze) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
            zzbfh.zzh(parcel);
            zzg(zzeVar);
        } else {
            if (i2 != 4) {
                return false;
            }
            zzbwp zzbwpVarZza = zzbwo.zza(parcel.readStrongBinder());
            zzbfh.zzh(parcel);
            zzh(zzbwpVarZza);
        }
        parcel2.writeNoException();
        return true;
    }
}
