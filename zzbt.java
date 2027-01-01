package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbhm;
import com.google.android.gms.internal.ads.zzbhn;
import com.google.android.gms.internal.ads.zzbkl;
import com.google.android.gms.internal.ads.zzbkm;
import com.google.android.gms.internal.ads.zzcan;
import com.google.android.gms.internal.ads.zzcao;
import com.google.android.gms.internal.ads.zzcaq;
import com.google.android.gms.internal.ads.zzcar;
import com.google.android.gms.internal.ads.zzccy;
import com.google.android.gms.internal.ads.zzccz;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzbt extends zzbfg implements zzbu {
    public zzbt() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    public static zzbu zzY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        return iInterfaceQueryLocalInterface instanceof zzbu ? (zzbu) iInterfaceQueryLocalInterface : new zzbs(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbh zzbfVar = null;
        zzcs zzcqVar = null;
        zzbk zzbiVar = null;
        zzdq zzdoVar = null;
        zzby zzbwVar = null;
        zzcp zzcpVar = null;
        zzbe zzbcVar = null;
        zzcl zzcjVar = null;
        switch (i2) {
            case 1:
                lp4 lp4VarZza = zza();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, lp4VarZza);
                return true;
            case 2:
                zzb();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzc = zzc();
                parcel2.writeNoException();
                int i4 = zzbfh.zza;
                parcel2.writeInt(zZzc ? 1 : 0);
                return true;
            case 4:
                zzm zzmVar = (zzm) zzbfh.zzb(parcel, zzm.CREATOR);
                zzbfh.zzh(parcel);
                boolean zZzd = zzd(zzmVar);
                parcel2.writeNoException();
                parcel2.writeInt(zZzd ? 1 : 0);
                return true;
            case 5:
                zze();
                parcel2.writeNoException();
                return true;
            case 6:
                zzf();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zzbfVar = iInterfaceQueryLocalInterface instanceof zzbh ? (zzbh) iInterfaceQueryLocalInterface : new zzbf(strongBinder);
                }
                zzbfh.zzh(parcel);
                zzg(zzbfVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    zzcjVar = iInterfaceQueryLocalInterface2 instanceof zzcl ? (zzcl) iInterfaceQueryLocalInterface2 : new zzcj(strongBinder2);
                }
                zzbfh.zzh(parcel);
                zzdV(zzcjVar);
                parcel2.writeNoException();
                return true;
            case 9:
                zzk();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                zzl();
                parcel2.writeNoException();
                return true;
            case 12:
                zzr zzrVarZzm = zzm();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, zzrVarZzm);
                return true;
            case 13:
                zzr zzrVar = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                zzbfh.zzh(parcel);
                zzn(zzrVar);
                parcel2.writeNoException();
                return true;
            case 14:
                zzcao zzcaoVarZza = zzcan.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzo(zzcaoVarZza);
                parcel2.writeNoException();
                return true;
            case 15:
                zzcar zzcarVarZza = zzcaq.zza(parcel.readStrongBinder());
                String string = parcel.readString();
                zzbfh.zzh(parcel);
                zzp(zzcarVarZza, string);
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case 28:
            default:
                return false;
            case 18:
                String strZzq = zzq();
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 19:
                zzbkm zzbkmVarZza = zzbkl.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzw(zzbkmVarZza);
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    zzbcVar = iInterfaceQueryLocalInterface3 instanceof zzbe ? (zzbe) iInterfaceQueryLocalInterface3 : new zzbc(strongBinder3);
                }
                zzbfh.zzh(parcel);
                zzx(zzbcVar);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    zzcpVar = iInterfaceQueryLocalInterface4 instanceof zzcp ? (zzcp) iInterfaceQueryLocalInterface4 : new zzcp(strongBinder4);
                }
                zzbfh.zzh(parcel);
                zzX(zzcpVar);
                parcel2.writeNoException();
                return true;
            case 22:
                boolean zZza = zzbfh.zza(parcel);
                zzbfh.zzh(parcel);
                zzy(zZza);
                parcel2.writeNoException();
                return true;
            case 23:
                boolean zZzA = zzA();
                parcel2.writeNoException();
                int i5 = zzbfh.zza;
                parcel2.writeInt(zZzA ? 1 : 0);
                return true;
            case 24:
                zzccz zzcczVarZza = zzccy.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzB(zzcczVarZza);
                parcel2.writeNoException();
                return true;
            case 25:
                String string2 = parcel.readString();
                zzbfh.zzh(parcel);
                zzC(string2);
                parcel2.writeNoException();
                return true;
            case 26:
                zzea zzeaVarZzE = zzE();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzeaVarZzE);
                return true;
            case 29:
                zzfw zzfwVar = (zzfw) zzbfh.zzb(parcel, zzfw.CREATOR);
                zzbfh.zzh(parcel);
                zzF(zzfwVar);
                parcel2.writeNoException();
                return true;
            case 30:
                zzee zzeeVar = (zzee) zzbfh.zzb(parcel, zzee.CREATOR);
                zzbfh.zzh(parcel);
                zzG(zzeeVar);
                parcel2.writeNoException();
                return true;
            case 31:
                String strZzt = zzt();
                parcel2.writeNoException();
                parcel2.writeString(strZzt);
                return true;
            case 32:
                zzcl zzclVarZzu = zzu();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzclVarZzu);
                return true;
            case 33:
                zzbh zzbhVarZzv = zzv();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbhVarZzv);
                return true;
            case 34:
                boolean zZza2 = zzbfh.zza(parcel);
                zzbfh.zzh(parcel);
                zzJ(zZza2);
                parcel2.writeNoException();
                return true;
            case 35:
                String strZzr = zzr();
                parcel2.writeNoException();
                parcel2.writeString(strZzr);
                return true;
            case 36:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    zzbwVar = iInterfaceQueryLocalInterface5 instanceof zzby ? (zzby) iInterfaceQueryLocalInterface5 : new zzbw(strongBinder5);
                }
                zzbfh.zzh(parcel);
                zzi(zzbwVar);
                parcel2.writeNoException();
                return true;
            case 37:
                Bundle bundleZzj = zzj();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, bundleZzj);
                return true;
            case 38:
                String string3 = parcel.readString();
                zzbfh.zzh(parcel);
                zzD(string3);
                parcel2.writeNoException();
                return true;
            case 39:
                zzx zzxVar = (zzx) zzbfh.zzb(parcel, zzx.CREATOR);
                zzbfh.zzh(parcel);
                zzH(zzxVar);
                parcel2.writeNoException();
                return true;
            case 40:
                zzbhn zzbhnVarZzd = zzbhm.zzd(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzI(zzbhnVarZzd);
                parcel2.writeNoException();
                return true;
            case 41:
                zzdx zzdxVarZzs = zzs();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzdxVarZzs);
                return true;
            case 42:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    zzdoVar = iInterfaceQueryLocalInterface6 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface6 : new zzdo(strongBinder6);
                }
                zzbfh.zzh(parcel);
                zzO(zzdoVar);
                parcel2.writeNoException();
                return true;
            case 43:
                zzm zzmVar2 = (zzm) zzbfh.zzb(parcel, zzm.CREATOR);
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    zzbiVar = iInterfaceQueryLocalInterface7 instanceof zzbk ? (zzbk) iInterfaceQueryLocalInterface7 : new zzbi(strongBinder7);
                }
                zzbfh.zzh(parcel);
                zzP(zzmVar2, zzbiVar);
                parcel2.writeNoException();
                return true;
            case 44:
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzQ(lp4VarF);
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    zzcqVar = iInterfaceQueryLocalInterface8 instanceof zzcs ? (zzcs) iInterfaceQueryLocalInterface8 : new zzcq(strongBinder8);
                }
                zzbfh.zzh(parcel);
                zzR(zzcqVar);
                parcel2.writeNoException();
                return true;
            case 46:
                boolean zZzz = zzz();
                parcel2.writeNoException();
                int i6 = zzbfh.zza;
                parcel2.writeInt(zZzz ? 1 : 0);
                return true;
            case 47:
                long jZzT = zzT();
                parcel2.writeNoException();
                parcel2.writeLong(jZzT);
                return true;
            case 48:
                long j = parcel.readLong();
                zzbfh.zzh(parcel);
                zzS(j);
                parcel2.writeNoException();
                return true;
        }
    }
}
