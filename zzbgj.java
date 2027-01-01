package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbgj implements Runnable {
    final /* synthetic */ zzbgk zza;

    public zzbgj(zzbgk zzbgkVar) {
        Objects.requireNonNull(zzbgkVar);
        this.zza = zzbgkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbgk zzbgkVar = this.zza;
        synchronized (zzbgkVar.zzf()) {
            if (zzbgkVar.zzg().get() && zzbgkVar.zzh()) {
                zzbgkVar.zzg().set(false);
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("App went background");
                Iterator it = zzbgkVar.zzi().iterator();
                while (it.hasNext()) {
                    try {
                        ((zzbgl) it.next()).zza(false);
                    } catch (Exception e) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
                    }
                }
            } else {
                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("App is still foreground");
            }
        }
    }
}
