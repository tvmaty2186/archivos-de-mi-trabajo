package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzcad extends zzbff implements zzcaf {
    public zzcad(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzG(int i2, String[] strArr, int[] iArr) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeInt(i2);
        parcelZzda.writeStringArray(strArr);
        parcelZzda.writeIntArray(iArr);
        zzdc(15, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzd() throws RemoteException {
        zzdc(10, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zze() throws RemoteException {
        zzdc(14, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final boolean zzf() throws RemoteException {
        Parcel parcelZzdb = zzdb(11, zzda());
        boolean zZza = zzbfh.zza(parcelZzdb);
        parcelZzdb.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzg(Bundle bundle) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zzc(parcelZzda, bundle);
        zzdc(1, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzh() throws RemoteException {
        zzdc(2, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzi() throws RemoteException {
        zzdc(3, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzj() throws RemoteException {
        zzdc(4, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzk() throws RemoteException {
        zzdc(5, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzl(int i2, int i3, Intent intent) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeInt(i2);
        parcelZzda.writeInt(i3);
        zzbfh.zzc(parcelZzda, intent);
        zzdc(12, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzm(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(13, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzn(Bundle bundle) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zzc(parcelZzda, bundle);
        Parcel parcelZzdb = zzdb(6, parcelZzda);
        if (parcelZzdb.readInt() != 0) {
            bundle.readFromParcel(parcelZzdb);
        }
        parcelZzdb.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzo() throws RemoteException {
        zzdc(7, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzp() throws RemoteException {
        zzdc(8, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzr() throws RemoteException {
        zzdc(9, zzda());
    }
}
