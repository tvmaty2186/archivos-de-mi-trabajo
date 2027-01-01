package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mp7 extends z2 implements sv4 {
    public static final mp7 e;
    public final Object b;
    public final Object c;
    public final dp7 d;

    static {
        ll4 ll4Var = ll4.b;
        e = new mp7(ll4Var, ll4Var, dp7.f);
    }

    public mp7(Object obj, Object obj2, dp7 dp7Var) {
        this.b = obj;
        this.c = obj2;
        this.d = dp7Var;
    }

    @Override // defpackage.j0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.d.containsKey(obj);
    }

    @Override // defpackage.j0
    public final int getSize() {
        return this.d.e;
    }

    @Override // defpackage.z2, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new np7(this.b, this.d);
    }
}
