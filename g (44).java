package androidx.compose.material;

import defpackage.b03;
import defpackage.ia6;
import defpackage.m96;
import defpackage.ma6;
import defpackage.uq7;
import defpackage.vq7;
import defpackage.wo5;
import defpackage.y73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements wo5 {
    public final long a;

    public g(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        g gVar = obj instanceof g ? (g) obj : null;
        if (gVar == null) {
            return false;
        }
        long j = gVar.a;
        int i2 = b03.c;
        return this.a == j;
    }

    public final int hashCode() {
        int i2 = b03.c;
        return Long.hashCode(this.a);
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        ma6Var.getClass();
        ia6Var.getClass();
        final vq7 vq7VarB = ia6Var.b(j);
        int i2 = vq7VarB.a;
        long j2 = this.a;
        final int iMax = Math.max(i2, ma6Var.B(b03.b(j2)));
        final int iMax2 = Math.max(vq7VarB.b, ma6Var.B(b03.a(j2)));
        return ma6.n(ma6Var, iMax, iMax2, new Function1<uq7, Unit>() { // from class: androidx.compose.material.MinimumTouchTargetModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                uq7.a(vq7VarB, m96.c((iMax - vq7VarB.a) / 2.0f), m96.c((iMax2 - vq7VarB.b) / 2.0f), 0.0f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }
}
