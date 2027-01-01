package androidx.compose.ui.graphics;

import defpackage.ia6;
import defpackage.ma6;
import defpackage.uq7;
import defpackage.ve;
import defpackage.vq7;
import defpackage.wo5;
import defpackage.y73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends ve implements wo5 {
    public final Function1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Function1 function1, Function1 function2) {
        super(function2);
        function1.getClass();
        function2.getClass();
        this.c = function1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        return Intrinsics.b(this.c, ((a) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        ma6Var.getClass();
        ia6Var.getClass();
        final vq7 vq7VarB = ia6Var.b(j);
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: androidx.compose.ui.graphics.BlockGraphicsLayerModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                uq7.g(uq7Var, vq7VarB, this.c);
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
        return "BlockGraphicsLayerModifier(block=" + this.c + ')';
    }
}
