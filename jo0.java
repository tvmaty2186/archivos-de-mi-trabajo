package defpackage;

import com.google.common.hash.d;
import com.google.common.primitives.a;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jo0 {
    public final AtomicLongArray a;
    public final f06 b;

    public jo0(long[] jArr) {
        xz8.j(jArr.length > 0, "data length is zero!");
        this.a = new AtomicLongArray(jArr);
        this.b = (f06) d.a.get();
        long jBitCount = 0;
        for (long j : jArr) {
            jBitCount += (long) Long.bitCount(j);
        }
        this.b.add(jBitCount);
    }

    public static long[] e(AtomicLongArray atomicLongArray) {
        int length = atomicLongArray.length();
        long[] jArr = new long[length];
        for (int i2 = 0; i2 < length; i2++) {
            jArr[i2] = atomicLongArray.get(i2);
        }
        return jArr;
    }

    public final long a() {
        return ((long) this.a.length()) * 64;
    }

    public final boolean b(long j) {
        return ((1 << ((int) j)) & this.a.get((int) (j >>> 6))) != 0;
    }

    public final void c(int i2, long j) {
        while (true) {
            long j2 = this.a.get(i2);
            long j3 = j2 | j;
            if (j2 == j3) {
                return;
            }
            int i3 = i2;
            if (this.a.compareAndSet(i3, j2, j3)) {
                this.b.add(Long.bitCount(j3) - Long.bitCount(j2));
                return;
            }
            i2 = i3;
        }
    }

    public final boolean d(long j) {
        long j2;
        long j3;
        if (b(j)) {
            return false;
        }
        int i2 = (int) (j >>> 6);
        long j4 = 1 << ((int) j);
        do {
            j2 = this.a.get(i2);
            j3 = j2 | j4;
            if (j2 == j3) {
                return false;
            }
        } while (!this.a.compareAndSet(i2, j2, j3));
        this.b.increment();
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jo0) {
            return Arrays.equals(e(this.a), e(((jo0) obj).a));
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(e(this.a));
    }

    public jo0(long j) {
        xz8.j(j > 0, "data length is zero!");
        this.a = new AtomicLongArray(a.b(mq5.s(j, 64L, RoundingMode.CEILING)));
        this.b = (f06) d.a.get();
    }
}
