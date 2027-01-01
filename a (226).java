package androidx.compose.runtime.internal;

import androidx.compose.runtime.d;
import defpackage.a54;
import defpackage.al1;
import defpackage.b54;
import defpackage.bh7;
import defpackage.c54;
import defpackage.h44;
import defpackage.hw6;
import defpackage.i44;
import defpackage.j44;
import defpackage.k44;
import defpackage.l44;
import defpackage.m44;
import defpackage.n44;
import defpackage.o44;
import defpackage.p44;
import defpackage.r44;
import defpackage.s44;
import defpackage.to8;
import defpackage.u44;
import defpackage.w44;
import defpackage.x44;
import defpackage.xla;
import defpackage.y44;
import defpackage.z44;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Function2, u44, w44, y44, z44, a54, b54, c54, h44, i44, j44, k44, l44, m44, n44, o44, p44, r44, s44 {
    public final int a;
    public final boolean b;
    public Object c;
    public to8 d;
    public ArrayList e;

    public a(int i2, boolean z, x44 x44Var) {
        this.a = i2;
        this.b = z;
        this.c = x44Var;
    }

    public final Object a(final Object obj, al1 al1Var, final int i2) {
        d dVar = (d) al1Var;
        dVar.P(this.a);
        i(dVar);
        int iM = dVar.e(this) ? hw6.M(2, 1) : hw6.M(1, 1);
        Object obj2 = this.c;
        obj2.getClass();
        xla.e(3, obj2);
        Object objInvoke = ((u44) obj2).invoke(obj, dVar, Integer.valueOf(iM | i2));
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl$invoke$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@NotNull al1 al1Var2, int i3) {
                    this.this$0.a(obj, al1Var2, bh7.T(i2) | 1);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    invoke((al1) obj3, ((Number) obj4).intValue());
                    return Unit.a;
                }
            };
        }
        return objInvoke;
    }

    public final Object b(final Object obj, final Object obj2, al1 al1Var, final int i2) {
        d dVar = (d) al1Var;
        dVar.P(this.a);
        i(dVar);
        int iM = dVar.e(this) ? hw6.M(2, 2) : hw6.M(1, 2);
        Object obj3 = this.c;
        obj3.getClass();
        xla.e(4, obj3);
        Object objInvoke = ((w44) obj3).invoke(obj, obj2, dVar, Integer.valueOf(iM | i2));
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl$invoke$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@NotNull al1 al1Var2, int i3) {
                    this.this$0.b(obj, obj2, al1Var2, bh7.T(i2) | 1);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    invoke((al1) obj4, ((Number) obj5).intValue());
                    return Unit.a;
                }
            };
        }
        return objInvoke;
    }

    public final Object c(final Object obj, final Object obj2, final Object obj3, al1 al1Var, final int i2) {
        d dVar = (d) al1Var;
        dVar.P(this.a);
        i(dVar);
        int iM = dVar.e(this) ? hw6.M(2, 3) : hw6.M(1, 3);
        Object obj4 = this.c;
        obj4.getClass();
        xla.e(5, obj4);
        Object objInvoke = ((y44) obj4).invoke(obj, obj2, obj3, dVar, Integer.valueOf(iM | i2));
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl$invoke$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@NotNull al1 al1Var2, int i3) {
                    this.this$0.c(obj, obj2, obj3, al1Var2, bh7.T(i2) | 1);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj5, Object obj6) {
                    invoke((al1) obj5, ((Number) obj6).intValue());
                    return Unit.a;
                }
            };
        }
        return objInvoke;
    }

    public final Object d(final Object obj, final Object obj2, final Object obj3, final Object obj4, al1 al1Var, final int i2) {
        d dVar = (d) al1Var;
        dVar.P(this.a);
        i(dVar);
        int iM = dVar.e(this) ? hw6.M(2, 4) : hw6.M(1, 4);
        Object obj5 = this.c;
        obj5.getClass();
        xla.e(6, obj5);
        Object objInvoke = ((z44) obj5).invoke(obj, obj2, obj3, obj4, dVar, Integer.valueOf(iM | i2));
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl$invoke$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@NotNull al1 al1Var2, int i3) {
                    this.this$0.d(obj, obj2, obj3, obj4, al1Var2, bh7.T(i2) | 1);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj6, Object obj7) {
                    invoke((al1) obj6, ((Number) obj7).intValue());
                    return Unit.a;
                }
            };
        }
        return objInvoke;
    }

    public final Object e(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, al1 al1Var, final int i2) {
        d dVar = (d) al1Var;
        dVar.P(this.a);
        i(dVar);
        int iM = dVar.e(this) ? hw6.M(2, 5) : hw6.M(1, 5);
        Object obj6 = this.c;
        obj6.getClass();
        xla.e(7, obj6);
        Object objInvoke = ((a54) obj6).invoke(obj, obj2, obj3, obj4, obj5, dVar, Integer.valueOf(i2 | iM));
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl$invoke$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@NotNull al1 al1Var2, int i3) {
                    this.this$0.e(obj, obj2, obj3, obj4, obj5, al1Var2, bh7.T(i2) | 1);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj7, Object obj8) {
                    invoke((al1) obj7, ((Number) obj8).intValue());
                    return Unit.a;
                }
            };
        }
        return objInvoke;
    }

    public final Object f(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, al1 al1Var, final int i2) {
        d dVar = (d) al1Var;
        dVar.P(this.a);
        i(dVar);
        int iM = dVar.e(this) ? hw6.M(2, 6) : hw6.M(1, 6);
        Object obj7 = this.c;
        obj7.getClass();
        xla.e(8, obj7);
        Object objInvoke = ((b54) obj7).invoke(obj, obj2, obj3, obj4, obj5, obj6, dVar, Integer.valueOf(i2 | iM));
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl$invoke$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@NotNull al1 al1Var2, int i3) {
                    this.this$0.f(obj, obj2, obj3, obj4, obj5, obj6, al1Var2, bh7.T(i2) | 1);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                    invoke((al1) obj8, ((Number) obj9).intValue());
                    return Unit.a;
                }
            };
        }
        return objInvoke;
    }

    public final Object g(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, al1 al1Var, final int i2) {
        d dVar = (d) al1Var;
        dVar.P(this.a);
        i(dVar);
        int iM = dVar.e(this) ? hw6.M(2, 8) : hw6.M(1, 8);
        Object obj9 = this.c;
        obj9.getClass();
        xla.e(10, obj9);
        Object objInvoke = ((h44) obj9).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, dVar, Integer.valueOf(i2 | iM));
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl$invoke$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@NotNull al1 al1Var2, int i3) {
                    this.this$0.g(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, al1Var2, bh7.T(i2) | 1);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj10, Object obj11) {
                    invoke((al1) obj10, ((Number) obj11).intValue());
                    return Unit.a;
                }
            };
        }
        return objInvoke;
    }

    public final Object h(final Object obj, final Object obj2, final Object obj3, final Object obj4, final Object obj5, final Object obj6, final Object obj7, final Object obj8, final Object obj9, al1 al1Var, final int i2) {
        d dVar = (d) al1Var;
        dVar.P(this.a);
        i(dVar);
        int iM = dVar.e(this) ? hw6.M(2, 9) : hw6.M(1, 9);
        Object obj10 = this.c;
        obj10.getClass();
        xla.e(11, obj10);
        Object objInvoke = ((i44) obj10).invoke(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, dVar, Integer.valueOf(i2 | iM));
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaImpl$invoke$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@NotNull al1 al1Var2, int i3) {
                    this.this$0.h(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, al1Var2, bh7.T(i2) | 1);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj11, Object obj12) {
                    invoke((al1) obj11, ((Number) obj12).intValue());
                    return Unit.a;
                }
            };
        }
        return objInvoke;
    }

    public final void i(al1 al1Var) {
        to8 to8VarV;
        if (!this.b || (to8VarV = ((d) al1Var).v()) == null) {
            return;
        }
        to8VarV.a |= 1;
        if (hw6.k0(this.d, to8VarV)) {
            this.d = to8VarV;
            return;
        }
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.e = arrayList2;
            arrayList2.add(to8VarV);
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (hw6.k0((to8) arrayList.get(i2), to8VarV)) {
                arrayList.set(i2, to8VarV);
                return;
            }
        }
        arrayList.add(to8VarV);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        d dVar = (d) ((al1) obj);
        dVar.P(this.a);
        i(dVar);
        int iM = iIntValue | (dVar.e(this) ? hw6.M(2, 0) : hw6.M(1, 0));
        Object obj3 = this.c;
        obj3.getClass();
        xla.e(2, obj3);
        Object objInvoke = ((Function2) obj3).invoke(dVar, Integer.valueOf(iM));
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            xla.e(2, this);
            to8VarR.d = this;
        }
        return objInvoke;
    }

    @Override // defpackage.u44
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return a(obj, (al1) obj2, ((Number) obj3).intValue());
    }

    @Override // defpackage.w44
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return b(obj, obj2, (al1) obj3, ((Number) obj4).intValue());
    }

    @Override // defpackage.y44
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return c(obj, obj2, obj3, (al1) obj4, ((Number) obj5).intValue());
    }

    @Override // defpackage.z44
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return d(obj, obj2, obj3, obj4, (al1) obj5, ((Number) obj6).intValue());
    }

    @Override // defpackage.a54
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return e(obj, obj2, obj3, obj4, obj5, (al1) obj6, ((Number) obj7).intValue());
    }

    @Override // defpackage.b54
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return f(obj, obj2, obj3, obj4, obj5, obj6, (al1) obj7, ((Number) obj8).intValue());
    }

    @Override // defpackage.h44
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        return g(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, (al1) obj9, ((Number) obj10).intValue());
    }

    @Override // defpackage.i44
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
        return h(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, (al1) obj10, ((Number) obj11).intValue());
    }
}
