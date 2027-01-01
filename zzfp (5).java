package com.google.android.gms.internal.pal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfp extends zzfj implements zzfr {
    public zzfp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.adshield.internal.IAdShieldClient");
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final int zzb() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final lp4 zzc(lp4 lp4Var, lp4 lp4Var2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final lp4 zzd(lp4 lp4Var, lp4 lp4Var2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zze(lp4 lp4Var, String str) throws RemoteException {
        Parcel parcelZza = zza();
        zzfl.zze(parcelZza, lp4Var);
        parcelZza.writeString("");
        Parcel parcelZzt = zzt(8, parcelZza);
        String string = parcelZzt.readString();
        parcelZzt.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zzf(lp4 lp4Var) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zzg(lp4 lp4Var, byte[] bArr) throws RemoteException {
        Parcel parcelZza = zza();
        zzfl.zze(parcelZza, lp4Var);
        parcelZza.writeByteArray(null);
        Parcel parcelZzt = zzt(12, parcelZza);
        String string = parcelZzt.readString();
        parcelZzt.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zzh(lp4 lp4Var, lp4 lp4Var2, lp4 lp4Var3, lp4 lp4Var4) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zzi(lp4 lp4Var) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zzj() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zzk(lp4 lp4Var, lp4 lp4Var2, lp4 lp4Var3) throws RemoteException {
        Parcel parcelZza = zza();
        zzfl.zze(parcelZza, lp4Var);
        zzfl.zze(parcelZza, lp4Var2);
        zzfl.zze(parcelZza, lp4Var3);
        Parcel parcelZzt = zzt(14, parcelZza);
        String string = parcelZzt.readString();
        parcelZzt.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final void zzl(lp4 lp4Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzfl.zze(parcelZza, lp4Var);
        zzu(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final void zzm(lp4 lp4Var) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final void zzn(String str, String str2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final void zzo(String str) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final boolean zzp(lp4 lp4Var) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final boolean zzq(lp4 lp4Var) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final boolean zzr(String str, boolean z) throws RemoteException {
        throw null;
    }
}
