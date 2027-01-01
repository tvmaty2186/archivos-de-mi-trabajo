package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ml6 extends e62 {
    @Override // defpackage.e62
    public final void d(Object obj, Object obj2) {
        nl6 nl6Var = (nl6) obj;
        nl6Var.getClass();
        ArrayDeque arrayDeque = nl6.b;
        synchronized (arrayDeque) {
            arrayDeque.offer(nl6Var);
        }
    }
}
