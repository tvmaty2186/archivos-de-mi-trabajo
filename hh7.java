package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class hh7 implements tb8 {
    public static final l57 c = new l57(7);
    public static final uk1 d = new uk1(5);
    public lc2 a;
    public volatile tb8 b;

    public hh7(l57 l57Var, tb8 tb8Var) {
        this.a = l57Var;
        this.b = tb8Var;
    }

    public final void a(lc2 lc2Var) {
        tb8 tb8Var;
        tb8 tb8Var2;
        tb8 tb8Var3 = this.b;
        uk1 uk1Var = d;
        if (tb8Var3 != uk1Var) {
            lc2Var.g(tb8Var3);
            return;
        }
        synchronized (this) {
            tb8Var = this.b;
            if (tb8Var != uk1Var) {
                tb8Var2 = tb8Var;
            } else {
                this.a = new hf6(2, this.a, lc2Var);
                tb8Var2 = null;
            }
        }
        if (tb8Var2 != null) {
            lc2Var.g(tb8Var);
        }
    }

    @Override // defpackage.tb8
    public final Object get() {
        return this.b.get();
    }
}
