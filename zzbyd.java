package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbyd extends zzbff implements zzbyf {
    public zzbyd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zze(lp4 lp4Var, String str, Bundle bundle, Bundle bundle2, com.google.android.gms.ads.internal.client.zzr zzrVar, zzbyi zzbyiVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        parcelZzda.writeString(str);
        zzbfh.zzc(parcelZzda, bundle);
        zzbfh.zzc(parcelZzda, bundle2);
        zzbfh.zzc(parcelZzda, zzrVar);
        zzbfh.zze(parcelZzda, zzbyiVar);
        zzdc(1, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final zzbyu zzf() throws RemoteException {
        Parcel parcelZzdb = zzdb(2, zzda());
        zzbyu zzbyuVar = (zzbyu) zzbfh.zzb(parcelZzdb, zzbyu.CREATOR);
        parcelZzdb.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final zzbyu zzg() throws RemoteException {
        Parcel parcelZzdb = zzdb(3, zzda());
        zzbyu zzbyuVar = (zzbyu) zzbfh.zzb(parcelZzdb, zzbyu.CREATOR);
        parcelZzdb.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final com.google.android.gms.ads.internal.client.zzea zzh() throws RemoteException {
        Parcel parcelZzdb = zzdb(5, zzda());
        com.google.android.gms.ads.internal.client.zzea zzeaVarZza = com.google.android.gms.ads.internal.client.zzdz.zza(parcelZzdb.readStrongBinder());
        parcelZzdb.recycle();
        return zzeaVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzi(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxt zzbxtVar, zzbwm zzbwmVar, com.google.android.gms.ads.internal.client.zzr zzrVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zzc(parcelZzda, zzmVar);
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzbxtVar);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzbfh.zzc(parcelZzda, zzrVar);
        zzdc(13, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzj(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxw zzbxwVar, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zzc(parcelZzda, zzmVar);
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzbxwVar);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(14, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final boolean zzk(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        Parcel parcelZzdb = zzdb(15, parcelZzda);
        boolean zZza = zzbfh.zza(parcelZzdb);
        parcelZzdb.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzl(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbyc zzbycVar, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zzc(parcelZzda, zzmVar);
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzbycVar);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(16, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final boolean zzm(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        Parcel parcelZzdb = zzdb(17, parcelZzda);
        boolean zZza = zzbfh.zza(parcelZzdb);
        parcelZzdb.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzn(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxz zzbxzVar, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zzc(parcelZzda, zzmVar);
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzbxzVar);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(18, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzo(String str) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        zzdc(19, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzp(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbyc zzbycVar, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zzc(parcelZzda, zzmVar);
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzbycVar);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(20, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzq(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxt zzbxtVar, zzbwm zzbwmVar, com.google.android.gms.ads.internal.client.zzr zzrVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zzc(parcelZzda, zzmVar);
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzbxtVar);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzbfh.zzc(parcelZzda, zzrVar);
        zzdc(21, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzr(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxz zzbxzVar, zzbwm zzbwmVar, zzbmv zzbmvVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zzc(parcelZzda, zzmVar);
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzbxzVar);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzbfh.zzc(parcelZzda, zzbmvVar);
        zzdc(22, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzs(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxq zzbxqVar, zzbwm zzbwmVar) throws RemoteException {
        Parcel parcelZzda = zzda();
        parcelZzda.writeString(str);
        parcelZzda.writeString(str2);
        zzbfh.zzc(parcelZzda, zzmVar);
        zzbfh.zze(parcelZzda, lp4Var);
        zzbfh.zze(parcelZzda, zzbxqVar);
        zzbfh.zze(parcelZzda, zzbwmVar);
        zzdc(23, parcelZzda);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final boolean zzt(lp4 lp4Var) throws RemoteException {
        Parcel parcelZzda = zzda();
        zzbfh.zze(parcelZzda, lp4Var);
        Parcel parcelZzdb = zzdb(24, parcelZzda);
        boolean zZza = zzbfh.zza(parcelZzdb);
        parcelZzdb.recycle();
        return zZza;
    }
}
