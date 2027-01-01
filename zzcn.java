package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbnk;
import com.google.android.gms.internal.ads.zzbnp;
import com.google.android.gms.internal.ads.zzbrt;
import com.google.android.gms.internal.ads.zzbru;
import com.google.android.gms.internal.ads.zzbrx;
import com.google.android.gms.internal.ads.zzbwf;
import com.google.android.gms.internal.ads.zzbwg;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzcaf;
import com.google.android.gms.internal.ads.zzccw;
import com.google.android.gms.internal.ads.zzcdm;
import com.google.android.gms.internal.ads.zzcfq;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzcn extends zzbfg implements zzco {
    public zzcn() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                zzr zzrVar = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                String string = parcel.readString();
                zzbwg zzbwgVarZze = zzbwf.zze(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbu zzbuVarZza = zza(lp4VarF, zzrVar, string, zzbwgVarZze, i4);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbuVarZza);
                return true;
            case 2:
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                zzr zzrVar2 = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                String string2 = parcel.readString();
                zzbwg zzbwgVarZze2 = zzbwf.zze(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbu zzbuVarZzb = zzb(lp4VarF2, zzrVar2, string2, zzbwgVarZze2, i5);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbuVarZzb);
                return true;
            case 3:
                lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                String string3 = parcel.readString();
                zzbwg zzbwgVarZze3 = zzbwf.zze(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbq zzbqVarZzc = zzc(lp4VarF3, string3, zzbwgVarZze3, i6);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbqVarZzc);
                return true;
            case 4:
                vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                lp4 lp4VarF4 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF5 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzbnk zzbnkVarZzd = zzd(lp4VarF4, lp4VarF5);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbnkVarZzd);
                return true;
            case 6:
                lp4 lp4VarF6 = vb7.F(parcel.readStrongBinder());
                zzbwg zzbwgVarZze4 = zzbwf.zze(parcel.readStrongBinder());
                int i7 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzccw zzccwVarZze = zze(lp4VarF6, zzbwgVarZze4, i7);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzccwVarZze);
                return true;
            case 7:
                vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 8:
                lp4 lp4VarF7 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzcaf zzcafVarZzf = zzf(lp4VarF7);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzcafVarZzf);
                return true;
            case 9:
                lp4 lp4VarF8 = vb7.F(parcel.readStrongBinder());
                int i8 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzcy zzcyVarZzh = zzh(lp4VarF8, i8);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzcyVarZzh);
                return true;
            case 10:
                lp4 lp4VarF9 = vb7.F(parcel.readStrongBinder());
                zzr zzrVar3 = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                String string4 = parcel.readString();
                int i9 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbu zzbuVarZzi = zzi(lp4VarF9, zzrVar3, string4, i9);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbuVarZzi);
                return true;
            case 11:
                lp4 lp4VarF10 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF11 = vb7.F(parcel.readStrongBinder());
                lp4 lp4VarF12 = vb7.F(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzbnp zzbnpVarZzj = zzj(lp4VarF10, lp4VarF11, lp4VarF12);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbnpVarZzj);
                return true;
            case 12:
                lp4 lp4VarF13 = vb7.F(parcel.readStrongBinder());
                String string5 = parcel.readString();
                zzbwg zzbwgVarZze5 = zzbwf.zze(parcel.readStrongBinder());
                int i10 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzcdm zzcdmVarZzk = zzk(lp4VarF13, string5, zzbwgVarZze5, i10);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzcdmVarZzk);
                return true;
            case 13:
                lp4 lp4VarF14 = vb7.F(parcel.readStrongBinder());
                zzr zzrVar4 = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                String string6 = parcel.readString();
                zzbwg zzbwgVarZze6 = zzbwf.zze(parcel.readStrongBinder());
                int i11 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbu zzbuVarZzl = zzl(lp4VarF14, zzrVar4, string6, zzbwgVarZze6, i11);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbuVarZzl);
                return true;
            case 14:
                lp4 lp4VarF15 = vb7.F(parcel.readStrongBinder());
                zzbwg zzbwgVarZze7 = zzbwf.zze(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzcfq zzcfqVarZzm = zzm(lp4VarF15, zzbwgVarZze7, i12);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzcfqVarZzm);
                return true;
            case 15:
                lp4 lp4VarF16 = vb7.F(parcel.readStrongBinder());
                zzbwg zzbwgVarZze8 = zzbwf.zze(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzbzy zzbzyVarZzn = zzn(lp4VarF16, zzbwgVarZze8, i13);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbzyVarZzn);
                return true;
            case 16:
                lp4 lp4VarF17 = vb7.F(parcel.readStrongBinder());
                zzbwg zzbwgVarZze9 = zzbwf.zze(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                zzbru zzbruVarZzb = zzbrt.zzb(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzbrx zzbrxVarZzo = zzo(lp4VarF17, zzbwgVarZze9, i14, zzbruVarZzb);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbrxVarZzo);
                return true;
            case 17:
                lp4 lp4VarF18 = vb7.F(parcel.readStrongBinder());
                zzbwg zzbwgVarZze10 = zzbwf.zze(parcel.readStrongBinder());
                int i15 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzdt zzdtVarZzp = zzp(lp4VarF18, zzbwgVarZze10, i15);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzdtVarZzp);
                return true;
            case 18:
                lp4 lp4VarF19 = vb7.F(parcel.readStrongBinder());
                zzbwg zzbwgVarZze11 = zzbwf.zze(parcel.readStrongBinder());
                int i16 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzch zzchVarZzg = zzg(lp4VarF19, zzbwgVarZze11, i16);
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzchVarZzg);
                return true;
            default:
                return false;
        }
    }
}
