package androidx.compose.ui;

import defpackage.ia6;
import defpackage.ij6;
import defpackage.ma6;
import defpackage.uq7;
import defpackage.ve;
import defpackage.vq7;
import defpackage.wo5;
import defpackage.y73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends ve implements wo5 {
    public final float c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Function1 function1) {
        super(function1);
        function1.getClass();
        this.c = 1.0f;
    }

    public final boolean equals(Object obj) {
        c cVar = obj instanceof c ? (c) obj : null;
        return cVar != null && this.c == cVar.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        ma6Var.getClass();
        ia6Var.getClass();
        final vq7 vq7VarB = ia6Var.b(j);
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: androidx.compose.ui.ZIndexModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                uq7.a(vq7VarB, 0, 0, this.c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }

    @Override // defpackage.ve
    public final String toString() {
        return ij6.p(new StringBuilder("ZIndexModifier(zIndex="), this.c, ')');
    }
}
