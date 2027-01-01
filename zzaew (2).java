package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzaew extends RuntimeException {
    public zzaew(zzadx zzadxVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzadd zza() {
        return new zzadd(getMessage());
    }
}
