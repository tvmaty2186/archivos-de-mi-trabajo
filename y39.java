package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y39 extends b49 implements Iterator {
    public z39 a;
    public z39 b;
    public final /* synthetic */ int c;

    public y39(z39 z39Var, z39 z39Var2, int i2) {
        this.c = i2;
        this.a = z39Var2;
        this.b = z39Var;
    }

    @Override // defpackage.b49
    public final void a(z39 z39Var) {
        z39 z39Var2;
        z39 z39VarB = null;
        if (this.a == z39Var && z39Var == this.b) {
            this.b = null;
            this.a = null;
        }
        z39 z39Var3 = this.a;
        if (z39Var3 == z39Var) {
            switch (this.c) {
                case 0:
                    z39Var2 = z39Var3.d;
                    break;
                default:
                    z39Var2 = z39Var3.c;
                    break;
            }
            this.a = z39Var2;
        }
        z39 z39Var4 = this.b;
        if (z39Var4 == z39Var) {
            z39 z39Var5 = this.a;
            if (z39Var4 != z39Var5 && z39Var5 != null) {
                z39VarB = b(z39Var4);
            }
            this.b = z39VarB;
        }
    }

    public final z39 b(z39 z39Var) {
        switch (this.c) {
            case 0:
                return z39Var.c;
            default:
                return z39Var.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        z39 z39Var = this.b;
        z39 z39Var2 = this.a;
        this.b = (z39Var == z39Var2 || z39Var2 == null) ? null : b(z39Var);
        return z39Var;
    }
}
