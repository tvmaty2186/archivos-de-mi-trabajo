package androidx.compose.foundation.layout;

import defpackage.ia6;
import defpackage.ma6;
import defpackage.po1;
import defpackage.sa2;
import defpackage.uq7;
import defpackage.ve;
import defpackage.vq7;
import defpackage.wo5;
import defpackage.y73;
import defpackage.yz2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends ve implements wo5 {
    public final float c;
    public final float d;

    public o(float f, float f2, Function1 function1) {
        super(function1);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return yz2.a(this.c, oVar.c) && yz2.a(this.d, oVar.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        int iG;
        ma6Var.getClass();
        ia6Var.getClass();
        float f = this.c;
        int iF = 0;
        if (yz2.a(f, Float.NaN) || po1.g(j) != 0) {
            iG = po1.g(j);
        } else {
            iG = ma6Var.B(f);
            int iE = po1.e(j);
            if (iG > iE) {
                iG = iE;
            }
            if (iG < 0) {
                iG = 0;
            }
        }
        int iE2 = po1.e(j);
        float f2 = this.d;
        if (yz2.a(f2, Float.NaN) || po1.f(j) != 0) {
            iF = po1.f(j);
        } else {
            int iB = ma6Var.B(f2);
            int iD = po1.d(j);
            if (iB > iD) {
                iB = iD;
            }
            if (iB >= 0) {
                iF = iB;
            }
        }
        final vq7 vq7VarB = ia6Var.b(sa2.a(iG, iE2, iF, po1.d(j)));
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.UnspecifiedConstraintsModifier$measure$1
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
