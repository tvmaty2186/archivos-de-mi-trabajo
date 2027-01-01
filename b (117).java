package androidx.compose.ui;

import androidx.compose.runtime.d;
import androidx.compose.ui.focus.FocusStateImpl;
import defpackage.al1;
import defpackage.am6;
import defpackage.bm6;
import defpackage.cu3;
import defpackage.du3;
import defpackage.hya;
import defpackage.j2b;
import defpackage.lt3;
import defpackage.nt3;
import defpackage.u44;
import defpackage.xla;
import defpackage.yk1;
import defpackage.zk1;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final u44 a = null;
    public static final u44 b = null;

    static {
        ComposedModifierKt$WrapFocusEventModifier$1 composedModifierKt$WrapFocusEventModifier$1 = new u44() { // from class: androidx.compose.ui.ComposedModifierKt$WrapFocusEventModifier$1
            @NotNull
            public final nt3 invoke(@NotNull lt3 lt3Var, @Nullable al1 al1Var, int i2) {
                lt3Var.getClass();
                d dVar = (d) al1Var;
                dVar.O(-1790596922);
                dVar.O(1157296644);
                boolean zE = dVar.e(lt3Var);
                Object objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new nt3(new ComposedModifierKt$WrapFocusEventModifier$1$modifier$1$1(lt3Var));
                    dVar.V(objF);
                }
                dVar.p(false);
                final nt3 nt3Var = (nt3) objF;
                hya.f(new Function0<Unit>() { // from class: androidx.compose.ui.ComposedModifierKt$WrapFocusEventModifier$1.1
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m71invoke() {
                        nt3 nt3Var2 = nt3Var;
                        if (nt3Var2.d.i()) {
                            nt3Var2.a.invoke(FocusStateImpl.Inactive);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m71invoke();
                        return Unit.a;
                    }
                }, dVar);
                dVar.p(false);
                return nt3Var;
            }

            @Override // defpackage.u44
            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                if (obj == null) {
                    return invoke((lt3) null, (al1) obj2, ((Number) obj3).intValue());
                }
                j2b.c();
                return null;
            }
        };
        ComposedModifierKt$WrapFocusRequesterModifier$1 composedModifierKt$WrapFocusRequesterModifier$1 = new u44() { // from class: androidx.compose.ui.ComposedModifierKt$WrapFocusRequesterModifier$1
            @NotNull
            public final du3 invoke(@NotNull cu3 cu3Var, @Nullable al1 al1Var, int i2) {
                cu3Var.getClass();
                d dVar = (d) al1Var;
                dVar.O(945678692);
                dVar.O(1157296644);
                boolean zE = dVar.e(cu3Var);
                Object objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new du3(cu3Var.g());
                    dVar.V(objF);
                }
                dVar.p(false);
                du3 du3Var = (du3) objF;
                dVar.p(false);
                return du3Var;
            }

            @Override // defpackage.u44
            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                if (obj == null) {
                    return invoke((cu3) null, (al1) obj2, ((Number) obj3).intValue());
                }
                j2b.c();
                return null;
            }
        };
    }

    public static final bm6 a(bm6 bm6Var, Function1 function1, u44 u44Var) {
        bm6Var.getClass();
        function1.getClass();
        u44Var.getClass();
        return bm6Var.w(new yk1(function1, u44Var));
    }

    public static final bm6 b(al1 al1Var, bm6 bm6Var) {
        al1Var.getClass();
        bm6Var.getClass();
        if (bm6Var.b(new Function1<am6, Boolean>() { // from class: androidx.compose.ui.ComposedModifierKt$materialize$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull am6 am6Var) {
                am6Var.getClass();
                return Boolean.valueOf(!(am6Var instanceof yk1));
            }
        })) {
            return bm6Var;
        }
        final d dVar = (d) al1Var;
        dVar.O(1219399079);
        bm6 bm6Var2 = (bm6) bm6Var.a(zl6.a, new Function2<bm6, am6, bm6>() { // from class: androidx.compose.ui.ComposedModifierKt$materialize$result$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var3, @NotNull am6 am6Var) {
                bm6Var3.getClass();
                am6Var.getClass();
                boolean z = am6Var instanceof yk1;
                bm6 bm6VarB = am6Var;
                if (z) {
                    u44 u44Var = ((yk1) am6Var).c;
                    xla.e(3, u44Var);
                    bm6VarB = b.b(dVar, (bm6) u44Var.invoke(zl6.a, dVar, 0));
                }
                return bm6Var3.w(bm6VarB);
            }
        });
        dVar.p(false);
        return bm6Var2;
    }
}
