package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a49 extends b49 implements Iterator {
    public z39 a;
    public boolean b = true;
    public final /* synthetic */ c49 c;

    public a49(c49 c49Var) {
        this.c = c49Var;
    }

    @Override // defpackage.b49
    public final void a(z39 z39Var) {
        z39 z39Var2 = this.a;
        if (z39Var == z39Var2) {
            z39 z39Var3 = z39Var2.d;
            this.a = z39Var3;
            this.b = z39Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        z39 z39Var = this.a;
        return (z39Var == null || z39Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            this.a = this.c.a;
        } else {
            z39 z39Var = this.a;
            this.a = z39Var != null ? z39Var.c : null;
        }
        return this.a;
    }
}
