package defpackage;

import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.focus.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nt3 implements dm6, cm6 {
    public final Function1 a;
    public nt3 b;
    public final es6 c;
    public final es6 d;

    public nt3(Function1 function1) {
        function1.getClass();
        this.a = function1;
        this.c = new es6(new nt3[16]);
        this.d = new es6(new d[16]);
    }

    public final void c(d dVar) {
        this.d.b(dVar);
        nt3 nt3Var = this.b;
        if (nt3Var != null) {
            nt3Var.c(dVar);
        }
    }

    public final void e(es6 es6Var) {
        es6 es6Var2 = this.d;
        es6Var2.c(es6Var2.c, es6Var);
        nt3 nt3Var = this.b;
        if (nt3Var != null) {
            nt3Var.e(es6Var);
        }
    }

    public final void f() {
        FocusStateImpl focusStateImpl;
        Boolean bool;
        es6 es6Var = this.d;
        int i2 = es6Var.c;
        if (i2 != 0) {
            int i3 = 0;
            if (i2 != 1) {
                d dVar = null;
                Boolean bool2 = null;
                if (i2 > 0) {
                    Object[] objArr = es6Var.a;
                    d dVar2 = null;
                    do {
                        d dVar3 = (d) objArr[i3];
                        switch (mt3.$EnumSwitchMapping$0[dVar3.e.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                                bool2 = Boolean.FALSE;
                                dVar2 = dVar3;
                                break;
                            case 5:
                                if (bool2 == null) {
                                    bool2 = Boolean.TRUE;
                                }
                                break;
                            case 6:
                                bool2 = Boolean.FALSE;
                                break;
                        }
                        i3++;
                    } while (i3 < i2);
                    bool = bool2;
                    dVar = dVar2;
                } else {
                    bool = null;
                }
                if (dVar == null || (focusStateImpl = dVar.e) == null) {
                    focusStateImpl = Intrinsics.b(bool, Boolean.TRUE) ? FocusStateImpl.Deactivated : FocusStateImpl.Inactive;
                }
            } else {
                focusStateImpl = ((d) es6Var.a[0]).e;
            }
        } else {
            focusStateImpl = FocusStateImpl.Inactive;
        }
        this.a.invoke(focusStateImpl);
        nt3 nt3Var = this.b;
        if (nt3Var != null) {
            nt3Var.f();
        }
    }

    @Override // defpackage.dm6
    public final qb8 getKey() {
        return b.a;
    }

    public final void h(d dVar) {
        this.d.k(dVar);
        nt3 nt3Var = this.b;
        if (nt3Var != null) {
            nt3Var.h(dVar);
        }
    }

    public final void i(es6 es6Var) {
        this.d.l(es6Var);
        nt3 nt3Var = this.b;
        if (nt3Var != null) {
            nt3Var.i(es6Var);
        }
    }

    @Override // defpackage.cm6
    public final void u(fm6 fm6Var) {
        fm6Var.getClass();
        qb8 qb8Var = b.a;
        nt3 nt3Var = (nt3) fm6Var.b(qb8Var);
        if (!Intrinsics.b(nt3Var, this.b)) {
            nt3 nt3Var2 = this.b;
            es6 es6Var = this.d;
            if (nt3Var2 != null) {
                nt3Var2.c.k(this);
                nt3Var2.i(es6Var);
            }
            this.b = nt3Var;
            if (nt3Var != null) {
                nt3Var.c.b(this);
                nt3Var.e(es6Var);
            }
        }
        this.b = (nt3) fm6Var.b(qb8Var);
    }

    @Override // defpackage.dm6
    public final Object getValue() {
        return this;
    }
}
