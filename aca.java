package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class aca {
    public final int a;
    public final long[] b;
    public final Object[] c;

    public aca(int i2, long[] jArr, Object[] objArr) {
        this.a = i2;
        this.b = jArr;
        this.c = objArr;
    }

    public final int a(long j) {
        int i2 = this.a - 1;
        if (i2 != -1) {
            long[] jArr = this.b;
            int i3 = 0;
            if (i2 != 0) {
                while (i3 <= i2) {
                    int i4 = (i3 + i2) >>> 1;
                    long j2 = jArr[i4] - j;
                    if (j2 < 0) {
                        i3 = i4 + 1;
                    } else {
                        if (j2 <= 0) {
                            return i4;
                        }
                        i2 = i4 - 1;
                    }
                }
                return -(i3 + 1);
            }
            long j3 = jArr[0];
            if (j3 == j) {
                return 0;
            }
            if (j3 > j) {
                return -2;
            }
        }
        return -1;
    }

    public final aca b(long j, Object obj) {
        long[] jArr;
        int i2;
        Object[] objArr = this.c;
        int i3 = 0;
        int i4 = 0;
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                i4++;
            }
        }
        int i5 = i4 + 1;
        long[] jArr2 = new long[i5];
        Object[] objArr2 = new Object[i5];
        if (i5 > 1) {
            int i6 = 0;
            while (true) {
                jArr = this.b;
                i2 = this.a;
                if (i3 >= i5 || i6 >= i2) {
                    break;
                }
                long j2 = jArr[i6];
                Object obj3 = objArr[i6];
                if (j2 > j) {
                    jArr2[i3] = j;
                    objArr2[i3] = obj;
                    i3++;
                    break;
                }
                if (obj3 != null) {
                    jArr2[i3] = j2;
                    objArr2[i3] = obj3;
                    i3++;
                }
                i6++;
            }
            if (i6 == i2) {
                jArr2[i4] = j;
                objArr2[i4] = obj;
            } else {
                while (i3 < i5) {
                    long j3 = jArr[i6];
                    Object obj4 = objArr[i6];
                    if (obj4 != null) {
                        jArr2[i3] = j3;
                        objArr2[i3] = obj4;
                        i3++;
                    }
                    i6++;
                }
            }
        } else {
            jArr2[0] = j;
            objArr2[0] = obj;
        }
        return new aca(i5, jArr2, objArr2);
    }
}
