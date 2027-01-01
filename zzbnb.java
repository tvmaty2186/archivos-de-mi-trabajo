package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.k5c;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbnb extends zzbff implements zzbnd {
    public zzbnb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final float zze() throws RemoteException {
        Parcel parcelZzdb = zzdb(2, zzda());
        float f = parcelZzdb.readFloat();
        parcelZzdb.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final void zzf(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(3, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final lp4 zzg() throws RemoteException {
        return k5c.e(zzdb(4, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final float zzh() throws RemoteException {
        Parcel parcelZzdb = zzdb(5, zzda());
        float f = parcelZzdb.readFloat();
        parcelZzdb.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final float zzi() throws RemoteException {
        Parcel parcelZzdb = zzdb(6, zzda());
        float f = parcelZzdb.readFloat();
        parcelZzdb.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final com.google.android.gms.ads.internal.client.zzea zzj() throws RemoteException {
        Parcel parcelZzdb = zzdb(7, zzda());
        com.google.android.gms.ads.internal.client.zzea zzeaVarZza = com.google.android.gms.ads.internal.client.zzdz.zza(parcelZzdb.readStrongBinder());
        parcelZzdb.recycle();
        return zzeaVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final boolean zzk() throws RemoteException {
        Parcel parcelZzdb = zzdb(8, zzda());
        boolean zZza = zzbfh.zza(parcelZzdb);
        parcelZzdb.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final boolean zzl() throws RemoteException {
        Parcel parcelZzdb = zzdb(10, zzda());
        boolean zZza = zzbfh.zza(parcelZzdb);
        parcelZzdb.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final void zzm(zzbol zzbolVar) throws RemoteException {
        throw null;
    }
}
