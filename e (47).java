package androidx.compose.animation;

import defpackage.eo;
import defpackage.ia6;
import defpackage.j05;
import defpackage.ki1;
import defpackage.ma6;
import defpackage.nm9;
import defpackage.uq1;
import defpackage.uq7;
import defpackage.vq7;
import defpackage.w34;
import defpackage.xo5;
import defpackage.y73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends xo5 {
    public final eo a;
    public final uq1 b;
    public Function2 c;
    public nm9 d;

    public e(eo eoVar, uq1 uq1Var) {
        eoVar.getClass();
        this.a = eoVar;
        this.b = uq1Var;
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        e eVar;
        ma6Var.getClass();
        ia6Var.getClass();
        final vq7 vq7VarB = ia6Var.b(j);
        long jA = w34.a(vq7VarB.a, vq7VarB.b);
        nm9 nm9Var = this.d;
        if (nm9Var != null) {
            androidx.compose.animation.core.a aVar = nm9Var.a;
            if (j05.a(jA, ((j05) aVar.e.getValue()).a)) {
                eVar = this;
            } else {
                nm9Var.b = ((j05) aVar.d()).a;
                eVar = this;
                ki1.C(eVar.b, null, null, new SizeAnimationModifier$animateTo$data$1$1(nm9Var, jA, eVar, null), 3);
            }
        } else {
            eVar = this;
            nm9Var = new nm9(new androidx.compose.animation.core.a(new j05(jA), androidx.compose.animation.core.f.f111h, new j05(w34.a(1, 1))), jA);
        }
        eVar.d = nm9Var;
        long j2 = ((j05) nm9Var.a.d()).a;
        return ma6.n(ma6Var, (int) (j2 >> 32), (int) (j2 & 4294967295L), new Function1<uq7, Unit>() { // from class: androidx.compose.animation.SizeAnimationModifier$measure$1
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
