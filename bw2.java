package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bw2 extends fm3 {
    public final fm3 b;

    public bw2(fm3 fm3Var) {
        fm3Var.getClass();
        this.b = fm3Var;
    }

    @Override // defpackage.fm3
    public final im9 a(ul7 ul7Var) {
        ul7Var.getClass();
        return this.b.a(ul7Var);
    }

    @Override // defpackage.fm3
    public final void b(ul7 ul7Var, ul7 ul7Var2) {
        ul7Var.getClass();
        ul7Var2.getClass();
        this.b.b(ul7Var, ul7Var2);
    }

    @Override // defpackage.fm3
    public final void c(ul7 ul7Var) {
        this.b.c(ul7Var);
    }

    @Override // defpackage.fm3
    public final void d(ul7 ul7Var) {
        ul7Var.getClass();
        this.b.d(ul7Var);
    }

    @Override // defpackage.fm3
    public final List g(ul7 ul7Var) {
        List<ul7> listG = this.b.g(ul7Var);
        ArrayList arrayList = new ArrayList();
        for (ul7 ul7Var2 : listG) {
            ul7Var2.getClass();
            arrayList.add(ul7Var2);
        }
        gd1.q(arrayList);
        return arrayList;
    }

    @Override // defpackage.fm3
    public final ef2 i(ul7 ul7Var) {
        ul7Var.getClass();
        ef2 ef2VarI = this.b.i(ul7Var);
        if (ef2VarI == null) {
            return null;
        }
        ul7 ul7Var2 = (ul7) ef2VarI.d;
        if (ul7Var2 == null) {
            return ef2VarI;
        }
        boolean z = ef2VarI.b;
        boolean z2 = ef2VarI.c;
        Long l = (Long) ef2VarI.e;
        Long l2 = (Long) ef2VarI.f;
        Long l3 = (Long) ef2VarI.g;
        Long l4 = (Long) ef2VarI.f2677h;
        Map map = (Map) ef2VarI.f2678i;
        map.getClass();
        return new ef2(z, z2, ul7Var2, l, l2, l3, l4, map);
    }

    @Override // defpackage.fm3
    public final zk5 j(ul7 ul7Var) {
        return this.b.j(ul7Var);
    }

    @Override // defpackage.fm3
    public final im9 k(ul7 ul7Var) {
        ul7 ul7VarB = ul7Var.b();
        fm3 fm3Var = this.b;
        if (ul7VarB != null) {
            iy<ul7> iyVar = new iy();
            while (ul7VarB != null && !f(ul7VarB)) {
                iyVar.addFirst(ul7VarB);
                ul7VarB = ul7VarB.b();
            }
            for (ul7 ul7Var2 : iyVar) {
                ul7Var2.getClass();
                fm3Var.c(ul7Var2);
            }
        }
        return fm3Var.k(ul7Var);
    }

    @Override // defpackage.fm3
    public final fq9 l(ul7 ul7Var) {
        ul7Var.getClass();
        return this.b.l(ul7Var);
    }

    public final String toString() {
        return wq8.a(bw2.class).getSimpleName() + '(' + this.b + ')';
    }
}
