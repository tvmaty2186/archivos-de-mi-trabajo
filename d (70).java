package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.al1;
import defpackage.bm6;
import defpackage.d94;
import defpackage.ia6;
import defpackage.j7b;
import defpackage.js1;
import defpackage.kj;
import defpackage.la6;
import defpackage.lr0;
import defpackage.mk3;
import defpackage.to8;
import defpackage.uj0;
import defpackage.uq7;
import defpackage.v10;
import defpackage.vq7;
import defpackage.w34;
import defpackage.xe2;
import defpackage.xk1;
import defpackage.zk1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final c a = new c(false, mk3.f3646h);
    public static final b b = b.b;

    public static final void a(final bm6 bm6Var, al1 al1Var, final int i2) {
        int i3;
        bm6Var.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-211209833);
        if ((i2 & 14) == 0) {
            i3 = (dVar.e(bm6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 11) == 2 && dVar.x()) {
            dVar.J();
        } else {
            dVar.O(-1323940314);
            xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function0 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6Var);
            dVar.Q();
            if (dVar.O) {
                dVar.k(function0);
            } else {
                dVar.Y();
            }
            dVar.x = false;
            d94.O(dVar, b, androidx.compose.ui.node.a.e);
            d94.O(dVar, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar, j7bVar, androidx.compose.ui.node.a.g, dVar), dVar, 2058660585);
            dVar.O(1021196736);
            dVar.p(false);
            dVar.p(false);
            dVar.p(true);
            dVar.p(false);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.foundation.layout.BoxKt$Box$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }

            public final void invoke(@Nullable al1 al1Var2, int i4) {
                d.a(bm6Var, al1Var2, i2 | 1);
            }
        };
    }

    public static final void b(uq7 uq7Var, vq7 vq7Var, ia6 ia6Var, LayoutDirection layoutDirection, int i2, int i3, kj kjVar) {
        kj kjVar2;
        Object objA = ia6Var.a();
        lr0 lr0Var = objA instanceof lr0 ? (lr0) objA : null;
        if (lr0Var != null && (kjVar2 = lr0Var.c) != null) {
            kjVar = kjVar2;
        }
        uq7.d(uq7Var, vq7Var, ((uj0) kjVar).a(w34.a(vq7Var.a, vq7Var.b), w34.a(i2, i3), layoutDirection));
    }

    public static final la6 c(uj0 uj0Var, boolean z, al1 al1Var) {
        la6 la6Var;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(56522820);
        if (!uj0Var.equals(mk3.f3646h) || z) {
            Boolean boolValueOf = Boolean.valueOf(z);
            dVar.O(511388516);
            boolean zE = dVar.e(boolValueOf) | dVar.e(uj0Var);
            Object objF = dVar.F();
            if (zE || objF == zk1.a) {
                objF = new c(z, uj0Var);
                dVar.V(objF);
            }
            dVar.p(false);
            la6Var = (la6) objF;
        } else {
            la6Var = a;
        }
        dVar.p(false);
        return la6Var;
    }
}
