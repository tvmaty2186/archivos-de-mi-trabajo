package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xt0 {
    public final vt0 a;
    public nc2 b;
    public final AtomicInteger c = new AtomicInteger(0);
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();

    public xt0(vt0 vt0Var) {
        this.a = vt0Var;
    }

    public final mc2 a() {
        nc2 nc2Var = this.b;
        if (nc2Var != null) {
            return nc2Var;
        }
        Intrinsics.h("deferred");
        throw null;
    }
}
