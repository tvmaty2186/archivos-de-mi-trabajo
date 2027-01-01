package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbmv;
import com.google.android.gms.internal.ads.zzboa;
import com.google.android.gms.internal.ads.zzbob;
import com.google.android.gms.internal.ads.zzbod;
import com.google.android.gms.internal.ads.zzboe;
import com.google.android.gms.internal.ads.zzbog;
import com.google.android.gms.internal.ads.zzboh;
import com.google.android.gms.internal.ads.zzboj;
import com.google.android.gms.internal.ads.zzbok;
import com.google.android.gms.internal.ads.zzbon;
import com.google.android.gms.internal.ads.zzboo;
import com.google.android.gms.internal.ads.zzboq;
import com.google.android.gms.internal.ads.zzbor;
import com.google.android.gms.internal.ads.zzbtf;
import com.google.android.gms.internal.ads.zzbtn;
import com.google.android.gms.internal.ads.zzbto;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbp extends zzbfg implements zzbq {
    public zzbp() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        zzbh zzbfVar = null;
        zzcp zzcpVar = null;
        switch (i2) {
            case 1:
                zzbn zzbnVarZze = zze();
                parcel2.writeNoException();
                zzbfh.zze(parcel2, zzbnVarZze);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zzbfVar = iInterfaceQueryLocalInterface instanceof zzbh ? (zzbh) iInterfaceQueryLocalInterface : new zzbf(strongBinder);
                }
                zzbfh.zzh(parcel);
                zzf(zzbfVar);
                parcel2.writeNoException();
                return true;
            case 3:
                zzbob zzbobVarZza = zzboa.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzg(zzbobVarZza);
                parcel2.writeNoException();
                return true;
            case 4:
                zzboe zzboeVarZza = zzbod.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzh(zzboeVarZza);
                parcel2.writeNoException();
                return true;
            case 5:
                String string = parcel.readString();
                zzbok zzbokVarZza = zzboj.zza(parcel.readStrongBinder());
                zzboh zzbohVarZza = zzbog.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzi(string, zzbokVarZza, zzbohVarZza);
                parcel2.writeNoException();
                return true;
            case 6:
                zzbmv zzbmvVar = (zzbmv) zzbfh.zzb(parcel, zzbmv.CREATOR);
                zzbfh.zzh(parcel);
                zzj(zzbmvVar);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    zzcpVar = iInterfaceQueryLocalInterface2 instanceof zzcp ? (zzcp) iInterfaceQueryLocalInterface2 : new zzcp(strongBinder2);
                }
                zzbfh.zzh(parcel);
                zzq(zzcpVar);
                parcel2.writeNoException();
                return true;
            case 8:
                zzboo zzbooVarZza = zzbon.zza(parcel.readStrongBinder());
                zzr zzrVar = (zzr) zzbfh.zzb(parcel, zzr.CREATOR);
                zzbfh.zzh(parcel);
                zzk(zzbooVarZza, zzrVar);
                parcel2.writeNoException();
                return true;
            case 9:
                PublisherAdViewOptions publisherAdViewOptions = (PublisherAdViewOptions) zzbfh.zzb(parcel, PublisherAdViewOptions.CREATOR);
                zzbfh.zzh(parcel);
                zzl(publisherAdViewOptions);
                parcel2.writeNoException();
                return true;
            case 10:
                zzbor zzborVarZza = zzboq.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzm(zzborVarZza);
                parcel2.writeNoException();
                return true;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                zzbtf zzbtfVar = (zzbtf) zzbfh.zzb(parcel, zzbtf.CREATOR);
                zzbfh.zzh(parcel);
                zzn(zzbtfVar);
                parcel2.writeNoException();
                return true;
            case 14:
                zzbto zzbtoVarZza = zzbtn.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzo(zzbtoVarZza);
                parcel2.writeNoException();
                return true;
            case 15:
                AdManagerAdViewOptions adManagerAdViewOptions = (AdManagerAdViewOptions) zzbfh.zzb(parcel, AdManagerAdViewOptions.CREATOR);
                zzbfh.zzh(parcel);
                zzp(adManagerAdViewOptions);
                parcel2.writeNoException();
                return true;
        }
    }
}
