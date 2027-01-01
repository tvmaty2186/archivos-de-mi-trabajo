package defpackage;

import androidx.compose.ui.node.e;
import androidx.compose.ui.node.h;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class em6 implements Function0 {
    public final e a;
    public final dm6 b;
    public em6 c;
    public em6 d;
    public boolean e;
    public final es6 f;

    public em6(e eVar, dm6 dm6Var) {
        eVar.getClass();
        dm6Var.getClass();
        this.a = eVar;
        this.b = dm6Var;
        this.f = new es6(new h[16]);
    }

    public final void a() {
        this.e = false;
        es6 es6Var = this.f;
        int i2 = es6Var.c;
        if (i2 > 0) {
            Object[] objArr = es6Var.a;
            int i3 = 0;
            do {
                h hVar = (h) objArr[i3];
                hVar.b.u(h.f);
                hVar.d = false;
                i3++;
            } while (i3 < i2);
        }
        c(this.b.getKey(), false);
    }

    public final dm6 b(qb8 qb8Var) {
        em6 em6Var;
        dm6 dm6VarB;
        qb8Var.getClass();
        dm6 dm6Var = this.b;
        if (Intrinsics.b(dm6Var.getKey(), qb8Var)) {
            return dm6Var;
        }
        em6 em6Var2 = this.d;
        if (em6Var2 != null && (dm6VarB = em6Var2.b(qb8Var)) != null) {
            return dm6VarB;
        }
        e eVarJ = this.a.j();
        if (eVarJ == null || (em6Var = eVarJ.H) == null) {
            return null;
        }
        return em6Var.b(qb8Var);
    }

    public final void c(qb8 qb8Var, boolean z) {
        Unit unit;
        es6 es6VarL;
        int i2;
        mi7 mi7Var;
        if (z && Intrinsics.b(this.b.getKey(), qb8Var)) {
            return;
        }
        es6 es6Var = this.f;
        int i3 = es6Var.c;
        int i4 = 0;
        if (i3 > 0) {
            Object[] objArr = es6Var.a;
            int i5 = 0;
            do {
                h hVar = (h) objArr[i5];
                hVar.getClass();
                qb8Var.getClass();
                if (hVar.c.f(qb8Var) && (mi7Var = hVar.a.a.g) != null) {
                    es6 es6Var2 = ((AndroidComposeView) mi7Var).h0;
                    if (!es6Var2.f(hVar)) {
                        es6Var2.b(hVar);
                    }
                }
                i5++;
            } while (i5 < i3);
        }
        em6 em6Var = this.c;
        if (em6Var != null) {
            em6Var.c(qb8Var, true);
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit != null || (i2 = (es6VarL = this.a.l()).c) <= 0) {
            return;
        }
        Object[] objArr2 = es6VarL.a;
        do {
            ((e) objArr2[i4]).G.c(qb8Var, true);
            i4++;
        } while (i4 < i2);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (this.e) {
            c(this.b.getKey(), false);
        }
        return Unit.a;
    }
}
