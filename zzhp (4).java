package com.google.android.gms.internal.pal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import defpackage.r43;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhp {

    @VisibleForTesting
    final zzhs zza;

    @VisibleForTesting
    final boolean zzb;

    private zzhp(zzhs zzhsVar) {
        this.zza = zzhsVar;
        this.zzb = zzhsVar != null;
    }

    public static zzhp zzb(Context context, String str, String str2) {
        zzhs zzhqVar;
        try {
            try {
                try {
                    IBinder iBinderB = r43.c(context, r43.b, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderB == null) {
                        zzhqVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        zzhqVar = iInterfaceQueryLocalInterface instanceof zzhs ? (zzhs) iInterfaceQueryLocalInterface : new zzhq(iBinderB);
                    }
                    zzhqVar.zze(new vb7(context), "ADSHIELD", null);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new zzhp(zzhqVar);
                } catch (Exception e) {
                    throw new zzhg(e);
                }
            } catch (Exception e2) {
                throw new zzhg(e2);
            }
        } catch (RemoteException | zzhg | NullPointerException | SecurityException unused) {
            return new zzhp(new zzht());
        }
    }

    public final zzho zza(byte[] bArr) {
        return new zzho(this, bArr, null);
    }
}
