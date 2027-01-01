package defpackage;

import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class fc0 {
    public static boolean b;
    public static final fc0 a = new fc0();
    public static HashSet c = new HashSet();

    public static final void a(Bundle bundle) {
        if (st1.a.contains(fc0.class)) {
            return;
        }
        try {
            if (b && bundle != null) {
                Iterator it = c.iterator();
                while (it.hasNext()) {
                    bundle.remove((String) it.next());
                }
            }
        } catch (Throwable th) {
            st1.a(fc0.class, th);
        }
    }
}
