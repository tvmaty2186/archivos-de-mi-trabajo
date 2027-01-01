package defpackage;

import androidx.constraintlayout.core.widgets.analyzer.a;
import androidx.constraintlayout.core.widgets.analyzer.h;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class uc4 extends h {
    @Override // defpackage.bf2
    public final void a(bf2 bf2Var) {
        a aVar = this.f176h;
        if (aVar.c && !aVar.j) {
            aVar.d((int) ((((a) aVar.l.get(0)).g * ((tc4) this.b).u0) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void d() {
        lo1 lo1Var = this.b;
        tc4 tc4Var = (tc4) lo1Var;
        int i2 = tc4Var.v0;
        int i3 = tc4Var.w0;
        int i4 = tc4Var.y0;
        a aVar = this.f176h;
        if (i4 == 1) {
            if (i2 != -1) {
                aVar.l.add(lo1Var.V.d.f176h);
                this.b.V.d.f176h.k.add(aVar);
                aVar.f = i2;
            } else if (i3 != -1) {
                aVar.l.add(lo1Var.V.d.f177i);
                this.b.V.d.f177i.k.add(aVar);
                aVar.f = -i3;
            } else {
                aVar.b = true;
                aVar.l.add(lo1Var.V.d.f177i);
                this.b.V.d.f177i.k.add(aVar);
            }
            m(this.b.d.f176h);
            m(this.b.d.f177i);
            return;
        }
        if (i2 != -1) {
            aVar.l.add(lo1Var.V.e.f176h);
            this.b.V.e.f176h.k.add(aVar);
            aVar.f = i2;
        } else if (i3 != -1) {
            aVar.l.add(lo1Var.V.e.f177i);
            this.b.V.e.f177i.k.add(aVar);
            aVar.f = -i3;
        } else {
            aVar.b = true;
            aVar.l.add(lo1Var.V.e.f177i);
            this.b.V.e.f177i.k.add(aVar);
        }
        m(this.b.e.f176h);
        m(this.b.e.f177i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void e() {
        lo1 lo1Var = this.b;
        int i2 = ((tc4) lo1Var).y0;
        a aVar = this.f176h;
        if (i2 == 1) {
            lo1Var.a0 = aVar.g;
        } else {
            lo1Var.b0 = aVar.g;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void f() {
        this.f176h.c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final boolean k() {
        return false;
    }

    public final void m(a aVar) {
        a aVar2 = this.f176h;
        aVar2.k.add(aVar);
        aVar.l.add(aVar2);
    }
}
