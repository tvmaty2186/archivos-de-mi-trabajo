package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import defpackage.r43;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgbu {
    final zzgbx zza;
    final boolean zzb;

    private zzgbu(zzgbx zzgbxVar) {
        this.zza = zzgbxVar;
        this.zzb = zzgbxVar != null;
    }

    public static zzgbu zzb(Context context, String str, String str2) {
        zzgbx zzgbvVar;
        try {
            try {
                try {
                    IBinder iBinderB = r43.c(context, r43.b, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderB == null) {
                        zzgbvVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        zzgbvVar = iInterfaceQueryLocalInterface instanceof zzgbx ? (zzgbx) iInterfaceQueryLocalInterface : new zzgbv(iBinderB);
                    }
                    zzgbvVar.zzj(new vb7(context), str, null);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new zzgbu(zzgbvVar);
                } catch (Exception e) {
                    throw new zzgax(e);
                }
            } catch (RemoteException | zzgax | NullPointerException | SecurityException unused) {
                return new zzgbu(new zzgby());
            }
        } catch (Exception e2) {
            throw new zzgax(e2);
        }
    }

    public static zzgbu zzc() {
        return new zzgbu(new zzgby());
    }

    public final zzgbt zza(byte[] bArr) {
        return new zzgbt(this, bArr, null);
    }
}
