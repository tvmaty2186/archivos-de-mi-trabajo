package defpackage;

import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class hf4 {
    public static final Lazy a = a.b(new qy3(7));
    public static final Lazy b = a.b(new qy3(8));
    public static final Lazy c = a.b(new qy3(9));
    public static final Lazy d = a.b(new qy3(10));

    public static Pair a() {
        int iB = b();
        return new Pair(Integer.valueOf(iB), Integer.valueOf((iB * 148) / 111));
    }

    public static int b() {
        int iE = e();
        return (z69.i() - ((z69.a(16.0f) * 2) + (z69.a(5.0f) * (iE - 1)))) / iE;
    }

    public static int c(int i2, int i3, int i4) {
        if (i2 < 1) {
            return 0;
        }
        return ((z69.i() - (i3 * 2)) - ((i2 - 1) * i4)) / i2;
    }

    public static int d() {
        return ((Number) c.getValue()).intValue();
    }

    public static int e() {
        return z69.c ? 4 : 3;
    }

    public static int f() {
        return ((Number) b.getValue()).intValue();
    }

    public static int g() {
        return z69.c ? 4 : 2;
    }
}
