package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class af0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final u13 c;
    public final u13 d;
    public Looper e;
    public lda f;
    public zx7 g;

    public af0() {
        int i2 = 0;
        xe6 xe6Var = null;
        this.c = new u13(new CopyOnWriteArrayList(), i2, xe6Var);
        this.d = new u13(new CopyOnWriteArrayList(), i2, xe6Var);
    }

    public final u13 a(xe6 xe6Var) {
        return new u13(this.c.c, 0, xe6Var);
    }

    public abstract je6 b(xe6 xe6Var, e52 e52Var, long j);

    public final void c(ze6 ze6Var) {
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(ze6Var);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        d();
    }

    public final void e(ze6 ze6Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(ze6Var);
        if (zIsEmpty) {
            f();
        }
    }

    public lda g() {
        return null;
    }

    public abstract ud6 h();

    public boolean i() {
        return true;
    }

    public abstract void j();

    public final void k(ze6 ze6Var, m62 m62Var, zx7 zx7Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        bxb.h(looper == null || looper == looperMyLooper);
        this.g = zx7Var;
        lda ldaVar = this.f;
        this.a.add(ze6Var);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(ze6Var);
            l(m62Var);
        } else if (ldaVar != null) {
            e(ze6Var);
            ze6Var.a(this, ldaVar);
        }
    }

    public abstract void l(m62 m62Var);

    public final void m(lda ldaVar) {
        this.f = ldaVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ze6) obj).a(this, ldaVar);
        }
    }

    public abstract void n(je6 je6Var);

    public final void o(ze6 ze6Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(ze6Var);
        if (!arrayList.isEmpty()) {
            c(ze6Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        p();
    }

    public abstract void p();

    public final void q(w13 w13Var) {
        CopyOnWriteArrayList<s13> copyOnWriteArrayList = this.d.c;
        for (s13 s13Var : copyOnWriteArrayList) {
            if (s13Var.a == w13Var) {
                copyOnWriteArrayList.remove(s13Var);
            }
        }
    }

    public final void r(kf6 kf6Var) {
        CopyOnWriteArrayList<if6> copyOnWriteArrayList = this.c.c;
        for (if6 if6Var : copyOnWriteArrayList) {
            if (if6Var.b == kf6Var) {
                copyOnWriteArrayList.remove(if6Var);
            }
        }
    }

    public abstract void s(ud6 ud6Var);

    public void d() {
    }

    public void f() {
    }
}
