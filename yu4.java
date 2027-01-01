package defpackage;

import com.google.common.collect.ImmutableCollection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yu4 {
    public static int c(int i2, int i3) {
        if (i3 < 0) {
            zg0.p("cannot store more than MAX_VALUE elements");
            return 0;
        }
        if (i3 <= i2) {
            return i2;
        }
        int iHighestOneBit = i2 + (i2 >> 1) + 1;
        if (iHighestOneBit < i3) {
            iHighestOneBit = Integer.highestOneBit(i3 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public abstract yu4 a(Object obj);

    public abstract ImmutableCollection b();
}
