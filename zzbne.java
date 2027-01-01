package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.k5c;
import defpackage.lp4;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbne extends zzbff implements zzbng {
    public zzbne(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final lp4 zza() throws RemoteException {
        return k5c.e(zzdb(1, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final Uri zzb() throws RemoteException {
        Parcel parcelZzdb = zzdb(2, zzda());
        Uri uri = (Uri) zzbfh.zzb(parcelZzdb, Uri.CREATOR);
        parcelZzdb.recycle();
        return uri;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final double zzc() throws RemoteException {
        Parcel parcelZzdb = zzdb(3, zzda());
        double d = parcelZzdb.readDouble();
        parcelZzdb.recycle();
        return d;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final int zzd() throws RemoteException {
        Parcel parcelZzdb = zzdb(4, zzda());
        int i2 = parcelZzdb.readInt();
        parcelZzdb.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final int zze() throws RemoteException {
        Parcel parcelZzdb = zzdb(5, zzda());
        int i2 = parcelZzdb.readInt();
        parcelZzdb.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final Map zzf() throws RemoteException {
        Parcel parcelZzdb = zzdb(6, zzda());
        HashMap mapZzg = zzbfh.zzg(parcelZzdb);
        parcelZzdb.recycle();
        return mapZzg;
    }
}
