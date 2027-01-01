package defpackage;

import androidx.compose.ui.node.d;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bra extends i0 {
    @Override // defpackage.i0
    public final void d(int i2, Object obj) {
        es6 es6Var;
        int i3;
        e eVar = (e) obj;
        eVar.getClass();
        e eVar2 = (e) this.c;
        d dVar = eVar2.B;
        boolean z = eVar2.a;
        e eVar3 = eVar.f;
        boolean z2 = eVar.a;
        int i4 = 0;
        d dVar2 = null;
        if (eVar3 != null) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(eVar);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(eVar2.f(0));
            sb.append(" Other tree: ");
            e eVar4 = eVar.f;
            sb.append(eVar4 != null ? eVar4.f(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        if (eVar.g != null) {
            StringBuilder sb2 = new StringBuilder("Cannot insert ");
            sb2.append(eVar);
            String strF = eVar2.f(0);
            String strF2 = eVar.f(0);
            sb2.append(" because it already has an owner. This tree: ");
            sb2.append(strF);
            sb2.append(" Other tree: ");
            sb2.append(strF2);
            throw new IllegalStateException(sb2.toString().toString());
        }
        eVar.f = eVar2;
        eVar2.c.a(i2, eVar);
        eVar2.w();
        if (z2) {
            if (z) {
                zg0.p("Virtual LayoutNode can't be added into a virtual parent");
                return;
            }
            eVar2.b++;
        }
        eVar2.p();
        f fVar = eVar.C.f;
        if (z) {
            e eVar5 = eVar2.f;
            if (eVar5 != null) {
                dVar2 = eVar5.B;
            }
        } else {
            dVar2 = dVar;
        }
        fVar.f = dVar2;
        if (z2 && (i3 = (es6Var = eVar.c).c) > 0) {
            Object[] objArr = es6Var.a;
            do {
                ((e) objArr[i4]).C.f.f = dVar;
                i4++;
            } while (i4 < i3);
        }
        mi7 mi7Var = eVar2.g;
        if (mi7Var != null) {
            eVar.c(mi7Var);
        }
    }

    @Override // defpackage.i0
    public final void e(int i2, Object obj) {
        ((e) obj).getClass();
    }

    @Override // defpackage.i0
    public final void f(int i2, int i3, int i4) {
        e eVar = (e) this.c;
        es6 es6Var = eVar.c;
        if (i2 == i3) {
            return;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            es6Var.a(i2 > i3 ? i3 + i5 : (i3 + i4) - 2, (e) es6Var.m(i2 > i3 ? i2 + i5 : i2));
        }
        eVar.w();
        eVar.p();
        eVar.y(false);
    }

    @Override // defpackage.i0
    public final void g() {
        e eVar = (e) this.b;
        es6 es6Var = eVar.c;
        int i2 = es6Var.c;
        while (true) {
            i2--;
            if (-1 >= i2) {
                es6Var.e();
                return;
            }
            eVar.v((e) es6Var.a[i2]);
        }
    }

    @Override // defpackage.i0
    public final void h() {
        mi7 mi7Var = ((e) this.b).g;
        if (mi7Var != null) {
            ((AndroidComposeView) mi7Var).m();
        }
    }

    @Override // defpackage.i0
    public final void i(int i2, int i3) {
        e eVar = (e) this.c;
        eVar.getClass();
        if (i3 < 0) {
            gha.i(ij6.k(i3, "count (", ") must be greater than 0"));
            return;
        }
        int i4 = (i3 + i2) - 1;
        if (i2 > i4) {
            return;
        }
        while (true) {
            eVar.v((e) eVar.c.m(i4));
            if (i4 == i2) {
                return;
            } else {
                i4--;
            }
        }
    }
}
