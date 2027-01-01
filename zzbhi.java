package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbhi extends zzbff implements zzbhk {
    public zzbhi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final com.google.android.gms.ads.internal.client.zzbu zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzf(lp4 lp4Var, zzbhr zzbhrVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzbhrVar);
        zzdc(4, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final com.google.android.gms.ads.internal.client.zzdx zzg() throws RemoteException {
        Parcel parcelZzdb = zzdb(5, zzda());
        com.google.android.gms.ads.internal.client.zzdx zzdxVarZza = com.google.android.gms.ads.internal.client.zzdw.zza(parcelZzdb.readStrongBinder());
        parcelZzdb.recycle();
        return zzdxVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzh(boolean z) throws RemoteException {
        Parcel parcelZzda = zzda();
        int i2 = zzbfh.zza;
        parcelZzda.writeInt(z ? 1 : 0);
        zzdc(6, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzi(com.google.android.gms.ads.internal.client.zzdq zzdqVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, zzdqVar);
        zzdc(7, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final String zzj() throws RemoteException {
        Parcel parcelZzdb = zzdb(8, zzda());
        String string = parcelZzdb.readString();
        parcelZzdb.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final long zzk() throws RemoteException {
        Parcel parcelZzdb = zzdb(9, zzda());
        long j = parcelZzdb.readLong();
        parcelZzdb.recycle();
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzbhk
    public final void zzl(long j) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeLong(j);
        zzdc(10, parcelZzda);
    }
}
