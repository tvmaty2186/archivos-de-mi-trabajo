package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzgtc extends zzbfg implements zzgtd {
    public zzgtc() {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            Bundle bundle = (Bundle) zzbfh.zzb(parcel, Bundle.CREATOR);
            zzbfh.zzh(parcel);
            zza(bundle);
        } else {
            if (i2 != 2) {
                return false;
            }
            zzbfh.zza(parcel);
            zzbfh.zza(parcel);
            zzbfh.zzh(parcel);
        }
        return true;
    }
}
