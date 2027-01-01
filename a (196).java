package androidx.compose.ui.focus;

import androidx.compose.ui.platform.i;
import defpackage.al1;
import defpackage.bm6;
import defpackage.bp8;
import defpackage.ck6;
import defpackage.d12;
import defpackage.ej0;
import defpackage.es6;
import defpackage.eu3;
import defpackage.ff7;
import defpackage.hya;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.nt3;
import defpackage.qb8;
import defpackage.rla;
import defpackage.se7;
import defpackage.u44;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final boolean a(d dVar, Function1 function1) {
        FocusStateImpl focusStateImpl = dVar.e;
        int[] iArr = ff7.$EnumSwitchMapping$0;
        switch (iArr[focusStateImpl.ordinal()]) {
            case 1:
            case 2:
                d dVar2 = dVar.f;
                if (dVar2 == null) {
                    j2b.h("ActiveParent must have a focusedChild");
                    return false;
                }
                switch (iArr[dVar2.e.ordinal()]) {
                    case 1:
                        return a(dVar2, function1) || ((Boolean) function1.invoke(dVar2)).booleanValue();
                    case 2:
                        return a(dVar2, function1) || f(dVar, dVar2, 2, function1);
                    case 3:
                    case 4:
                        return f(dVar, dVar2, 2, function1);
                    case 5:
                    case 6:
                        j2b.h("ActiveParent must have a focusedChild");
                        return false;
                    default:
                        l2c.g();
                        return false;
                }
            case 3:
            case 4:
            case 5:
                return k(dVar, function1);
            case 6:
                return k(dVar, function1) || ((Boolean) function1.invoke(dVar)).booleanValue();
            default:
                l2c.g();
                return false;
        }
    }

    public static final boolean b(bp8 bp8Var, bp8 bp8Var2, bp8 bp8Var3, int i2) {
        float f;
        float f2;
        boolean zC = c(i2, bp8Var3, bp8Var);
        float f3 = bp8Var3.b;
        float f4 = bp8Var3.d;
        float f5 = bp8Var3.a;
        float f6 = bp8Var3.c;
        float f7 = bp8Var.d;
        float f8 = bp8Var.b;
        float f9 = bp8Var.c;
        float f10 = bp8Var.a;
        if (zC || !c(i2, bp8Var2, bp8Var)) {
            return false;
        }
        if (i2 == 3) {
            if (f10 < f6) {
                return true;
            }
        } else if (i2 == 4) {
            if (f9 > f5) {
                return true;
            }
        } else if (i2 == 5) {
            if (f8 < f4) {
                return true;
            }
        } else {
            if (i2 != 6) {
                j2b.h("This function should only be used for 2-D focus search");
                return false;
            }
            if (f7 > f3) {
                return true;
            }
        }
        if (i2 == 3 || i2 == 4) {
            return true;
        }
        if (i2 == 3) {
            f = f10 - bp8Var2.c;
        } else if (i2 == 4) {
            f = bp8Var2.a - f9;
        } else if (i2 == 5) {
            f = f8 - bp8Var2.d;
        } else {
            if (i2 != 6) {
                j2b.h("This function should only be used for 2-D focus search");
                return false;
            }
            f = bp8Var2.b - f7;
        }
        float fMax = Math.max(0.0f, f);
        if (i2 == 3) {
            f2 = f10 - f5;
        } else if (i2 == 4) {
            f2 = f6 - f9;
        } else if (i2 == 5) {
            f2 = f8 - f3;
        } else {
            if (i2 != 6) {
                j2b.h("This function should only be used for 2-D focus search");
                return false;
            }
            f2 = f4 - f7;
        }
        return fMax < Math.max(1.0f, f2);
    }

    public static final boolean c(int i2, bp8 bp8Var, bp8 bp8Var2) {
        if (i2 == 3 || i2 == 4) {
            if (bp8Var.d > bp8Var2.b && bp8Var.b < bp8Var2.d) {
                return true;
            }
        } else {
            if (i2 != 5 && i2 != 6) {
                j2b.h("This function should only be used for 2-D focus search");
                return false;
            }
            if (bp8Var.c > bp8Var2.a && bp8Var.a < bp8Var2.c) {
                return true;
            }
        }
        return false;
    }

    public static final d d(es6 es6Var, bp8 bp8Var, int i2) {
        bp8 bp8VarE;
        d dVar = null;
        if (i2 == 3) {
            bp8VarE = bp8Var.e(bp8Var.d() + 1.0f, 0.0f);
        } else if (i2 == 4) {
            bp8VarE = bp8Var.e(-(bp8Var.d() + 1.0f), 0.0f);
        } else if (i2 == 5) {
            bp8VarE = bp8Var.e(0.0f, bp8Var.c() + 1.0f);
        } else {
            if (i2 != 6) {
                j2b.h("This function should only be used for 2-D focus search");
                return null;
            }
            bp8VarE = bp8Var.e(0.0f, -(bp8Var.c() + 1.0f));
        }
        int i3 = es6Var.c;
        if (i3 > 0) {
            Object[] objArr = es6Var.a;
            int i4 = 0;
            do {
                d dVar2 = (d) objArr[i4];
                if (d12.G(dVar2)) {
                    bp8 bp8VarY = d12.y(dVar2);
                    if (h(i2, bp8VarY, bp8Var) && (!h(i2, bp8VarE, bp8Var) || b(bp8Var, bp8VarY, bp8VarE, i2) || (!b(bp8Var, bp8VarE, bp8VarY, i2) && i(i2, bp8Var, bp8VarY) < i(i2, bp8Var, bp8VarE)))) {
                        dVar = dVar2;
                        bp8VarE = bp8VarY;
                    }
                }
                i4++;
            } while (i4 < i3);
        }
        return dVar;
    }

    public static final boolean e(d dVar, Function1 function1) {
        FocusStateImpl focusStateImpl = dVar.e;
        es6 es6Var = dVar.d;
        switch (ff7.$EnumSwitchMapping$0[focusStateImpl.ordinal()]) {
            case 1:
            case 2:
                d dVar2 = dVar.f;
                if (dVar2 != null) {
                    return e(dVar2, function1) || f(dVar, dVar2, 1, function1);
                }
                j2b.h("ActiveParent must have a focusedChild");
                return false;
            case 3:
            case 4:
            case 5:
                Arrays.sort(es6Var.a, 0, es6Var.c, new se7(24));
                int i2 = es6Var.c;
                if (i2 > 0) {
                    Object[] objArr = es6Var.a;
                    int i3 = 0;
                    while (true) {
                        d dVar3 = (d) objArr[i3];
                        if (!d12.G(dVar3) || !e(dVar3, function1)) {
                            i3++;
                            if (i3 >= i2) {
                                break;
                            }
                        }
                    }
                }
            case 6:
                return ((Boolean) function1.invoke(dVar)).booleanValue();
            default:
                l2c.g();
                return false;
        }
    }

    public static final boolean f(final d dVar, final d dVar2, final int i2, final Function1 function1) {
        if (l(dVar, dVar2, i2, function1)) {
            return true;
        }
        new Function1<ej0, Boolean>() { // from class: androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Nullable
            public final Boolean invoke(@NotNull ej0 ej0Var) {
                ej0Var.getClass();
                boolean zL = a.l(dVar, dVar2, i2, function1);
                Boolean boolValueOf = Boolean.valueOf(zL);
                if (zL || !ej0Var.a()) {
                    return boolValueOf;
                }
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    return invoke((ej0) null);
                }
                j2b.c();
                return null;
            }
        };
        return false;
    }

    public static final boolean g(final d dVar, final d dVar2, final int i2, final Function1 function1) {
        if (m(dVar, dVar2, i2, function1)) {
            return true;
        }
        new Function1<ej0, Boolean>() { // from class: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Nullable
            public final Boolean invoke(@NotNull ej0 ej0Var) {
                ej0Var.getClass();
                boolean zM = a.m(dVar, dVar2, i2, function1);
                Boolean boolValueOf = Boolean.valueOf(zM);
                if (zM || !ej0Var.a()) {
                    return boolValueOf;
                }
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    return invoke((ej0) null);
                }
                j2b.c();
                return null;
            }
        };
        return false;
    }

    public static final boolean h(int i2, bp8 bp8Var, bp8 bp8Var2) {
        float f = bp8Var.b;
        float f2 = bp8Var.d;
        float f3 = bp8Var.a;
        float f4 = bp8Var.c;
        float f5 = bp8Var2.b;
        float f6 = bp8Var2.d;
        float f7 = bp8Var2.a;
        float f8 = bp8Var2.c;
        if (i2 == 3) {
            if ((f8 > f4 || f7 >= f4) && f7 > f3) {
                return true;
            }
        } else if (i2 == 4) {
            if ((f7 < f3 || f8 <= f3) && f8 < f4) {
                return true;
            }
        } else if (i2 == 5) {
            if ((f6 > f2 || f5 >= f2) && f5 > f) {
                return true;
            }
        } else {
            if (i2 != 6) {
                j2b.h("This function should only be used for 2-D focus search");
                return false;
            }
            if ((f5 < f || f6 <= f) && f6 < f2) {
                return true;
            }
        }
        return false;
    }

    public static final long i(int i2, bp8 bp8Var, bp8 bp8Var2) {
        float f;
        float fC;
        float fC2;
        float f2 = bp8Var.b;
        float f3 = bp8Var.a;
        float f4 = bp8Var2.b;
        float f5 = bp8Var2.a;
        if (i2 == 3) {
            f = f3 - bp8Var2.c;
        } else if (i2 == 4) {
            f = f5 - bp8Var.c;
        } else if (i2 == 5) {
            f = f2 - bp8Var2.d;
        } else {
            if (i2 != 6) {
                j2b.h("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = f4 - bp8Var.d;
        }
        long jAbs = (long) Math.abs(Math.max(0.0f, f));
        if (i2 == 3 || i2 == 4) {
            fC = (bp8Var.c() / 2.0f) + f2;
            fC2 = (bp8Var2.c() / 2.0f) + f4;
        } else {
            if (i2 != 5 && i2 != 6) {
                j2b.h("This function should only be used for 2-D focus search");
                return 0L;
            }
            fC = (bp8Var.d() / 2.0f) + f3;
            fC2 = (bp8Var2.d() / 2.0f) + f5;
        }
        long jAbs2 = (long) Math.abs(fC - fC2);
        return (jAbs2 * jAbs2) + (13 * jAbs * jAbs);
    }

    public static final bm6 j(bm6 bm6Var, final Function1 function1) {
        bm6Var.getClass();
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.ui.focus.FocusChangedModifierKt$onFocusChanged$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i2) {
                bm6Var2.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-1741761824);
                dVar.O(-492369756);
                Object objF = dVar.F();
                if (objF == zk1.a) {
                    objF = androidx.compose.runtime.e.f(null, ck6.e);
                    dVar.V(objF);
                }
                dVar.p(false);
                final zr6 zr6Var = (zr6) objF;
                final Function1<eu3, Unit> function2 = function1;
                final Function1<eu3, Unit> function3 = new Function1<eu3, Unit>() { // from class: androidx.compose.ui.focus.FocusChangedModifierKt$onFocusChanged$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public final void invoke(@NotNull eu3 eu3Var) {
                        eu3Var.getClass();
                        if (Intrinsics.b(zr6Var.getValue(), eu3Var)) {
                            return;
                        }
                        zr6Var.setValue(eu3Var);
                        function2.invoke(eu3Var);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((eu3) obj);
                        return Unit.a;
                    }
                };
                qb8 qb8Var = b.a;
                bm6 bm6VarA = androidx.compose.ui.b.a(zl6.a, i.a, new u44() { // from class: androidx.compose.ui.focus.FocusEventModifierKt$onFocusEvent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @NotNull
                    public final bm6 invoke(@NotNull bm6 bm6Var3, @Nullable al1 al1Var2, int i3) {
                        bm6Var3.getClass();
                        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                        dVar2.O(607036704);
                        Function1<eu3, Unit> function4 = function3;
                        dVar2.O(1157296644);
                        boolean zE = dVar2.e(function4);
                        Object objF2 = dVar2.F();
                        if (zE || objF2 == zk1.a) {
                            objF2 = new nt3(function4);
                            dVar2.V(objF2);
                        }
                        dVar2.p(false);
                        final nt3 nt3Var = (nt3) objF2;
                        hya.f(new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusEventModifierKt$onFocusEvent$2.1
                            {
                                super(0);
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m72invoke() {
                                nt3 nt3Var2 = nt3Var;
                                if (nt3Var2.d.i()) {
                                    nt3Var2.a.invoke(FocusStateImpl.Inactive);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m72invoke();
                                return Unit.a;
                            }
                        }, dVar2);
                        dVar2.p(false);
                        return nt3Var;
                    }

                    @Override // defpackage.u44
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
                    }
                });
                dVar.p(false);
                return bm6VarA;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }

    public static final boolean k(d dVar, Function1 function1) {
        es6 es6Var = dVar.d;
        Arrays.sort(es6Var.a, 0, es6Var.c, new se7(24));
        es6 es6Var2 = dVar.d;
        int i2 = es6Var2.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = es6Var2.a;
            do {
                d dVar2 = (d) objArr[i3];
                if (d12.G(dVar2) && a(dVar2, function1)) {
                    return true;
                }
                i3--;
            } while (i3 >= 0);
        }
        return false;
    }

    public static final boolean l(d dVar, d dVar2, int i2, Function1 function1) {
        FocusStateImpl focusStateImpl = dVar.e;
        es6 es6Var = dVar.d;
        if (focusStateImpl != FocusStateImpl.ActiveParent && focusStateImpl != FocusStateImpl.DeactivatedParent) {
            j2b.h("This function should only be used within a parent that has focus.");
            return false;
        }
        Arrays.sort(es6Var.a, 0, es6Var.c, new se7(24));
        if (i2 == 1) {
            int i3 = new IntRange(0, es6Var.c - 1, 1).b;
            if (i3 >= 0) {
                boolean z = false;
                int i4 = 0;
                while (true) {
                    if (z) {
                        d dVar3 = (d) es6Var.a[i4];
                        if (d12.G(dVar3) && e(dVar3, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.b(es6Var.a[i4], dVar2)) {
                        z = true;
                    }
                    if (i4 == i3) {
                        break;
                    }
                    i4++;
                }
            }
            if (i2 == 1 || dVar.e == FocusStateImpl.DeactivatedParent || dVar.c == null) {
                return false;
            }
            return ((Boolean) function1.invoke(dVar)).booleanValue();
        }
        if (i2 != 2) {
            j2b.h("This function should only be used for 1-D focus search");
            return false;
        }
        int i5 = new IntRange(0, es6Var.c - 1, 1).b;
        if (i5 >= 0) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    d dVar4 = (d) es6Var.a[i5];
                    if (d12.G(dVar4) && a(dVar4, function1)) {
                        return true;
                    }
                }
                if (Intrinsics.b(es6Var.a[i5], dVar2)) {
                    z2 = true;
                }
                if (i5 == 0) {
                    break;
                }
                i5--;
            }
        }
        if (i2 == 1) {
            return ((Boolean) function1.invoke(dVar)).booleanValue();
        }
        return false;
    }

    public static final boolean m(d dVar, d dVar2, int i2, Function1 function1) {
        d dVarD;
        es6 es6Var = dVar.d;
        es6 es6Var2 = new es6(new d[es6Var.c]);
        es6Var2.c(0, es6Var);
        while (es6Var2.j() && (dVarD = d(es6Var2, d12.y(dVar2), i2)) != null) {
            if (!dVarD.e.isDeactivated()) {
                return ((Boolean) function1.invoke(dVarD)).booleanValue();
            }
            if (g(dVarD, dVar2, i2, function1)) {
                return true;
            }
            es6Var2.k(dVarD);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6 A[RETURN] */
    public static final boolean n(d dVar, int i2, Function1 function1) {
        bp8 bp8Var;
        dVar.getClass();
        FocusStateImpl focusStateImpl = dVar.e;
        int[] iArr = rla.$EnumSwitchMapping$0;
        switch (iArr[focusStateImpl.ordinal()]) {
            case 1:
            case 2:
                d dVar2 = dVar.f;
                if (dVar2 == null) {
                    j2b.h("ActiveParent must have a focusedChild");
                    return false;
                }
                switch (iArr[dVar2.e.ordinal()]) {
                    case 1:
                    case 2:
                        if (!n(dVar2, i2, function1)) {
                            FocusStateImpl focusStateImpl2 = dVar2.e;
                            if (focusStateImpl2 != FocusStateImpl.ActiveParent && focusStateImpl2 != FocusStateImpl.DeactivatedParent) {
                                j2b.h("Check failed.");
                                return false;
                            }
                            d dVarU = d12.u(dVar2);
                            if (dVarU == null) {
                                j2b.h("ActiveParent must have a focusedChild");
                                return false;
                            }
                            if (!g(dVar, dVarU, i2, function1)) {
                                return false;
                            }
                        }
                        return true;
                    case 3:
                    case 4:
                        return g(dVar, dVar2, i2, function1);
                    case 5:
                    case 6:
                        j2b.h("ActiveParent must have a focusedChild");
                        return false;
                    default:
                        l2c.g();
                        return false;
                }
            case 3:
            case 4:
                es6 es6VarB = d12.b(dVar);
                if (es6VarB.c <= 1) {
                    d dVar3 = (d) (es6VarB.i() ? null : es6VarB.a[0]);
                    if (dVar3 != null) {
                        return ((Boolean) function1.invoke(dVar3)).booleanValue();
                    }
                } else {
                    if (i2 == 4 || i2 == 6) {
                        bp8 bp8VarY = d12.y(dVar);
                        float f = bp8VarY.a;
                        float f2 = bp8VarY.b;
                        bp8Var = new bp8(f, f2, f, f2);
                    } else {
                        if (i2 != 3 && i2 != 5) {
                            j2b.h("This function should only be used for 2-D focus search");
                            return false;
                        }
                        bp8 bp8VarY2 = d12.y(dVar);
                        float f3 = bp8VarY2.c;
                        float f4 = bp8VarY2.d;
                        bp8Var = new bp8(f3, f4, f3, f4);
                    }
                    d dVarD = d(es6VarB, bp8Var, i2);
                    if (dVarD != null) {
                        return ((Boolean) function1.invoke(dVarD)).booleanValue();
                    }
                }
                return false;
            case 5:
                return false;
            case 6:
                return ((Boolean) function1.invoke(dVar)).booleanValue();
            default:
                l2c.g();
                return false;
        }
    }
}
