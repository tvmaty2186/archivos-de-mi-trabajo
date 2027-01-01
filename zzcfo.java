package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.k5c;
import defpackage.lp4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcfo extends zzbff implements zzcfq {
    public zzcfo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zze(lp4 lp4Var, zzcfu zzcfuVar, zzcfn zzcfnVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzcfuVar);
        zzbfh.zze(parcelZzda, zzcfnVar);
        zzdc(1, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzf(lp4 lp4Var) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzg(List list, lp4 lp4Var, zzcau zzcauVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzh(List list, lp4 lp4Var, zzcau zzcauVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzi(zzcax zzcaxVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzj(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(8, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzk(List list, lp4 lp4Var, zzcau zzcauVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzl(List list, lp4 lp4Var, zzcau zzcauVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final lp4 zzm(lp4 lp4Var, lp4 lp4Var2, String str, lp4 lp4Var3) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, lp4Var2);
        parcelZzda.writeString(str);
        zzbfh.zze(parcelZzda, lp4Var3);
        return k5c.e(zzdb(11, parcelZzda));
    }
}
