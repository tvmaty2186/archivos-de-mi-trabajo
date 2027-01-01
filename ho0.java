package defpackage;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ho0 {
    public static boolean b;
    public static final ho0 a = new ho0();
    public static HashSet c = new HashSet();

    public static final boolean a(String str) {
        if (!st1.a.contains(ho0.class)) {
            try {
                str.getClass();
                if (b) {
                    return c.contains(str);
                }
            } catch (Throwable th) {
                st1.a(ho0.class, th);
                return false;
            }
        }
        return false;
    }
}
