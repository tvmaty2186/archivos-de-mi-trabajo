package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbye extends zzbfg implements zzbyf {
    public zzbye() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    public static zzbyf zza(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        return iInterfaceQueryLocalInterface instanceof zzbyf ? (zzbyf) iInterfaceQueryLocalInterface : new zzbyd(iBinder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.android.gms.internal.ads.zzbye, com.google.android.gms.internal.ads.zzbyf] */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.google.android.gms.internal.ads.zzbyc] */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.google.android.gms.internal.ads.zzbxz] */
    /* JADX WARN: Type inference failed for: r5v19, types: [com.google.android.gms.internal.ads.zzbyc] */
    /* JADX WARN: Type inference failed for: r5v21, types: [com.google.android.gms.internal.ads.zzbxt] */
    /* JADX WARN: Type inference failed for: r5v24, types: [com.google.android.gms.internal.ads.zzbxz] */
    /* JADX WARN: Type inference failed for: r5v28, types: [com.google.android.gms.internal.ads.zzbxq] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.zzbxt] */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.google.android.gms.internal.ads.zzbxw] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.google.android.gms.internal.ads.zzbyi] */
    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        IInterface zzbxoVar = null;
        if (i2 == 1) {
            lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
            String string = parcel.readString();
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) zzbfh.zzb(parcel, creator);
            Bundle bundle2 = (Bundle) zzbfh.zzb(parcel, creator);
            com.google.android.gms.ads.internal.client.zzr zzrVar = (com.google.android.gms.ads.internal.client.zzr) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
                zzbxoVar = iInterfaceQueryLocalInterface instanceof zzbyi ? (zzbyi) iInterfaceQueryLocalInterface : new zzbyg(strongBinder);
            }
            zzbfh.zzh(parcel);
            zze(lp4VarF, string, bundle, bundle2, zzrVar, zzbxoVar);
            parcel2.writeNoException();
        } else if (i2 == 2) {
            zzbyu zzbyuVarZzf = zzf();
            parcel2.writeNoException();
            zzbfh.zzd(parcel2, zzbyuVarZzf);
        } else if (i2 == 3) {
            zzbyu zzbyuVarZzg = zzg();
            parcel2.writeNoException();
            zzbfh.zzd(parcel2, zzbyuVarZzg);
        } else if (i2 == 5) {
            com.google.android.gms.ads.internal.client.zzea zzeaVarZzh = zzh();
            parcel2.writeNoException();
            zzbfh.zze(parcel2, zzeaVarZzh);
        } else if (i2 == 10) {
            vb7.F(parcel.readStrongBinder());
            zzbfh.zzh(parcel);
            parcel2.writeNoException();
        } else if (i2 != 11) {
            switch (i2) {
                case 13:
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbxoVar = iInterfaceQueryLocalInterface2 instanceof zzbxt ? (zzbxt) iInterfaceQueryLocalInterface2 : new zzbxr(strongBinder2);
                    }
                    ?? r5 = zzbxoVar;
                    zzbwm zzbwmVarZzdS = zzbwl.zzdS(parcel.readStrongBinder());
                    com.google.android.gms.ads.internal.client.zzr zzrVar2 = (com.google.android.gms.ads.internal.client.zzr) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                    zzbfh.zzh(parcel);
                    zzi(string2, string3, zzmVar, lp4VarF2, r5, zzbwmVarZzdS, zzrVar2);
                    parcel2.writeNoException();
                    break;
                case 14:
                    String string4 = parcel.readString();
                    String string5 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar2 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                    IBinder strongBinder3 = parcel.readStrongBinder();
                    if (strongBinder3 != null) {
                        IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                        zzbxoVar = iInterfaceQueryLocalInterface3 instanceof zzbxw ? (zzbxw) iInterfaceQueryLocalInterface3 : new zzbxu(strongBinder3);
                    }
                    zzbwm zzbwmVarZzdS2 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    zzj(string4, string5, zzmVar2, lp4VarF3, zzbxoVar, zzbwmVarZzdS2);
                    parcel2.writeNoException();
                    break;
                case 15:
                    lp4 lp4VarF4 = vb7.F(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    boolean zZzk = zzk(lp4VarF4);
                    parcel2.writeNoException();
                    parcel2.writeInt(zZzk ? 1 : 0);
                    break;
                case 16:
                    String string6 = parcel.readString();
                    String string7 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar3 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    lp4 lp4VarF5 = vb7.F(parcel.readStrongBinder());
                    IBinder strongBinder4 = parcel.readStrongBinder();
                    if (strongBinder4 != null) {
                        IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbxoVar = iInterfaceQueryLocalInterface4 instanceof zzbyc ? (zzbyc) iInterfaceQueryLocalInterface4 : new zzbya(strongBinder4);
                    }
                    zzbwm zzbwmVarZzdS3 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    zzl(string6, string7, zzmVar3, lp4VarF5, zzbxoVar, zzbwmVarZzdS3);
                    parcel2.writeNoException();
                    break;
                case 17:
                    lp4 lp4VarF6 = vb7.F(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    boolean zZzm = zzm(lp4VarF6);
                    parcel2.writeNoException();
                    parcel2.writeInt(zZzm ? 1 : 0);
                    break;
                case 18:
                    String string8 = parcel.readString();
                    String string9 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar4 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    lp4 lp4VarF7 = vb7.F(parcel.readStrongBinder());
                    IBinder strongBinder5 = parcel.readStrongBinder();
                    if (strongBinder5 != null) {
                        IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbxoVar = iInterfaceQueryLocalInterface5 instanceof zzbxz ? (zzbxz) iInterfaceQueryLocalInterface5 : new zzbxx(strongBinder5);
                    }
                    zzbwm zzbwmVarZzdS4 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    zzn(string8, string9, zzmVar4, lp4VarF7, zzbxoVar, zzbwmVarZzdS4);
                    parcel2.writeNoException();
                    break;
                case 19:
                    String string10 = parcel.readString();
                    zzbfh.zzh(parcel);
                    zzo(string10);
                    parcel2.writeNoException();
                    break;
                case 20:
                    String string11 = parcel.readString();
                    String string12 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar5 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    lp4 lp4VarF8 = vb7.F(parcel.readStrongBinder());
                    IBinder strongBinder6 = parcel.readStrongBinder();
                    if (strongBinder6 != null) {
                        IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbxoVar = iInterfaceQueryLocalInterface6 instanceof zzbyc ? (zzbyc) iInterfaceQueryLocalInterface6 : new zzbya(strongBinder6);
                    }
                    zzbwm zzbwmVarZzdS5 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    zzp(string11, string12, zzmVar5, lp4VarF8, zzbxoVar, zzbwmVarZzdS5);
                    parcel2.writeNoException();
                    break;
                case 21:
                    String string13 = parcel.readString();
                    String string14 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar6 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    lp4 lp4VarF9 = vb7.F(parcel.readStrongBinder());
                    IBinder strongBinder7 = parcel.readStrongBinder();
                    if (strongBinder7 != null) {
                        IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbxoVar = iInterfaceQueryLocalInterface7 instanceof zzbxt ? (zzbxt) iInterfaceQueryLocalInterface7 : new zzbxr(strongBinder7);
                    }
                    ?? r6 = zzbxoVar;
                    zzbwm zzbwmVarZzdS6 = zzbwl.zzdS(parcel.readStrongBinder());
                    com.google.android.gms.ads.internal.client.zzr zzrVar3 = (com.google.android.gms.ads.internal.client.zzr) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                    zzbfh.zzh(parcel);
                    zzq(string13, string14, zzmVar6, lp4VarF9, r6, zzbwmVarZzdS6, zzrVar3);
                    parcel2.writeNoException();
                    break;
                case 22:
                    String string15 = parcel.readString();
                    String string16 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar7 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    lp4 lp4VarF10 = vb7.F(parcel.readStrongBinder());
                    IBinder strongBinder8 = parcel.readStrongBinder();
                    if (strongBinder8 != null) {
                        IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbxoVar = iInterfaceQueryLocalInterface8 instanceof zzbxz ? (zzbxz) iInterfaceQueryLocalInterface8 : new zzbxx(strongBinder8);
                    }
                    zzbwm zzbwmVarZzdS7 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbmv zzbmvVar = (zzbmv) zzbfh.zzb(parcel, zzbmv.CREATOR);
                    zzbfh.zzh(parcel);
                    zzr(string15, string16, zzmVar7, lp4VarF10, zzbxoVar, zzbwmVarZzdS7, zzbmvVar);
                    parcel2.writeNoException();
                    break;
                case 23:
                    String string17 = parcel.readString();
                    String string18 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar8 = (com.google.android.gms.ads.internal.client.zzm) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    lp4 lp4VarF11 = vb7.F(parcel.readStrongBinder());
                    IBinder strongBinder9 = parcel.readStrongBinder();
                    if (strongBinder9 != null) {
                        IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                        zzbxoVar = iInterfaceQueryLocalInterface9 instanceof zzbxq ? (zzbxq) iInterfaceQueryLocalInterface9 : new zzbxo(strongBinder9);
                    }
                    zzbwm zzbwmVarZzdS8 = zzbwl.zzdS(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    zzs(string17, string18, zzmVar8, lp4VarF11, zzbxoVar, zzbwmVarZzdS8);
                    parcel2.writeNoException();
                    break;
                case 24:
                    lp4 lp4VarF12 = vb7.F(parcel.readStrongBinder());
                    zzbfh.zzh(parcel);
                    boolean zZzt = zzt(lp4VarF12);
                    parcel2.writeNoException();
                    parcel2.writeInt(zZzt ? 1 : 0);
                    break;
                default:
                    return false;
            }
        } else {
            parcel.createStringArray();
            zzbfh.zzh(parcel);
            parcel2.writeNoException();
        }
        return true;
    }
}
