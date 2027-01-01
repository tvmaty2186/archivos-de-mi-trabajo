package com.google.android.gms.internal.pal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhq extends zzfj implements zzhs {
    public zzhq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.pal.zzhs
    public final void zze(lp4 lp4Var, String str, String str2) throws RemoteException {
        Parcel parcelZza = zza();
        zzfl.zze(parcelZza, lp4Var);
        parcelZza.writeString("ADSHIELD");
        parcelZza.writeString(null);
        zzu(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.pal.zzhs
    public final void zzf() throws RemoteException {
        zzu(3, zza());
    }

    @Override // com.google.android.gms.internal.pal.zzhs
    public final void zzg(int i2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        zzu(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.pal.zzhs
    public final void zzh(int[] iArr) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeIntArray(null);
        zzu(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.pal.zzhs
    public final void zzi(int i2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        zzu(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.pal.zzhs
    public final void zzj(byte[] bArr) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeByteArray(bArr);
        zzu(5, parcelZza);
    }
}
