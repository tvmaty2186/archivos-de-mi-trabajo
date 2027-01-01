package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i05 {
    public static final int[] a;

    static {
        long[] jArr = e69.a;
        int iD = e69.d(0);
        int iMax = iD > 0 ? Math.max(7, e69.c(iD)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            lz.p(jArr);
        }
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        e69.a(iMax);
        int[] iArr = new int[iMax];
        a = new int[0];
    }
}
