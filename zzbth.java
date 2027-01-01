package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbth extends zzbfg implements zzbti {
    public zzbth() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbtl zzbtjVar;
        if (i2 == 3) {
            com.google.android.gms.ads.internal.client.zzea zzeaVarZzb = zzb();
            parcel2.writeNoException();
            zzbfh.zze(parcel2, zzeaVarZzb);
            return true;
        }
        if (i2 == 4) {
            zzc();
            parcel2.writeNoException();
            return true;
        }
        if (i2 == 5) {
            lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                zzbtjVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                zzbtjVar = iInterfaceQueryLocalInterface instanceof zzbtl ? (zzbtl) iInterfaceQueryLocalInterface : new zzbtj(strongBinder);
            }
            zzbfh.zzh(parcel);
            zzd(lp4VarF, zzbtjVar);
            parcel2.writeNoException();
            return true;
        }
        if (i2 == 6) {
            lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
            zzbfh.zzh(parcel);
            zze(lp4VarF2);
            parcel2.writeNoException();
            return true;
        }
        if (i2 != 7) {
            return false;
        }
        zzbnd zzbndVarZzf = zzf();
        parcel2.writeNoException();
        zzbfh.zze(parcel2, zzbndVarZzf);
        return true;
    }
}
