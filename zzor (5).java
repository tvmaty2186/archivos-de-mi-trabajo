package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import defpackage.r43;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzor {
    final zzou zza;
    final boolean zzb;

    private zzor(zzou zzouVar) {
        this.zza = zzouVar;
        this.zzb = zzouVar != null;
    }

    public static zzor zzb(Context context, String str, String str2) {
        zzou zzosVar;
        try {
            try {
                try {
                    IBinder iBinderB = r43.c(context, r43.b, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderB == null) {
                        zzosVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        zzosVar = iInterfaceQueryLocalInterface instanceof zzou ? (zzou) iInterfaceQueryLocalInterface : new zzos(iBinderB);
                    }
                    zzosVar.zzj(new vb7(context), str, null);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new zzor(zzosVar);
                } catch (Exception e) {
                    throw new zznw(e);
                }
            } catch (RemoteException | zznw | NullPointerException | SecurityException unused) {
                return new zzor(new zzov());
            }
        } catch (Exception e2) {
            throw new zznw(e2);
        }
    }

    public static zzor zzc() {
        return new zzor(new zzov());
    }

    public final zzoq zza(byte[] bArr) {
        return new zzoq(this, bArr, null);
    }
}
