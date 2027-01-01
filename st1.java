package defpackage;

import com.facebook.internal.instrument.InstrumentData$Type;
import com.facebook.j0;
import com.facebook.y0;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class st1 {
    public static final Set a = Collections.newSetFromMap(new WeakHashMap());
    public static boolean b;

    public static final void a(Object obj, Throwable th) {
        obj.getClass();
        if (b) {
            a.add(obj);
            j0 j0Var = j0.a;
            if (y0.c()) {
                c94.l(th);
                ju1.i(th, InstrumentData$Type.CrashShield).b();
            }
        }
    }
}
