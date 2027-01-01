package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class tl1 extends af0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f4209h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f4210i;
    public m62 j;

    @Override // defpackage.af0
    public final void d() {
        for (rl1 rl1Var : this.f4209h.values()) {
            rl1Var.a.c(rl1Var.b);
        }
    }

    @Override // defpackage.af0
    public final void f() {
        for (rl1 rl1Var : this.f4209h.values()) {
            rl1Var.a.e(rl1Var.b);
        }
    }

    @Override // defpackage.af0
    public void j() {
        Iterator it = this.f4209h.values().iterator();
        while (it.hasNext()) {
            ((rl1) it.next()).a.j();
        }
    }

    @Override // defpackage.af0
    public void p() {
        HashMap map = this.f4209h;
        for (rl1 rl1Var : map.values()) {
            af0 af0Var = rl1Var.a;
            ql1 ql1Var = rl1Var.c;
            af0Var.o(rl1Var.b);
            af0Var.r(ql1Var);
            af0Var.q(ql1Var);
        }
        map.clear();
    }

    public abstract xe6 t(Object obj, xe6 xe6Var);

    public abstract void w(Object obj, af0 af0Var, lda ldaVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [ol1, ze6] */
    public final void x(final Integer num, af0 af0Var) {
        HashMap map = this.f4209h;
        bxb.h(!map.containsKey(num));
        ?? r1 = new ze6() { // from class: ol1
            @Override // defpackage.ze6
            public final void a(af0 af0Var2, lda ldaVar) {
                this.a.w(num, af0Var2, ldaVar);
            }
        };
        ql1 ql1Var = new ql1(this, num);
        map.put(num, new rl1(af0Var, r1, ql1Var));
        Handler handler = this.f4210i;
        handler.getClass();
        af0Var.getClass();
        u13 u13Var = af0Var.c;
        u13Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = u13Var.c;
        if6 if6Var = new if6();
        if6Var.a = handler;
        if6Var.b = ql1Var;
        copyOnWriteArrayList.add(if6Var);
        this.f4210i.getClass();
        u13 u13Var2 = af0Var.d;
        u13Var2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = u13Var2.c;
        s13 s13Var = new s13();
        s13Var.a = ql1Var;
        copyOnWriteArrayList2.add(s13Var);
        m62 m62Var = this.j;
        zx7 zx7Var = this.g;
        bxb.n(zx7Var);
        af0Var.k(r1, m62Var, zx7Var);
        if (this.b.isEmpty()) {
            af0Var.c(r1);
        }
    }

    public long u(Object obj, long j) {
        return j;
    }

    public int v(Object obj, int i2) {
        return i2;
    }
}
