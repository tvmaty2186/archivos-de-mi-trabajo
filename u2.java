package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class u2 extends rv {
    @Override // defpackage.rv
    public final void f0(v2 v2Var, v2 v2Var2) {
        v2Var.b = v2Var2;
    }

    @Override // defpackage.rv
    public final boolean g(w2 w2Var, r2 r2Var, r2 r2Var2) {
        synchronized (w2Var) {
            try {
                if (w2Var.b != r2Var) {
                    return false;
                }
                w2Var.b = r2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rv
    public final void g0(v2 v2Var, Thread thread) {
        v2Var.a = thread;
    }

    @Override // defpackage.rv
    public final boolean h(w2 w2Var, Object obj, Object obj2) {
        synchronized (w2Var) {
            try {
                if (w2Var.a != obj) {
                    return false;
                }
                w2Var.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rv
    public final boolean i(w2 w2Var, v2 v2Var, v2 v2Var2) {
        synchronized (w2Var) {
            try {
                if (w2Var.c != v2Var) {
                    return false;
                }
                w2Var.c = v2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
