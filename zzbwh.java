package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.k5c;
import defpackage.lp4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbwh extends zzbff implements zzbwj {
    public zzbwh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzA(boolean z) throws RemoteException {
        Parcel parcelZzda = zzda();
        int i2 = zzbfh.zza;
        parcelZzda.writeInt(z ? 1 : 0);
        zzdc(25, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final com.google.android.gms.ads.internal.client.zzea zzB() throws RemoteException {
        Parcel parcelZzdb = zzdb(26, zzda());
        com.google.android.gms.ads.internal.client.zzea zzeaVarZza = com.google.android.gms.ads.internal.client.zzdz.zza(parcelZzdb.readStrongBinder());
        parcelZzdb.recycle();
        return zzeaVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbwv zzC() throws RemoteException {
        zzbwv zzbwtVar;
        Parcel parcelZzdb = zzdb(27, zzda());
        IBinder strongBinder = parcelZzdb.readStrongBinder();
        if (strongBinder == null) {
            zzbwtVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            zzbwtVar = iInterfaceQueryLocalInterface instanceof zzbwv ? (zzbwv) iInterfaceQueryLocalInterface : new zzbwt(strongBinder);
        }
        parcelZzdb.recycle();
        return zzbwtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzD(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzmVar);
        parcelZzda.writeString(str);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(28, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzE(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(30, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzF(lp4 lp4Var, zzbsx zzbsxVar, List list) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzbsxVar);
        parcelZzda.writeTypedList(list);
        zzdc(31, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzG(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzmVar);
        parcelZzda.writeString(str);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(32, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbyu zzH() throws RemoteException {
        Parcel parcelZzdb = zzdb(33, zzda());
        zzbyu zzbyuVar = (zzbyu) zzbfh.zzb(parcelZzdb, zzbyu.CREATOR);
        parcelZzdb.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbyu zzI() throws RemoteException {
        Parcel parcelZzdb = zzdb(34, zzda());
        zzbyu zzbyuVar = (zzbyu) zzbfh.zzb(parcelZzdb, zzbyu.CREATOR);
        parcelZzdb.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzJ(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzrVar);
        zzbfh.zzc(parcelZzda, zzmVar);
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(35, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbwp zzK() throws RemoteException {
        zzbwp zzbwnVar;
        Parcel parcelZzdb = zzdb(36, zzda());
        IBinder strongBinder = parcelZzdb.readStrongBinder();
        if (strongBinder == null) {
            zzbwnVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
            zzbwnVar = iInterfaceQueryLocalInterface instanceof zzbwp ? (zzbwp) iInterfaceQueryLocalInterface : new zzbwn(strongBinder);
        }
        parcelZzdb.recycle();
        return zzbwnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzL(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(37, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzM(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzmVar);
        parcelZzda.writeString(str);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(38, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzN(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(39, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbwr zzO() throws RemoteException {
        zzbwr zzbwrVar;
        Parcel parcelZzdb = zzdb(15, zzda());
        IBinder strongBinder = parcelZzdb.readStrongBinder();
        if (strongBinder == null) {
            zzbwrVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            zzbwrVar = iInterfaceQueryLocalInterface instanceof zzbwr ? (zzbwr) iInterfaceQueryLocalInterface : new zzbwr(strongBinder);
        }
        parcelZzdb.recycle();
        return zzbwrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbws zzP() throws RemoteException {
        zzbws zzbwsVar;
        Parcel parcelZzdb = zzdb(16, zzda());
        IBinder strongBinder = parcelZzdb.readStrongBinder();
        if (strongBinder == null) {
            zzbwsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            zzbwsVar = iInterfaceQueryLocalInterface instanceof zzbws ? (zzbws) iInterfaceQueryLocalInterface : new zzbws(strongBinder);
        }
        parcelZzdb.recycle();
        return zzbwsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zze(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbwm zzbwmVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final lp4 zzf() throws RemoteException {
        return k5c.e(zzdb(2, zzda()));
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzg(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbwm zzbwmVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzh() throws RemoteException {
        zzdc(4, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzi() throws RemoteException {
        zzdc(5, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzj(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzrVar);
        zzbfh.zzc(parcelZzda, zzmVar);
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(6, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzk(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzmVar);
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(7, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzl() throws RemoteException {
        zzdc(8, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzm() throws RemoteException {
        zzdc(9, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzn(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzcde zzcdeVar, String str2) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzmVar);
        parcelZzda.writeString(null);
        zzbfh.zze(parcelZzda, zzcdeVar);
        parcelZzda.writeString(str2);
        zzdc(10, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzo(com.google.android.gms.ads.internal.client.zzm zzmVar, String str) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zzc(parcelZzda, zzmVar);
        parcelZzda.writeString(str);
        zzdc(11, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzp() throws RemoteException {
        zzdc(12, zzda());
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final boolean zzq() throws RemoteException {
        Parcel parcelZzdb = zzdb(13, zzda());
        boolean zZza = zzbfh.zza(parcelZzdb);
        parcelZzdb.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzr(lp4 lp4Var, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbwm zzbwmVar, zzbmv zzbmvVar, List list) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zzc(parcelZzda, zzmVar);
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzbfh.zzc(parcelZzda, zzbmvVar);
        parcelZzda.writeStringList(list);
        zzdc(14, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final Bundle zzs() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final Bundle zzt() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final Bundle zzu() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzv(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzw(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzdc(21, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final boolean zzx() throws RemoteException {
        Parcel parcelZzdb = zzdb(22, zzda());
        boolean zZza = zzbfh.zza(parcelZzdb);
        parcelZzdb.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final void zzy(lp4 lp4Var, zzcde zzcdeVar, List list) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzcdeVar);
        parcelZzda.writeStringList(list);
        zzdc(23, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbwj
    public final zzbnx zzz() throws RemoteException {
        throw null;
    }
}
