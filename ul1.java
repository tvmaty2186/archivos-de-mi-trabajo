package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ul1 extends bf0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f4300h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f4301i;
    public n62 j;

    @Override // defpackage.bf0
    public final void c() {
        for (sl1 sl1Var : this.f4300h.values()) {
            sl1Var.a.b(sl1Var.b);
        }
    }

    @Override // defpackage.bf0
    public final void e() {
        for (sl1 sl1Var : this.f4300h.values()) {
            sl1Var.a.d(sl1Var.b);
        }
    }

    @Override // defpackage.bf0
    public void i() {
        Iterator it = this.f4300h.values().iterator();
        while (it.hasNext()) {
            ((sl1) it.next()).a.i();
        }
    }

    @Override // defpackage.bf0
    public void o() {
        HashMap map = this.f4300h;
        for (sl1 sl1Var : map.values()) {
            bf0 bf0Var = sl1Var.a;
            ve9 ve9Var = sl1Var.c;
            bf0Var.n(sl1Var.b);
            bf0Var.q(ve9Var);
            bf0Var.p(ve9Var);
        }
        map.clear();
    }

    public abstract ye6 r(Object obj, ye6 ye6Var);

    public abstract void u(Object obj, bf0 bf0Var, kda kdaVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [af6, pl1] */
    public final void v(final Integer num, bf0 bf0Var) {
        HashMap map = this.f4300h;
        jna.d(!map.containsKey(num));
        ?? r1 = new af6() { // from class: pl1
            @Override // defpackage.af6
            public final void a(bf0 bf0Var2, kda kdaVar) {
                this.a.u(num, bf0Var2, kdaVar);
            }
        };
        ve9 ve9Var = new ve9(this, num);
        map.put(num, new sl1(bf0Var, r1, ve9Var));
        Handler handler = this.f4301i;
        handler.getClass();
        bf0Var.getClass();
        v13 v13Var = bf0Var.c;
        v13Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = v13Var.c;
        jf6 jf6Var = new jf6();
        jf6Var.a = handler;
        jf6Var.b = ve9Var;
        copyOnWriteArrayList.add(jf6Var);
        this.f4301i.getClass();
        v13 v13Var2 = bf0Var.d;
        v13Var2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = v13Var2.c;
        t13 t13Var = new t13();
        t13Var.a = ve9Var;
        copyOnWriteArrayList2.add(t13Var);
        n62 n62Var = this.j;
        ay7 ay7Var = this.g;
        jna.i(ay7Var);
        bf0Var.j(r1, n62Var, ay7Var);
        if (this.b.isEmpty()) {
            bf0Var.b(r1);
        }
    }

    public long s(Object obj, long j) {
        return j;
    }

    public int t(Object obj, int i2) {
        return i2;
    }
}
