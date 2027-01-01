package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dp7 extends o1 implements Map, bl5 {
    public static final dp7 f = new dp7(pka.e, 0);
    public final pka d;
    public final int e;

    public dp7(pka pkaVar, int i2) {
        this.d = pkaVar;
        this.e = i2;
    }

    @Override // defpackage.o1
    public final Set a() {
        return new kp7(this, 0);
    }

    @Override // defpackage.o1
    public final Set b() {
        return new kp7(this, 1);
    }

    @Override // defpackage.o1
    public final int c() {
        return this.e;
    }

    @Override // defpackage.o1, java.util.Map
    public boolean containsKey(Object obj) {
        return this.d.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.o1
    public final Collection e() {
        return new n1(this, 2);
    }

    @Override // defpackage.o1, java.util.Map
    public Object get(Object obj) {
        return this.d.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public fp7 i() {
        return new fp7(this);
    }

    public /* bridge */ fp7 j() {
        return i();
    }

    public final dp7 k(Object obj, wt5 wt5Var) {
        m10 m10VarU = this.d.u(obj != null ? obj.hashCode() : 0, obj, wt5Var, 0);
        return m10VarU == null ? this : new dp7((pka) m10VarU.c, this.e + m10VarU.b);
    }
}
