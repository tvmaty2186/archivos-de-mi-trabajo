package androidx.compose.foundation.layout;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import defpackage.ck6;
import defpackage.cm6;
import defpackage.cp5;
import defpackage.dm6;
import defpackage.fm6;
import defpackage.ia6;
import defpackage.ma6;
import defpackage.psb;
import defpackage.qb8;
import defpackage.sa2;
import defpackage.sd3;
import defpackage.uq7;
import defpackage.ve;
import defpackage.vq7;
import defpackage.wo5;
import defpackage.xra;
import defpackage.y73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends ve implements wo5, cm6, dm6 {
    public final psb c;
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(psb psbVar) {
        Function1 function1 = androidx.compose.ui.platform.i.a;
        psbVar.getClass();
        function1.getClass();
        super(function1);
        this.c = psbVar;
        ck6 ck6Var = ck6.e;
        this.d = androidx.compose.runtime.e.f(psbVar, ck6Var);
        this.e = androidx.compose.runtime.e.f(psbVar, ck6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return Intrinsics.b(((g) obj).c, this.c);
        }
        return false;
    }

    @Override // defpackage.dm6
    public final qb8 getKey() {
        return q.a;
    }

    @Override // defpackage.dm6
    public final Object getValue() {
        return (psb) this.e.getValue();
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        ma6Var.getClass();
        ia6Var.getClass();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.d;
        psb psbVar = (psb) parcelableSnapshotMutableState.getValue();
        androidx.compose.ui.node.e eVar = ((cp5) ma6Var).a;
        final int iD = psbVar.d(ma6Var, eVar.q);
        final int iC = ((psb) parcelableSnapshotMutableState.getValue()).c(ma6Var);
        int iB = ((psb) parcelableSnapshotMutableState.getValue()).b(ma6Var, eVar.q) + iD;
        int iA = ((psb) parcelableSnapshotMutableState.getValue()).a(ma6Var) + iC;
        final vq7 vq7VarB = ia6Var.b(sa2.L(-iB, -iA, j));
        return ma6.n(ma6Var, sa2.i(vq7VarB.a + iB, j), sa2.h(vq7VarB.b + iA, j), new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.InsetsPaddingModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                uq7.a(vq7VarB, iD, iC, 0.0f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }

    @Override // defpackage.cm6
    public final void u(fm6 fm6Var) {
        fm6Var.getClass();
        psb psbVar = (psb) fm6Var.b(q.a);
        psb psbVar2 = this.c;
        psbVar2.getClass();
        psbVar.getClass();
        this.d.setValue(new sd3(psbVar2, psbVar));
        this.e.setValue(new xra(psbVar, psbVar2));
    }
}
