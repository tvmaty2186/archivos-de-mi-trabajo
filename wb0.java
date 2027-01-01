package defpackage;

import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wb0 {
    public static long a(int i2, int i3, int i4) {
        return Math.min(i4, i3 + ((int) Random.Default.nextDouble(((double) ((int) Math.min(i4, Math.pow(2.0d, Math.min(i2, 31)) * ((double) i3)))) + 1.0d)));
    }

    public static long b(int i2, long j, long j2) {
        long jNextDouble = (long) Random.Default.nextDouble(Math.min(j2, Math.pow(2.0d, Math.min(i2, 31)) * j) + 1.0d);
        return Math.min(j2, jNextDouble <= Long.MAX_VALUE - j ? j + jNextDouble : Long.MAX_VALUE);
    }
}
