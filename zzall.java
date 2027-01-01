package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzall {
    public static int zza(long j, long j2) {
        if (j <= 0 || j2 <= 0) {
            return -2147483647;
        }
        long jZzw = zzfq.zzw(j, 8000000L, j2, RoundingMode.HALF_UP);
        if (jZzw <= 0 || jZzw > 2147483647L) {
            return -2147483647;
        }
        return (int) jZzw;
    }
}
