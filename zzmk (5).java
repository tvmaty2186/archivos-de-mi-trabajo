package com.google.ads.interactivemedia.v3.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzmk extends zzkr implements zzmm {
    public zzmk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.signalsdk.ISignalSdkService");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzmm
    public final void zze(Bundle bundle, zzmj zzmjVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzkt.zzb(parcelZza, bundle);
        zzkt.zzc(parcelZza, zzmjVar);
        zzw(1, parcelZza);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzmm
    public final void zzf(zzmn zzmnVar, zzmh zzmhVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzkt.zzb(parcelZza, zzmnVar);
        zzkt.zzc(parcelZza, zzmhVar);
        zzw(2, parcelZza);
    }
}
