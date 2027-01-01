package com.google.android.gms.ads.internal.client.hsdp;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.ads.zzbff;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbfh;
import defpackage.lp4;
import defpackage.vb7;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface IHsdpDeepLinkServiceWrapper extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class Stub extends zzbfg implements IHsdpDeepLinkServiceWrapper {

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static class Proxy extends zzbff implements IHsdpDeepLinkServiceWrapper {
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
            public void endSession(@NonNull lp4 lp4Var, @NonNull String str) throws RemoteException {
                Parcel parcelZzda = zzda();
                zzbfh.zze(parcelZzda, lp4Var);
                parcelZzda.writeString(str);
                zzdc(2, parcelZzda);
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
            public void open(@NonNull lp4 lp4Var, @NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z, @NonNull IHsdpServiceCallback iHsdpServiceCallback) throws RemoteException {
                Parcel parcelZzda = zzda();
                zzbfh.zze(parcelZzda, lp4Var);
                parcelZzda.writeString(str);
                parcelZzda.writeString(str2);
                zzbfh.zzc(parcelZzda, bundle);
                parcelZzda.writeInt(z ? 1 : 0);
                zzbfh.zze(parcelZzda, iHsdpServiceCallback);
                zzdc(3, parcelZzda);
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
            public void prewarm(@NonNull lp4 lp4Var, @NonNull List<Bundle> list, @NonNull IHsdpPrewarmServiceCallback iHsdpPrewarmServiceCallback) throws RemoteException {
                Parcel parcelZzda = zzda();
                zzbfh.zze(parcelZzda, lp4Var);
                parcelZzda.writeTypedList(list);
                zzbfh.zze(parcelZzda, iHsdpPrewarmServiceCallback);
                zzdc(1, parcelZzda);
            }
        }

        public Stub() {
            super("com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
        }

        @NonNull
        public static IHsdpDeepLinkServiceWrapper asInterface(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
            return iInterfaceQueryLocalInterface instanceof IHsdpDeepLinkServiceWrapper ? (IHsdpDeepLinkServiceWrapper) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.gms.internal.ads.zzbfg
        public boolean dispatchTransaction(int i2, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1) {
                lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                IHsdpPrewarmServiceCallback iHsdpPrewarmServiceCallbackAsInterface = IHsdpPrewarmServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                prewarm(lp4VarF, arrayListCreateTypedArrayList, iHsdpPrewarmServiceCallbackAsInterface);
            } else if (i2 == 2) {
                lp4 lp4VarF2 = vb7.F(parcel.readStrongBinder());
                String string = parcel.readString();
                zzbfh.zzh(parcel);
                endSession(lp4VarF2, string);
            } else {
                if (i2 != 3) {
                    return false;
                }
                lp4 lp4VarF3 = vb7.F(parcel.readStrongBinder());
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                Bundle bundle = (Bundle) zzbfh.zzb(parcel, Bundle.CREATOR);
                boolean zZza = zzbfh.zza(parcel);
                IHsdpServiceCallback iHsdpServiceCallbackAsInterface = IHsdpServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                zzbfh.zzh(parcel);
                open(lp4VarF3, string2, string3, bundle, zZza, iHsdpServiceCallbackAsInterface);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void endSession(@NonNull lp4 lp4Var, @NonNull String str) throws RemoteException;

    void open(@NonNull lp4 lp4Var, @NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z, @NonNull IHsdpServiceCallback iHsdpServiceCallback) throws RemoteException;

    void prewarm(@NonNull lp4 lp4Var, @NonNull List<Bundle> list, @NonNull IHsdpPrewarmServiceCallback iHsdpPrewarmServiceCallback) throws RemoteException;
}
