package androidx.compose.ui.node;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.bm6;
import defpackage.j7b;
import defpackage.la6;
import defpackage.xe2;
import defpackage.xk1;
import defpackage.zo5;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final /* synthetic */ a a = new a();
    public static final Function0 b;
    public static final Function2 c;
    public static final Function2 d;
    public static final Function2 e;
    public static final Function2 f;
    public static final Function2 g;

    static {
        zo5 zo5Var = e.R;
        b = e.S;
        c = new Function2<xk1, bm6, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1
            public final void invoke(@NotNull xk1 xk1Var, @NotNull bm6 bm6Var) {
                xk1Var.getClass();
                bm6Var.getClass();
                ((e) xk1Var).C(bm6Var);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((xk1) obj, (bm6) obj2);
                return Unit.a;
            }
        };
        d = new Function2<xk1, xe2, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetDensity$1
            public final void invoke(@NotNull xk1 xk1Var, @NotNull xe2 xe2Var) {
                xk1Var.getClass();
                xe2Var.getClass();
                ((e) xk1Var).A(xe2Var);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((xk1) obj, (xe2) obj2);
                return Unit.a;
            }
        };
        e = new Function2<xk1, la6, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetMeasurePolicy$1
            public final void invoke(@NotNull xk1 xk1Var, @NotNull la6 la6Var) {
                xk1Var.getClass();
                la6Var.getClass();
                ((e) xk1Var).B(la6Var);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((xk1) obj, (la6) obj2);
                return Unit.a;
            }
        };
        f = new Function2<xk1, LayoutDirection, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetLayoutDirection$1
            public final void invoke(@NotNull xk1 xk1Var, @NotNull LayoutDirection layoutDirection) {
                xk1Var.getClass();
                layoutDirection.getClass();
                e eVar = (e) xk1Var;
                if (eVar.q != layoutDirection) {
                    eVar.q = layoutDirection;
                    eVar.y(false);
                    e eVarJ = eVar.j();
                    if (eVarJ != null) {
                        eVarJ.n();
                    }
                    eVar.o();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((xk1) obj, (LayoutDirection) obj2);
                return Unit.a;
            }
        };
        g = new Function2<xk1, j7b, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetViewConfiguration$1
            public final void invoke(@NotNull xk1 xk1Var, @NotNull j7b j7bVar) {
                xk1Var.getClass();
                j7bVar.getClass();
                e eVar = (e) xk1Var;
                eVar.getClass();
                j7bVar.getClass();
                eVar.r = j7bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((xk1) obj, (j7b) obj2);
                return Unit.a;
            }
        };
    }
}
