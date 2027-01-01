package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jv4 {
    public long[] a;
    public int b = 0;

    public jv4(int i2) {
        this.a = new long[i2];
    }

    public final void a(int i2) {
        int i3 = this.b + i2;
        long[] jArr = this.a;
        if (i3 > jArr.length) {
            int length = jArr.length;
            if (i3 < 0) {
                zg0.o("cannot store more than MAX_VALUE elements");
                return;
            }
            int iHighestOneBit = length + (length >> 1) + 1;
            if (iHighestOneBit < i3) {
                iHighestOneBit = Integer.highestOneBit(i3 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                iHighestOneBit = Integer.MAX_VALUE;
            }
            this.a = Arrays.copyOf(jArr, iHighestOneBit);
        }
    }
}
