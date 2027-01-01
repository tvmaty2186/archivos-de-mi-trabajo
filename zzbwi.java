package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbwi extends zzbfg implements zzbwj {
    public zzbwi() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbwm zzbwkVar;
        zzbwm zzbwkVar2;
        zzbwm zzbwkVar3;
        zzbwm zzbwkVar4;
        zzbwm zzbwkVar5;
        zzbwm zzbwkVar6;
        zzbwm zzbwkVar7;
        zzbwm zzbwkVar8;
        zzbwm zzbwkVar9 = null;
        switch (i2) {
            case 1:
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzr zzrVar = (com.google.android.gms.ads.internal.client.zzr) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                com.google.android.gms.ads.internal.client.zzm zzmVar = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbwkVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbwkVar = iInterfaceQueryLocalInterface instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface : new zzbwk(strongBinder);
                }
                zzbfh.zzh(parcel);
                zze(lp4VarF, zzrVar, zzmVar, string, zzbwkVar);
                parcel2.writeNoException();
                return true;
            case 2:
                lp4 lp4VarZzf = zzf();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, lp4VarZzf);
                return true;
            case 3:
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar2 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    zzbwkVar2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbwkVar2 = iInterfaceQueryLocalInterface2 instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface2 : new zzbwk(strongBinder2);
                }
                zzbfh.zzh(parcel);
                zzg(lp4VarF2, zzmVar2, string2, zzbwkVar2);
                parcel2.writeNoException();
                return true;
            case 4:
                zzh();
                parcel2.writeNoException();
                return true;
            case 5:
                zzi();
                parcel2.writeNoException();
                return true;
            case 6:
                lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzr zzrVar2 = (com.google.android.gms.ads.internal.client.zzr) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                com.google.android.gms.ads.internal.client.zzm zzmVar3 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 == null) {
                    zzbwkVar3 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbwkVar3 = iInterfaceQueryLocalInterface3 instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface3 : new zzbwk(strongBinder3);
                }
                zzbfh.zzh(parcel);
                zzj(lp4VarF3, zzrVar2, zzmVar3, string3, string4, zzbwkVar3);
                parcel2.writeNoException();
                return true;
            case 7:
                lp4 lp4VarF4 = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar4 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    zzbwkVar4 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbwkVar4 = iInterfaceQueryLocalInterface4 instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface4 : new zzbwk(strongBinder4);
                }
                zzbfh.zzh(parcel);
                zzk(lp4VarF4, zzmVar4, string5, string6, zzbwkVar4);
                parcel2.writeNoException();
                return true;
            case 8:
                zzl();
                parcel2.writeNoException();
                return true;
            case 9:
                zzm();
                parcel2.writeNoException();
                return true;
            case 10:
                lp4 lp4VarF5 = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar5 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string7 = parcel.readString();
                zzcde zzcdeVarZzdT = zzcdd.zzdT(parcel.readStrongBinder());
                String string8 = parcel.readString();
                zzbfh.zzh(parcel);
                zzn(lp4VarF5, zzmVar5, string7, zzcdeVarZzdT, string8);
                parcel2.writeNoException();
                return true;
            case 11:
                com.google.android.gms.ads.internal.client.zzm zzmVar6 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string9 = parcel.readString();
                zzbfh.zzh(parcel);
                zzo(zzmVar6, string9);
                parcel2.writeNoException();
                return true;
            case 12:
                zzp();
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zZzq = zzq();
                parcel2.writeNoException();
                int i4 = zzbfh.zza;
                parcel2.writeInt(zZzq ? 1 : 0);
                return true;
            case 14:
                lp4 lp4VarF6 = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar7 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 == null) {
                    zzbwkVar5 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbwkVar5 = iInterfaceQueryLocalInterface5 instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface5 : new zzbwk(strongBinder5);
                }
                zzbmv zzbmvVar = (zzbmv) zzbfh.zzb(parcel, zzbmv.CREATOR);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                zzbfh.zzh(parcel);
                zzr(lp4VarF6, zzmVar7, string10, string11, zzbwkVar5, zzbmvVar, arrayListCreateStringArrayList);
                parcel2.writeNoException();
                return true;
            case 15:
                parcel2.writeNoException();
                int i5 = zzbfh.zza;
                parcel2.writeStrongBinder(null);
                return true;
            case 16:
                parcel2.writeNoException();
                int i6 = zzbfh.zza;
                parcel2.writeStrongBinder(null);
                return true;
            case 17:
                Bundle bundleZzs = zzs();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, bundleZzs);
                return true;
            case 18:
                Bundle bundleZzt = zzt();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, bundleZzt);
                return true;
            case 19:
                Bundle bundleZzu = zzu();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, bundleZzu);
                return true;
            case 20:
                com.google.android.gms.ads.internal.client.zzm zzmVar8 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                zzbfh.zzh(parcel);
                zzv(zzmVar8, string12, string13);
                parcel2.writeNoException();
                return true;
            case 21:
                lp4 lp4VarF7 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzw(lp4VarF7);
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                int i7 = zzbfh.zza;
                parcel2.writeInt(0);
                return true;
            case 23:
                lp4 lp4VarF8 = vb7.F(parcel.readStrongBinder());
                zzcde zzcdeVarZzdT2 = zzcdd.zzdT(parcel.readStrongBinder());
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                zzbfh.zzh(parcel);
                zzy(lp4VarF8, zzcdeVarZzdT2, arrayListCreateStringArrayList2);
                parcel2.writeNoException();
                return true;
            case 24:
                zzbnx zzbnxVarZzz = zzz();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbnxVarZzz);
                return true;
            case 25:
                boolean zZza = zzbfh.zza(parcel);
                zzbfh.zzh(parcel);
                zzA(zZza);
                parcel2.writeNoException();
                return true;
            case 26:
                com.google.android.gms.ads.internal.client.zzea zzeaVarZzB = zzB();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzeaVarZzB);
                return true;
            case 27:
                zzbwv zzbwvVarZzC = zzC();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbwvVarZzC);
                return true;
            case 28:
                lp4 lp4VarF9 = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar9 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string14 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 == null) {
                    zzbwkVar6 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbwkVar6 = iInterfaceQueryLocalInterface6 instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface6 : new zzbwk(strongBinder6);
                }
                zzbfh.zzh(parcel);
                zzD(lp4VarF9, zzmVar9, string14, zzbwkVar6);
                parcel2.writeNoException();
                return true;
            case 29:
            default:
                return false;
            case 30:
                lp4 lp4VarF10 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzE(lp4VarF10);
                parcel2.writeNoException();
                return true;
            case 31:
                lp4 lp4VarF11 = vb7.F(parcel.readStrongBinder());
                zzbsx zzbsxVarZza = zzbsw.zza(parcel.readStrongBinder());
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzbtd.CREATOR);
                zzbfh.zzh(parcel);
                zzF(lp4VarF11, zzbsxVarZza, arrayListCreateTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 32:
                lp4 lp4VarF12 = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar10 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string15 = parcel.readString();
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 == null) {
                    zzbwkVar7 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbwkVar7 = iInterfaceQueryLocalInterface7 instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface7 : new zzbwk(strongBinder7);
                }
                zzbfh.zzh(parcel);
                zzG(lp4VarF12, zzmVar10, string15, zzbwkVar7);
                parcel2.writeNoException();
                return true;
            case 33:
                zzbyu zzbyuVarZzH = zzH();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, zzbyuVarZzH);
                return true;
            case 34:
                zzbyu zzbyuVarZzI = zzI();
                parcel2.writeNoException();
                zzbfh.zzd(parcel2, zzbyuVarZzI);
                return true;
            case 35:
                lp4 lp4VarF13 = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzr zzrVar3 = (com.google.android.gms.ads.internal.client.zzr) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                com.google.android.gms.ads.internal.client.zzm zzmVar11 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 == null) {
                    zzbwkVar8 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbwkVar8 = iInterfaceQueryLocalInterface8 instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface8 : new zzbwk(strongBinder8);
                }
                zzbfh.zzh(parcel);
                zzJ(lp4VarF13, zzrVar3, zzmVar11, string16, string17, zzbwkVar8);
                parcel2.writeNoException();
                return true;
            case 36:
                zzbwp zzbwpVarZzK = zzK();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbwpVarZzK);
                return true;
            case 37:
                lp4 lp4VarF14 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzL(lp4VarF14);
                parcel2.writeNoException();
                return true;
            case 38:
                lp4 lp4VarF15 = vb7.F(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar12 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string18 = parcel.readString();
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzbwkVar9 = iInterfaceQueryLocalInterface9 instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface9 : new zzbwk(strongBinder9);
                }
                zzbfh.zzh(parcel);
                zzM(lp4VarF15, zzmVar12, string18, zzbwkVar9);
                parcel2.writeNoException();
                return true;
            case 39:
                lp4 lp4VarF16 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzN(lp4VarF16);
                parcel2.writeNoException();
                return true;
        }
    }
}
