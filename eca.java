package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class eca extends yc2 {
    public final /* synthetic */ fca c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eca(fca fcaVar, jd0 jd0Var) {
        super(jd0Var);
        this.c = fcaVar;
    }

    @Override // defpackage.yc2, defpackage.jd0
    public final void d() {
        this.b.c();
        m();
    }

    @Override // defpackage.yc2, defpackage.jd0
    public final void f(Throwable th) {
        this.b.e(th);
        m();
    }

    @Override // defpackage.jd0
    public final void h(int i2, Object obj) {
        this.b.g(i2, obj);
        if (jd0.a(i2)) {
            m();
        }
    }

    public final void m() {
        Pair pair;
        int i2;
        synchronized (this.c) {
            try {
                pair = (Pair) this.c.c.poll();
                i2 = 1;
                if (pair == null) {
                    this.c.b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pair != null) {
            this.c.d.execute(new y7a(this, i2, pair, false));
        }
    }
}
