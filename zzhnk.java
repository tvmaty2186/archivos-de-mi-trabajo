package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhnk implements zzhnm {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    public zzhnk(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzhnm
    public final boolean zza() {
        return this.zza.get();
    }
}
