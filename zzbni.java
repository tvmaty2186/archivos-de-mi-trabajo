package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.k5c;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbni extends zzbff implements zzbnk {
    public zzbni(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zza(String str, lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(1, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final lp4 zzb(String str) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        return k5c.e(zzdb(2, parcelZzda));
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzc(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(3, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzd() throws RemoteException {
        zzdc(4, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzdC(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(6, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzdD(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(9, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzdE(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(7, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzdF(zzbnd zzbndVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, zzbndVar);
        zzdc(8, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zze(lp4 lp4Var, int i2) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        parcelZzda.writeInt(i2);
        zzdc(5, parcelZzda);
    }
}
