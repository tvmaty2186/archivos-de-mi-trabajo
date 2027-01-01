package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nl6 {
    public static final ArrayDeque b = new ArrayDeque(0);
    public Object a;

    public static nl6 a(Object obj) {
        nl6 nl6Var;
        ArrayDeque arrayDeque = b;
        synchronized (arrayDeque) {
            nl6Var = (nl6) arrayDeque.poll();
        }
        if (nl6Var == null) {
            nl6Var = new nl6();
        }
        nl6Var.a = obj;
        return nl6Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof nl6) && this.a.equals(((nl6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
