package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbwl extends zzbfg implements zzbwm {
    public zzbwl() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static zzbwm zzdS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        return iInterfaceQueryLocalInterface instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface : new zzbwk(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbfg
    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        switch (i2) {
            case 1:
                zze();
                break;
            case 2:
                zzf();
                break;
            case 3:
                int i4 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzg(i4);
                break;
            case 4:
                zzh();
                break;
            case 5:
                zzi();
                break;
            case 6:
                zzj();
                break;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
                }
                zzbfh.zzh(parcel);
                break;
            case 8:
                zzk();
                break;
            case 9:
                String string = parcel.readString();
                String string2 = parcel.readString();
                zzbfh.zzh(parcel);
                zzl(string, string2);
                break;
            case 10:
                zzbnw.zza(parcel.readStrongBinder());
                parcel.readString();
                zzbfh.zzh(parcel);
                break;
            case 11:
                zzn();
                break;
            case 12:
                parcel.readString();
                zzbfh.zzh(parcel);
                break;
            case 13:
                zzo();
                break;
            case 14:
                zzcdf zzcdfVar = (zzcdf) zzbfh.zzb(parcel, zzcdf.CREATOR);
                zzbfh.zzh(parcel);
                zzp(zzcdfVar);
                break;
            case 15:
                zzq();
                break;
            case 16:
                zzcdj zzcdjVarZza = zzcdi.zza(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                zzr(zzcdjVarZza);
                break;
            case 17:
                int i5 = parcel.readInt();
                zzbfh.zzh(parcel);
                zzs(i5);
                break;
            case 18:
                zzt();
                break;
            case 19:
                zzbfh.zzh(parcel);
                break;
            case 20:
                zzu();
                break;
            case 21:
                String string3 = parcel.readString();
                zzbfh.zzh(parcel);
                zzv(string3);
                break;
            case 22:
                int i6 = parcel.readInt();
                String string4 = parcel.readString();
                zzbfh.zzh(parcel);
                zzw(i6, string4);
                break;
            case 23:
                com.google.android.gms.ads.internal.client.zze zzeVar = (com.google.android.gms.ads.internal.client.zze) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
                zzbfh.zzh(parcel);
                zzx(zzeVar);
                break;
            case 24:
                com.google.android.gms.ads.internal.client.zze zzeVar2 = (com.google.android.gms.ads.internal.client.zze) zzbfh.zzb(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
                zzbfh.zzh(parcel);
                zzy(zzeVar2);
                break;
            case 25:
                zzz();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
