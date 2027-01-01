package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fc4 implements Iterator, bl5 {
    public final /* synthetic */ int a = 0;
    public final mn9 b;
    public final int c;
    public int d;
    public int e;

    public fc4(mn9 mn9Var, int i2, int i3) {
        this.b = mn9Var;
        this.c = i3;
        this.d = i2;
        this.e = mn9Var.g;
        if (mn9Var.f) {
            cp.m();
            throw null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                return this.d < this.c;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.a) {
            case 0:
                mn9 mn9Var = this.b;
                int i2 = mn9Var.g;
                int i3 = this.e;
                if (i2 != i3) {
                    cp.m();
                    return null;
                }
                int i4 = this.d;
                this.d = mn9Var.a[(i4 * 5) + 3] + i4;
                return new nn9(mn9Var, i4, i3);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public fc4(mn9 mn9Var, int i2, gc4 gc4Var, d12 d12Var) {
        this.b = mn9Var;
        this.c = i2;
        this.d = mn9Var.g;
    }
}
