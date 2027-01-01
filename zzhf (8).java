package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzhf implements Runnable {
    final /* synthetic */ zzhg zza;

    public zzhf(zzhg zzhgVar) {
        Objects.requireNonNull(zzhgVar);
        this.zza = zzhgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzhg zzhgVar = this.zza;
        synchronized (zzhgVar.zzq()) {
            if (zzhgVar.zzr()) {
                return;
            }
            zzhgVar.zzs(true);
            try {
                zzhgVar.zzo();
            } catch (Exception e) {
                this.zza.zzp().zzc(2023, -1L, e);
            }
            zzhg zzhgVar2 = this.zza;
            synchronized (zzhgVar2.zzq()) {
                zzhgVar2.zzs(false);
            }
        }
    }
}
