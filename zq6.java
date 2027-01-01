package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zq6 implements Iterator {
    public final xq6 a;
    public final Iterator b;
    public wq6 c;
    public int d;
    public int e;
    public boolean f;

    public zq6(xq6 xq6Var, Iterator it) {
        this.a = xq6Var;
        this.b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d > 0 || this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            gha.e();
            return null;
        }
        if (this.d == 0) {
            wq6 wq6Var = (wq6) this.b.next();
            this.c = wq6Var;
            int count = wq6Var.getCount();
            this.d = count;
            this.e = count;
        }
        this.d--;
        this.f = true;
        wq6 wq6Var2 = this.c;
        Objects.requireNonNull(wq6Var2);
        return wq6Var2.getElement();
    }

    @Override // java.util.Iterator
    public final void remove() {
        rv.o(this.f);
        if (this.e == 1) {
            this.b.remove();
        } else {
            wq6 wq6Var = this.c;
            Objects.requireNonNull(wq6Var);
            this.a.remove(wq6Var.getElement());
        }
        this.e--;
        this.f = false;
    }
}
