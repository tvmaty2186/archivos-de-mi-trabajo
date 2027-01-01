package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class cwa {
    public static final long[] a = new long[37];
    public static final int[] b = new int[37];
    public static final int[] c = new int[37];

    static {
        BigInteger bigInteger = new BigInteger("10000000000000000", 16);
        for (int i2 = 2; i2 <= 36; i2++) {
            long j = i2;
            a[i2] = c94.k(-1L, j);
            b[i2] = (int) c94.A(-1L, j);
            c[i2] = bigInteger.toString(i2).length() - 1;
        }
    }
}
