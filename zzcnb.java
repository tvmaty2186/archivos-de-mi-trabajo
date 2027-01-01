package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcnb implements Runnable {
    private final WeakReference zza;

    public zzcnb(zzcnc zzcncVar) {
        this.zza = new WeakReference(zzcncVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcnc zzcncVar = (zzcnc) this.zza.get();
        if (zzcncVar != null) {
            zzcncVar.zzI();
        }
    }
}
