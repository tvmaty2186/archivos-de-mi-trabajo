package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class bf0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final v13 c = new v13(1);
    public final v13 d = new v13(0);
    public Looper e;
    public kda f;
    public ay7 g;

    public abstract ke6 a(ye6 ye6Var, e52 e52Var, long j);

    public final void b(af6 af6Var) {
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(af6Var);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        c();
    }

    public final void d(af6 af6Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(af6Var);
        if (zIsEmpty) {
            e();
        }
    }

    public kda f() {
        return null;
    }

    public abstract td6 g();

    public boolean h() {
        return true;
    }

    public abstract void i();

    public final void j(af6 af6Var, n62 n62Var, ay7 ay7Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        jna.d(looper == null || looper == looperMyLooper);
        this.g = ay7Var;
        kda kdaVar = this.f;
        this.a.add(af6Var);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(af6Var);
            k(n62Var);
        } else if (kdaVar != null) {
            d(af6Var);
            af6Var.a(this, kdaVar);
        }
    }

    public abstract void k(n62 n62Var);

    public final void l(kda kdaVar) {
        this.f = kdaVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((af6) obj).a(this, kdaVar);
        }
    }

    public abstract void m(ke6 ke6Var);

    public final void n(af6 af6Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(af6Var);
        if (!arrayList.isEmpty()) {
            b(af6Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        o();
    }

    public abstract void o();

    public final void p(x13 x13Var) {
        CopyOnWriteArrayList<t13> copyOnWriteArrayList = this.d.c;
        for (t13 t13Var : copyOnWriteArrayList) {
            if (t13Var.a == x13Var) {
                copyOnWriteArrayList.remove(t13Var);
            }
        }
    }

    public final void q(lf6 lf6Var) {
        CopyOnWriteArrayList<jf6> copyOnWriteArrayList = this.c.c;
        for (jf6 jf6Var : copyOnWriteArrayList) {
            if (jf6Var.b == lf6Var) {
                copyOnWriteArrayList.remove(jf6Var);
            }
        }
    }

    public void c() {
    }

    public void e() {
    }
}
