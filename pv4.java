package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pv4 extends cva {
    public int a;
    public Object b;
    public final /* synthetic */ Iterator c;

    public pv4(cva cvaVar) {
        this.c = cvaVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a > 0 || this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.a <= 0) {
            wq6 wq6Var = (wq6) this.c.next();
            this.b = wq6Var.getElement();
            this.a = wq6Var.getCount();
        }
        this.a--;
        Object obj = this.b;
        Objects.requireNonNull(obj);
        return obj;
    }
}
