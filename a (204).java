package androidx.compose.ui.semantics;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.bp8;
import defpackage.lu0;
import defpackage.r34;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Comparable {
    public static NodeLocationHolder$ComparisonStrategy e = NodeLocationHolder$ComparisonStrategy.Stripe;
    public final androidx.compose.ui.node.e a;
    public final androidx.compose.ui.node.e b;
    public final bp8 c;
    public final LayoutDirection d;

    public a(androidx.compose.ui.node.e eVar, androidx.compose.ui.node.e eVar2) {
        eVar.getClass();
        this.a = eVar;
        this.b = eVar2;
        this.d = eVar.q;
        androidx.compose.ui.node.d dVar = eVar.B;
        androidx.compose.ui.node.f fVarQ = r34.q(eVar2);
        this.c = (dVar.Z() && fVarQ.Z()) ? dVar.b0(fVarQ, true) : null;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(a aVar) {
        aVar.getClass();
        bp8 bp8Var = this.c;
        if (bp8Var == null) {
            return 1;
        }
        float f = bp8Var.b;
        bp8 bp8Var2 = aVar.c;
        androidx.compose.ui.node.e eVar = aVar.b;
        if (bp8Var2 == null) {
            return -1;
        }
        float f2 = bp8Var2.b;
        if (e == NodeLocationHolder$ComparisonStrategy.Stripe) {
            if (bp8Var.d - f2 <= 0.0f) {
                return -1;
            }
            if (f - bp8Var2.d >= 0.0f) {
                return 1;
            }
        }
        if (this.d == LayoutDirection.Ltr) {
            float f3 = bp8Var.a - bp8Var2.a;
            if (f3 != 0.0f) {
                return f3 < 0.0f ? -1 : 1;
            }
        } else {
            float f4 = bp8Var.c - bp8Var2.c;
            if (f4 != 0.0f) {
                return f4 < 0.0f ? 1 : -1;
            }
        }
        float f5 = f - f2;
        if (f5 != 0.0f) {
            return f5 < 0.0f ? -1 : 1;
        }
        float fC = bp8Var.c() - bp8Var2.c();
        if (fC != 0.0f) {
            return fC < 0.0f ? 1 : -1;
        }
        float fD = bp8Var.d() - bp8Var2.d();
        if (fD != 0.0f) {
            return fD < 0.0f ? 1 : -1;
        }
        androidx.compose.ui.node.e eVar2 = this.b;
        final bp8 bp8VarL = lu0.l(r34.q(eVar2));
        final bp8 bp8VarL2 = lu0.l(r34.q(eVar));
        androidx.compose.ui.node.e eVarO = r34.o(eVar2, new Function1<androidx.compose.ui.node.e, Boolean>() { // from class: androidx.compose.ui.semantics.NodeLocationHolder$compareTo$child1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull androidx.compose.ui.node.e eVar3) {
                eVar3.getClass();
                androidx.compose.ui.node.f fVarQ = r34.q(eVar3);
                return Boolean.valueOf(fVarQ.Z() && !Intrinsics.b(bp8VarL, lu0.l(fVarQ)));
            }
        });
        androidx.compose.ui.node.e eVarO2 = r34.o(eVar, new Function1<androidx.compose.ui.node.e, Boolean>() { // from class: androidx.compose.ui.semantics.NodeLocationHolder$compareTo$child2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull androidx.compose.ui.node.e eVar3) {
                eVar3.getClass();
                androidx.compose.ui.node.f fVarQ = r34.q(eVar3);
                return Boolean.valueOf(fVarQ.Z() && !Intrinsics.b(bp8VarL2, lu0.l(fVarQ)));
            }
        });
        if (eVarO == null || eVarO2 == null) {
            return eVarO != null ? 1 : -1;
        }
        return new a(this.a, eVarO).compareTo(new a(aVar.a, eVarO2));
    }
}
