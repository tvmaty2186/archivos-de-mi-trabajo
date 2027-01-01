package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d6 extends WeakReference {
    public final ll5 a;
    public final boolean b;
    public fw8 c;

    public d6(ll5 ll5Var, p93 p93Var, ReferenceQueue referenceQueue) {
        super(p93Var, referenceQueue);
        in7.q(ll5Var, "Argument must not be null");
        this.a = ll5Var;
        boolean z = p93Var.a;
        this.c = null;
        this.b = z;
    }
}
