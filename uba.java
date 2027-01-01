package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class uba implements a88 {
    public final /* synthetic */ int a = 0;
    public final a88 b;
    public final Object c;

    public uba(a88 a88Var, ee6 ee6Var) {
        a88Var.getClass();
        ee6Var.getClass();
        this.b = a88Var;
        this.c = ee6Var;
    }

    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        switch (this.a) {
            case 0:
                jd0Var.getClass();
                og0Var.getClass();
                w34.y();
                d88 d88Var = og0Var.c;
                og0Var.l.t.getClass();
                hx5 hx5Var = new hx5(jd0Var, d88Var, og0Var, this);
                og0Var.a(new wm4(4, hx5Var, this));
                ee6 ee6Var = (ee6) this.c;
                synchronized (ee6Var) {
                    ((Executor) ee6Var.b).execute(hx5Var);
                }
                return;
            default:
                ((cw8) this.b).b(new sr0(this, jd0Var, og0Var), og0Var);
                return;
        }
    }

    public uba(cw8 cw8Var, fca fcaVar) {
        this.b = cw8Var;
        this.c = fcaVar;
    }
}
