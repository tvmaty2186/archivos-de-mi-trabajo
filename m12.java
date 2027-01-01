package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class m12 implements Iterator {
    public int a = -1;
    public yk3 b;
    public Object c;
    public boolean d;
    public boolean e;
    public yk3 f;
    public final /* synthetic */ n12 g;

    public m12(n12 n12Var) {
        this.g = n12Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        n12 n12Var = this.g;
        a81 a81Var = n12Var.b;
        if (!this.e) {
            this.e = true;
            this.c = null;
            while (this.c == null) {
                int i2 = this.a + 1;
                this.a = i2;
                if (i2 >= a81Var.c.size()) {
                    break;
                }
                yk3 yk3VarA = a81Var.a((String) a81Var.c.get(this.a));
                this.b = yk3VarA;
                this.c = yk3.a(yk3VarA.b, n12Var.a);
            }
        }
        return this.c != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            gha.e();
            return null;
        }
        yk3 yk3Var = this.b;
        this.f = yk3Var;
        Object obj = this.c;
        this.e = false;
        this.d = false;
        this.b = null;
        this.c = null;
        return new l12(this.g, yk3Var, obj);
    }

    @Override // java.util.Iterator
    public final void remove() {
        xz8.t((this.f == null || this.d) ? false : true);
        this.d = true;
        this.f.e(this.g.a, null);
    }
}
