package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.cp5;
import defpackage.ia6;
import defpackage.ma6;
import defpackage.sa2;
import defpackage.uq7;
import defpackage.ve;
import defpackage.vq7;
import defpackage.wi7;
import defpackage.wo5;
import defpackage.xi7;
import defpackage.y73;
import defpackage.zg0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends ve implements wo5 {
    public final wi7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(wi7 wi7Var, Function1 function1) {
        super(function1);
        wi7Var.getClass();
        function1.getClass();
        this.c = wi7Var;
    }

    public final boolean equals(Object obj) {
        j jVar = obj instanceof j ? (j) obj : null;
        if (jVar == null) {
            return false;
        }
        return Intrinsics.b(this.c, jVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.wo5
    public final y73 l(final ma6 ma6Var, ia6 ia6Var, long j) {
        ma6Var.getClass();
        ia6Var.getClass();
        androidx.compose.ui.node.e eVar = ((cp5) ma6Var).a;
        LayoutDirection layoutDirection = eVar.q;
        xi7 xi7Var = (xi7) this.c;
        xi7Var.getClass();
        layoutDirection.getClass();
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        if (Float.compare(layoutDirection == layoutDirection2 ? xi7Var.a : xi7Var.c, 0.0f) >= 0 && Float.compare(xi7Var.b, 0.0f) >= 0) {
            LayoutDirection layoutDirection3 = eVar.q;
            xi7Var.getClass();
            layoutDirection3.getClass();
            if (Float.compare(layoutDirection3 == layoutDirection2 ? xi7Var.c : xi7Var.a, 0.0f) >= 0 && Float.compare(xi7Var.d, 0.0f) >= 0) {
                LayoutDirection layoutDirection4 = eVar.q;
                xi7Var.getClass();
                layoutDirection4.getClass();
                int iB = ma6Var.B(layoutDirection4 == layoutDirection2 ? xi7Var.a : xi7Var.c);
                LayoutDirection layoutDirection5 = eVar.q;
                xi7Var.getClass();
                layoutDirection5.getClass();
                int iB2 = ma6Var.B(layoutDirection5 == layoutDirection2 ? xi7Var.c : xi7Var.a) + iB;
                int iB3 = ma6Var.B(xi7Var.d) + ma6Var.B(xi7Var.b);
                final vq7 vq7VarB = ia6Var.b(sa2.L(-iB2, -iB3, j));
                return ma6.n(ma6Var, sa2.i(vq7VarB.a + iB2, j), sa2.h(vq7VarB.b + iB3, j), new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.PaddingValuesModifier$measure$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(@NotNull uq7 uq7Var) {
                        uq7Var.getClass();
                        vq7 vq7Var = vq7VarB;
                        ma6 ma6Var2 = ma6Var;
                        wi7 wi7Var = this.c;
                        LayoutDirection layoutDirection6 = ((cp5) ma6Var2).a.q;
                        xi7 xi7Var2 = (xi7) wi7Var;
                        xi7Var2.getClass();
                        layoutDirection6.getClass();
                        uq7.a(vq7Var, ma6Var2.B(layoutDirection6 == LayoutDirection.Ltr ? xi7Var2.a : xi7Var2.c), ma6Var.B(((xi7) this.c).b), 0.0f);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((uq7) obj);
                        return Unit.a;
                    }
                });
            }
        }
        zg0.p("Padding must be non-negative");
        return null;
    }
}
