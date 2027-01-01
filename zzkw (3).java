package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;
import defpackage.vb7;
import defpackage.vr8;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzkw extends vr8 {
    private static final zzkw zza = new zzkw();

    private zzkw() {
        super("com.google.android.gms.ads.adshield.AdShieldCreatorImpl");
    }

    public static zzkz zza(Context context, Executor executor, zzk zzkVar) {
        zzkz zzkzVarZzb = null;
        if (zzkVar.zzd() && GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, 12800000) == 0) {
            zzkzVarZzb = zza.zzb(context, executor, zzkVar);
        }
        return zzkzVarZzb == null ? new zzkv(context, executor, zzkVar) : zzkzVarZzb;
    }

    private final zzkz zzb(Context context, Executor executor, zzk zzkVar) {
        try {
            IBinder iBinderZze = ((zzla) getRemoteCreatorInstance(context)).zze(new vb7(context), new vb7(executor), zzkVar.zzaq());
            if (iBinderZze == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderZze.queryLocalInterface("com.google.android.gms.ads.adshield.internal.IAdShieldClient");
            return iInterfaceQueryLocalInterface instanceof zzkz ? (zzkz) iInterfaceQueryLocalInterface : new zzkx(iBinderZze);
        } catch (RemoteException | RemoteCreator$RemoteCreatorException | IllegalArgumentException | LinkageError unused) {
            return null;
        }
    }

    @Override // defpackage.vr8
    public final /* synthetic */ Object getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.adshield.internal.IAdShieldCreator");
        return iInterfaceQueryLocalInterface instanceof zzla ? (zzla) iInterfaceQueryLocalInterface : new zzla(iBinder);
    }
}
