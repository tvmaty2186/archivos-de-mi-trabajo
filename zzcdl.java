package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcdl extends zzbfg implements zzcdm {
    public zzcdl() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    public static zzcdm zzs(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
        return iInterfaceQueryLocalInterface instanceof zzcdm ? (zzcdm) iInterfaceQueryLocalInterface : new zzcdk(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzcdt zzcdrVar = null;
        zzcdt zzcdrVar2 = null;
        zzcdu zzcduVar = null;
        zzcdp zzcdnVar = null;
        switch (i2) {
            case 1:
                com.google.android.gms.ads.internal.client.zzm zzmVar = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzcdrVar = iInterfaceQueryLocalInterface instanceof zzcdt ? (zzcdt) iInterfaceQueryLocalInterface : new zzcdr(strongBinder);
                }
                zzbfh.zzh(parcel);
                zzb(zzmVar, zzcdrVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    zzcdnVar = iInterfaceQueryLocalInterface2 instanceof zzcdp ? (zzcdp) iInterfaceQueryLocalInterface2 : new zzcdn(strongBinder2);
                }
                zzbfh.zzh(parcel);
                zzd(zzcdnVar);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzh = zzh();
                parcel2.writeNoException();
                int i4 = zzbfh.zza;
                parcel2.writeInt(zZzh ? 1 : 0);
                return true;
            case 4:
                String strZzi = zzi();
                parcel2.writeNoException();
                parcel2.writeString(strZzi);
                return true;
            case 5:
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zza(lp4VarF);
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    zzcduVar = iInterfaceQueryLocalInterface3 instanceof zzcdu ? (zzcdu) iInterfaceQueryLocalInterface3 : new zzcdu(strongBinder3);
                }
                zzbfh.zzh(parcel);
                zzr(zzcduVar);
                parcel2.writeNoException();
                return true;
            case 7:
                zzcea zzceaVar = (zzcea) zzbfh.zzb(parcel, zzcea.CREATOR);
                zzbfh.zzh(parcel);
                zzg(zzceaVar);
                parcel2.writeNoException();
                return true;
            case 8:
                com.google.android.gms.ads.internal.client.zzdn zzdnVarZza = com.google.android.gms.ads.internal.client.zzdm.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zze(zzdnVarZza);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle bundleZzf = zzf();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, bundleZzf);
                return true;
            case 10:
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                boolean zZza = zzbfh.zza(parcel);
                zzbfh.zzh(parcel);
                zzj(lp4VarF2, zZza);
                parcel2.writeNoException();
                return true;
            case 11:
                zzcdj zzcdjVarZzk = zzk();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzcdjVarZzk);
                return true;
            case 12:
                com.google.android.gms.ads.internal.client.zzdx zzdxVarZzl = zzl();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzdxVarZzl);
                return true;
            case 13:
                com.google.android.gms.ads.internal.client.zzdq zzdqVarZza = com.google.android.gms.ads.internal.client.zzdp.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzn(zzdqVarZza);
                parcel2.writeNoException();
                return true;
            case 14:
                com.google.android.gms.ads.internal.client.zzm zzmVar2 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzcdrVar2 = iInterfaceQueryLocalInterface4 instanceof zzcdt ? (zzcdt) iInterfaceQueryLocalInterface4 : new zzcdr(strongBinder4);
                }
                zzbfh.zzh(parcel);
                zzc(zzmVar2, zzcdrVar2);
                parcel2.writeNoException();
                return true;
            case 15:
                boolean zZza2 = zzbfh.zza(parcel);
                zzbfh.zzh(parcel);
                zzo(zZza2);
                parcel2.writeNoException();
                return true;
            case 16:
                String strZzm = zzm();
                parcel2.writeNoException();
                parcel2.writeString(strZzm);
                return true;
            case 17:
                long jZzp = zzp();
                parcel2.writeNoException();
                parcel2.writeLong(jZzp);
                return true;
            case 18:
                long j = parcel.readLong();
                zzbfh.zzh(parcel);
                zzq(j);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
