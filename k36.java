package defpackage;

import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class k36 {
    public int[] a;
    public int b;
    public float[] c;

    public k36(int[] iArr) {
        this.a = iArr;
        if (iArr.length == 0) {
            zg0.v("Empty array can't be reduced.");
            throw null;
        }
        int i2 = iArr[0];
        e05 it = new IntRange(1, iArr.length - 1, 1).iterator();
        while (it.c) {
            i2 *= iArr[it.nextInt()];
        }
        this.b = i2;
        this.c = new float[i2];
    }
}
