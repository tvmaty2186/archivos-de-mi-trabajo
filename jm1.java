package defpackage;

import com.google.common.collect.ConcurrentHashMultiset;
import com.google.common.collect.d0;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jm1 extends ey3 implements Iterator {
    public wq6 a;
    public final /* synthetic */ d0 b;
    public final /* synthetic */ ConcurrentHashMultiset c;

    public jm1(ConcurrentHashMultiset concurrentHashMultiset, d0 d0Var) {
        this.b = d0Var;
        this.c = concurrentHashMultiset;
    }

    @Override // defpackage.ey3
    public final Object delegate() {
        return this.b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        wq6 wq6Var = (wq6) this.b.next();
        this.a = wq6Var;
        return wq6Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        xz8.s("no calls to next() since the last call to remove()", this.a != null);
        this.c.setCount(this.a.getElement(), 0);
        this.a = null;
    }
}
