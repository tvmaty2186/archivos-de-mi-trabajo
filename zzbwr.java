package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.k5c;
import defpackage.lp4;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbwr extends zzbff implements IInterface {
    public zzbwr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
    }

    public final String zze() throws RemoteException {
        Parcel parcelZzdb = zzdb(2, zzda());
        String string = parcelZzdb.readString();
        parcelZzdb.recycle();
        return string;
    }

    public final List zzf() throws RemoteException {
        Parcel parcelZzdb = zzdb(3, zzda());
        ArrayList arrayListZzf = zzbfh.zzf(parcelZzdb);
        parcelZzdb.recycle();
        return arrayListZzf;
    }

    public final String zzg() throws RemoteException {
        Parcel parcelZzdb = zzdb(4, zzda());
        String string = parcelZzdb.readString();
        parcelZzdb.recycle();
        return string;
    }

    public final zzbng zzh() throws RemoteException {
        Parcel parcelZzdb = zzdb(5, zzda());
        zzbng zzbngVarZzg = zzbnf.zzg(parcelZzdb.readStrongBinder());
        parcelZzdb.recycle();
        return zzbngVarZzg;
    }

    public final String zzi() throws RemoteException {
        Parcel parcelZzdb = zzdb(6, zzda());
        String string = parcelZzdb.readString();
        parcelZzdb.recycle();
        return string;
    }

    public final double zzj() throws RemoteException {
        Parcel parcelZzdb = zzdb(7, zzda());
        double d = parcelZzdb.readDouble();
        parcelZzdb.recycle();
        return d;
    }

    public final String zzk() throws RemoteException {
        Parcel parcelZzdb = zzdb(8, zzda());
        String string = parcelZzdb.readString();
        parcelZzdb.recycle();
        return string;
    }

    public final String zzl() throws RemoteException {
        Parcel parcelZzdb = zzdb(9, zzda());
        String string = parcelZzdb.readString();
        parcelZzdb.recycle();
        return string;
    }

    public final void zzm() throws RemoteException {
        zzdc(10, zzda());
    }

    public final void zzn(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(11, parcelZzda);
    }

    public final void zzo(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(12, parcelZzda);
    }

    public final boolean zzp() throws RemoteException {
        Parcel parcelZzdb = zzdb(13, zzda());
        boolean zZza = zzbfh.zza(parcelZzdb);
        parcelZzdb.recycle();
        return zZza;
    }

    public final boolean zzq() throws RemoteException {
        Parcel parcelZzdb = zzdb(14, zzda());
        boolean zZza = zzbfh.zza(parcelZzdb);
        parcelZzdb.recycle();
        return zZza;
    }

    public final Bundle zzr() throws RemoteException {
        Parcel parcelZzdb = zzdb(15, zzda());
        Bundle bundle = (Bundle) zzbfh.zzb(parcelZzdb, Bundle.CREATOR);
        parcelZzdb.recycle();
        return bundle;
    }

    public final void zzs(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(16, parcelZzda);
    }

    public final com.google.android.gms.ads.internal.client.zzea zzt() throws RemoteException {
        Parcel parcelZzdb = zzdb(17, zzda());
        com.google.android.gms.ads.internal.client.zzea zzeaVarZza = com.google.android.gms.ads.internal.client.zzdz.zza(parcelZzdb.readStrongBinder());
        parcelZzdb.recycle();
        return zzeaVarZza;
    }

    public final lp4 zzu() throws RemoteException {
        return k5c.e(zzdb(18, zzda()));
    }

    public final zzbmz zzv() throws RemoteException {
        Parcel parcelZzdb = zzdb(19, zzda());
        zzbmz zzbmzVarZzi = zzbmy.zzi(parcelZzdb.readStrongBinder());
        parcelZzdb.recycle();
        return zzbmzVarZzi;
    }

    public final lp4 zzw() throws RemoteException {
        return k5c.e(zzdb(20, zzda()));
    }

    public final lp4 zzx() throws RemoteException {
        return k5c.e(zzdb(21, zzda()));
    }

    public final void zzy(lp4 lp4Var, lp4 lp4Var2, lp4 lp4Var3) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, lp4Var2);
        zzbfh.zze(parcelZzda, lp4Var3);
        zzdc(22, parcelZzda);
    }
}
