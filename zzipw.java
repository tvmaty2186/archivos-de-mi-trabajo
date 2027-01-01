package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import defpackage.cz1;
import defpackage.vy1;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzipw extends cz1 {
    private final WeakReference zza;

    public zzipw(zzbks zzbksVar) {
        this.zza = new WeakReference(zzbksVar);
    }

    @Override // defpackage.cz1
    public final void onCustomTabsServiceConnected(ComponentName componentName, vy1 vy1Var) {
        zzbks zzbksVar = (zzbks) this.zza.get();
        if (zzbksVar != null) {
            zzbksVar.zzf(vy1Var);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzbks zzbksVar = (zzbks) this.zza.get();
        if (zzbksVar != null) {
            zzbksVar.zzg();
        }
    }
}
