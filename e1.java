package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {
    public e1(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static void a(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            l57.l(i4, jl5.m(i2, i3, "startIndex: ", ", endIndex: ", ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            zg0.p(jl5.e(i2, i3, "startIndex: ", " > endIndex: "));
        }
    }

    public static void b(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            l2c.i(jl5.e(i2, i3, "index: ", ", size: "));
        }
    }

    public static void c(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            l2c.i(jl5.e(i2, i3, "index: ", ", size: "));
        }
    }

    public static void d(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            l57.l(i4, jl5.m(i2, i3, "fromIndex: ", ", toIndex: ", ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            zg0.p(jl5.e(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static int e(int i2, int i3) {
        int i4 = i2 + (i2 >> 1);
        if (i4 - i3 < 0) {
            i4 = i3;
        }
        if (i4 - 2147483639 > 0) {
            return i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        return i4;
    }
}
