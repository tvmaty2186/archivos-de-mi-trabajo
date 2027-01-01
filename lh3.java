package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class lh3 {
    public static volatile lh3 b;
    public static final lh3 c = new lh3();
    public final Map a = Collections.EMPTY_MAP;

    public static lh3 a() {
        lh3 lh3Var;
        ib8 ib8Var = ib8.c;
        lh3 lh3Var2 = b;
        if (lh3Var2 != null) {
            return lh3Var2;
        }
        synchronized (lh3.class) {
            try {
                lh3Var = b;
                if (lh3Var == null) {
                    Class cls = hh3.a;
                    lh3 lh3Var3 = null;
                    if (cls != null) {
                        try {
                            lh3Var3 = (lh3) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    lh3Var = lh3Var3 != null ? lh3Var3 : c;
                    b = lh3Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lh3Var;
    }
}
