package defpackage;

import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vka implements fp1, ne0 {
    public final boolean a;
    public final ArrayList b = new ArrayList();
    public final ShapeTrimPath$Type c;
    public final pq3 d;
    public final pq3 e;
    public final pq3 f;

    public vka(ue0 ue0Var, ep8 ep8Var) {
        this.a = ep8Var.d;
        this.c = (ShapeTrimPath$Type) ep8Var.b;
        pq3 pq3VarC = ep8Var.c.c();
        this.d = pq3VarC;
        pq3 pq3VarC2 = ((xm) ep8Var.e).c();
        this.e = pq3VarC2;
        pq3 pq3VarC3 = ((xm) ep8Var.f).c();
        this.f = pq3VarC3;
        ue0Var.d(pq3VarC);
        ue0Var.d(pq3VarC2);
        ue0Var.d(pq3VarC3);
        pq3VarC.a(this);
        pq3VarC2.a(this);
        pq3VarC3.a(this);
    }

    public final void a(ne0 ne0Var) {
        this.b.add(ne0Var);
    }

    @Override // defpackage.ne0
    public final void f() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((ne0) arrayList.get(i2)).f();
            i2++;
        }
    }

    @Override // defpackage.fp1
    public final void g(List list, List list2) {
    }
}
