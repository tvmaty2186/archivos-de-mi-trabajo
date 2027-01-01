package defpackage;

import com.newleaf.app.android.victor.cmsrn.b;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dx0 {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static void a() {
        if (a.compareAndSet(false, true)) {
            yy5.c();
            b72 b72Var = new b72(4);
            b72Var.n(new b());
            b72Var.J();
        }
    }
}
