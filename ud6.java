package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ud6 {
    public final String a;
    public final nd6 b;
    public final ld6 c;
    public final ce6 d;
    public final id6 e;
    public final pd6 f;

    static {
        sp3 sp3Var = new sp3();
        ImmutableMap.of();
        ImmutableList.of();
        List list = Collections.EMPTY_LIST;
        ImmutableList.of();
        kd6 kd6Var = new kd6();
        pd6 pd6Var = pd6.a;
        sp3Var.a();
        kd6Var.a();
        ce6 ce6Var = ce6.B;
        js1.p(0, 1, 2, 3, 4);
        jya.J(5);
    }

    public ud6(String str, id6 id6Var, nd6 nd6Var, ld6 ld6Var, ce6 ce6Var, pd6 pd6Var) {
        this.a = str;
        this.b = nd6Var;
        this.c = ld6Var;
        this.d = ce6Var;
        this.e = id6Var;
        this.f = pd6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ud6)) {
            return false;
        }
        ud6 ud6Var = (ud6) obj;
        return Objects.equals(this.a, ud6Var.a) && this.e.equals(ud6Var.e) && Objects.equals(this.b, ud6Var.b) && this.c.equals(ud6Var.c) && Objects.equals(this.d, ud6Var.d) && Objects.equals(this.f, ud6Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        nd6 nd6Var = this.b;
        int iHashCode2 = (this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((iHashCode + (nd6Var != null ? nd6Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
        this.f.getClass();
        return iHashCode2;
    }
}
