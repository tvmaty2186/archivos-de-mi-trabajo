package androidx.constraintlayout.core.widgets.analyzer;

import defpackage.bf2;
import defpackage.lo1;
import defpackage.rc0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends h {
    @Override // defpackage.bf2
    public final void a(bf2 bf2Var) {
        rc0 rc0Var = (rc0) this.b;
        int i2 = rc0Var.w0;
        a aVar = this.f176h;
        ArrayList arrayList = aVar.l;
        int size = arrayList.size();
        int i3 = 0;
        int i4 = -1;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            int i6 = ((a) obj).g;
            if (i4 == -1 || i6 < i4) {
                i4 = i6;
            }
            if (i3 < i6) {
                i3 = i6;
            }
        }
        if (i2 == 0 || i2 == 2) {
            aVar.d(i4 + rc0Var.y0);
        } else {
            aVar.d(i3 + rc0Var.y0);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void d() {
        lo1 lo1Var = this.b;
        if (lo1Var instanceof rc0) {
            a aVar = this.f176h;
            aVar.b = true;
            ArrayList arrayList = aVar.l;
            rc0 rc0Var = (rc0) lo1Var;
            int i2 = rc0Var.w0;
            boolean z = rc0Var.x0;
            int i3 = 0;
            if (i2 == 0) {
                aVar.e = DependencyNode$Type.LEFT;
                while (i3 < rc0Var.v0) {
                    lo1 lo1Var2 = rc0Var.u0[i3];
                    if (z || lo1Var2.i0 != 8) {
                        a aVar2 = lo1Var2.d.f176h;
                        aVar2.k.add(aVar);
                        arrayList.add(aVar2);
                    }
                    i3++;
                }
                m(this.b.d.f176h);
                m(this.b.d.f177i);
                return;
            }
            if (i2 == 1) {
                aVar.e = DependencyNode$Type.RIGHT;
                while (i3 < rc0Var.v0) {
                    lo1 lo1Var3 = rc0Var.u0[i3];
                    if (z || lo1Var3.i0 != 8) {
                        a aVar3 = lo1Var3.d.f177i;
                        aVar3.k.add(aVar);
                        arrayList.add(aVar3);
                    }
                    i3++;
                }
                m(this.b.d.f176h);
                m(this.b.d.f177i);
                return;
            }
            if (i2 == 2) {
                aVar.e = DependencyNode$Type.TOP;
                while (i3 < rc0Var.v0) {
                    lo1 lo1Var4 = rc0Var.u0[i3];
                    if (z || lo1Var4.i0 != 8) {
                        a aVar4 = lo1Var4.e.f176h;
                        aVar4.k.add(aVar);
                        arrayList.add(aVar4);
                    }
                    i3++;
                }
                m(this.b.e.f176h);
                m(this.b.e.f177i);
                return;
            }
            if (i2 != 3) {
                return;
            }
            aVar.e = DependencyNode$Type.BOTTOM;
            while (i3 < rc0Var.v0) {
                lo1 lo1Var5 = rc0Var.u0[i3];
                if (z || lo1Var5.i0 != 8) {
                    a aVar5 = lo1Var5.e.f177i;
                    aVar5.k.add(aVar);
                    arrayList.add(aVar5);
                }
                i3++;
            }
            m(this.b.e.f176h);
            m(this.b.e.f177i);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void e() {
        lo1 lo1Var = this.b;
        if (lo1Var instanceof rc0) {
            int i2 = ((rc0) lo1Var).w0;
            a aVar = this.f176h;
            if (i2 == 0 || i2 == 1) {
                lo1Var.a0 = aVar.g;
            } else {
                lo1Var.b0 = aVar.g;
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void f() {
        this.c = null;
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
