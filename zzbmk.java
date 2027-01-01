package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbmk {
    private static final AtomicReference zza = new AtomicReference();
    private static final AtomicReference zzb = new AtomicReference();

    static {
        new AtomicBoolean();
    }

    public static zzbmi zza() {
        return (zzbmi) zza.get();
    }

    public static zzbmj zzb() {
        return (zzbmj) zzb.get();
    }

    public static void zzc(zzbmi zzbmiVar) {
        zza.set(zzbmiVar);
    }
}
