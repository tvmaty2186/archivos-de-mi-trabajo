package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzxk {
    private static final AtomicLong zza = new AtomicLong();

    public /* synthetic */ zzxk(zzxj zzxjVar, byte[] bArr) {
    }

    public static long zza() {
        return zza.getAndIncrement();
    }
}
