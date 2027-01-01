package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zy2 implements ly2 {
    public volatile jd7 a;

    @Override // defpackage.ly2
    public final my2 a(String str) {
        str.getClass();
        if (this.a == null) {
            synchronized (zy2.class) {
                try {
                    if (this.a == null) {
                        id7 id7Var = new id7();
                        id7Var.c.add(qs0.b);
                        id7Var.f3012h = false;
                        id7Var.f3013i = false;
                        this.a = new jd7(id7Var);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        jd7 jd7Var = this.a;
        jd7Var.getClass();
        return new yy2(jd7Var, str, 1);
    }
}
