package coil.compose;

import defpackage.abc;
import defpackage.ia6;
import defpackage.m00;
import defpackage.ma6;
import defpackage.po1;
import defpackage.rm9;
import defpackage.uq7;
import defpackage.uya;
import defpackage.vq7;
import defpackage.wo5;
import defpackage.y73;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements rm9, wo5 {
    public final f0 a = abc.d(new po1(uya.a));

    @Override // defpackage.rm9
    public final Object c(Continuation continuation) {
        return kotlinx.coroutines.flow.e.j(new m00(this.a, 1), continuation);
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        po1 po1Var = new po1(j);
        f0 f0Var = this.a;
        f0Var.getClass();
        f0Var.k(null, po1Var);
        final vq7 vq7VarB = ia6Var.b(j);
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: coil.compose.ConstraintsSizeResolver$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7.b(uq7Var, vq7VarB, 0, 0);
            }
        });
    }
}
