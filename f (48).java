package androidx.compose.foundation.layout;

import defpackage.ia6;
import defpackage.jg8;
import defpackage.m96;
import defpackage.ma6;
import defpackage.po1;
import defpackage.sa2;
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
public final class f extends ve implements wo5 {
    public final Direction c;
    public final float d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Direction direction, Function1 function1) {
        super(function1);
        direction.getClass();
        this.c = direction;
        this.d = 1.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.c == fVar.c && this.d == fVar.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        int iG;
        int iE;
        int iF;
        int iD;
        ma6Var.getClass();
        ia6Var.getClass();
        boolean zC = po1.c(j);
        float f = this.d;
        Direction direction = this.c;
        if (!zC || direction == Direction.Vertical) {
            iG = po1.g(j);
            iE = po1.e(j);
        } else {
            iG = jg8.d(m96.c(po1.e(j) * f), po1.g(j), po1.e(j));
            iE = iG;
        }
        if (!po1.b(j) || direction == Direction.Horizontal) {
            iF = po1.f(j);
            iD = po1.d(j);
        } else {
            iF = jg8.d(m96.c(po1.d(j) * f), po1.f(j), po1.d(j));
            iD = iF;
        }
        final vq7 vq7VarB = ia6Var.b(sa2.a(iG, iE, iF, iD));
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.FillModifier$measure$1
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                uq7.e(uq7Var, vq7VarB, 0, 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }
}
