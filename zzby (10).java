package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzby implements Runnable {
    final /* synthetic */ zzbz zza;

    public zzby(zzbz zzbzVar) {
        Objects.requireNonNull(zzbzVar);
        this.zza = zzbzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbz zzbzVar = this.zza;
        AtomicBoolean atomicBooleanZzf = zzbzVar.zzf();
        float fZzc = zzbzVar.zzc();
        atomicBooleanZzf.set(false);
        if (((Float) zzbzVar.zze().getAndSet(Float.valueOf(fZzc))).floatValue() != fZzc) {
            zzbzVar.zzd().post(new zzbx(this, fZzc));
        }
    }
}
