package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class pn3 implements Iterator, bl5 {
    public final Iterator a;
    public int b = -1;
    public Object c;
    public final /* synthetic */ qn3 d;

    public pn3(qn3 qn3Var) {
        this.d = qn3Var;
        this.a = qn3Var.a.iterator();
    }

    public final void a() {
        Object next;
        qn3 qn3Var;
        do {
            Iterator it = this.a;
            if (!it.hasNext()) {
                this.b = 0;
                return;
            } else {
                next = it.next();
                qn3Var = this.d;
            }
        } while (((Boolean) qn3Var.c.invoke(next)).booleanValue() != qn3Var.b);
        this.c = next;
        this.b = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b == -1) {
            a();
        }
        return this.b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b == -1) {
            a();
        }
        if (this.b == 0) {
            gha.e();
            return null;
        }
        Object obj = this.c;
        this.c = null;
        this.b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
