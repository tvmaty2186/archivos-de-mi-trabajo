package defpackage;

import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ak1 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public int d;
    public int e;
    public sk1 f;
    public final HashSet g;

    public ak1(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = 0;
        this.e = 0;
        this.g = new HashSet();
        hashSet.add(xd8.a(cls));
        for (Class cls2 : clsArr) {
            l8c.a(cls2, "Null interface");
            this.b.add(xd8.a(cls2));
        }
    }

    public final void a(af2 af2Var) {
        if (this.b.contains(af2Var.a)) {
            zg0.p("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(af2Var);
        }
    }

    public final bk1 b() {
        if (this.f != null) {
            return new bk1(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }
        j2b.h("Missing required property: factory.");
        return null;
    }

    public final void c(int i2) {
        if (this.d == 0) {
            this.d = i2;
        } else {
            j2b.h("Instantiation type has already been set.");
        }
    }

    public ak1(xd8 xd8Var, xd8[] xd8VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = 0;
        this.e = 0;
        this.g = new HashSet();
        hashSet.add(xd8Var);
        for (xd8 xd8Var2 : xd8VarArr) {
            l8c.a(xd8Var2, "Null interface");
        }
        Collections.addAll(this.b, xd8VarArr);
    }
}
