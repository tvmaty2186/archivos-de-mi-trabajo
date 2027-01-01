package com.google.ads.interactivemedia.v3.internal;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zztb extends zzta {
    private static final AtomicIntegerFieldUpdater zza;

    static {
        AtomicReferenceFieldUpdater.newUpdater(zztd.class, Set.class, "seenExceptionsField");
        zza = AtomicIntegerFieldUpdater.newUpdater(zztd.class, "remainingField");
    }

    public /* synthetic */ zztb(byte[] bArr) {
        super(null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzta
    public final int zza(zztd zztdVar) {
        return zza.decrementAndGet(zztdVar);
    }

    private zztb() {
        throw null;
    }
}
