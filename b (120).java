package androidx.compose.ui.input.nestedscroll;

import androidx.compose.runtime.f;
import androidx.compose.ui.platform.i;
import defpackage.al1;
import defpackage.bm6;
import defpackage.ck6;
import defpackage.hya;
import defpackage.sm;
import defpackage.u44;
import defpackage.uq1;
import defpackage.uy6;
import defpackage.zk1;
import defpackage.zl6;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final bm6 a(final sm smVar, final a aVar) {
        smVar.getClass();
        return androidx.compose.ui.b.a(zl6.a, i.a, new u44() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt$nestedScroll$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var, @Nullable al1 al1Var, int i2) {
                bm6Var.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(410346167);
                dVar.O(773894976);
                dVar.O(-492369756);
                Object objF = dVar.F();
                ck6 ck6Var = zk1.a;
                if (objF == ck6Var) {
                    f fVar = new f(hya.x(EmptyCoroutineContext.INSTANCE, dVar));
                    dVar.V(fVar);
                    objF = fVar;
                }
                dVar.p(false);
                uq1 uq1Var = ((f) objF).a;
                dVar.p(false);
                a aVar2 = aVar;
                dVar.O(100475938);
                if (aVar2 == null) {
                    dVar.O(-492369756);
                    Object objF2 = dVar.F();
                    if (objF2 == ck6Var) {
                        objF2 = new a();
                        dVar.V(objF2);
                    }
                    dVar.p(false);
                    aVar2 = (a) objF2;
                }
                dVar.p(false);
                uy6 uy6Var = smVar;
                dVar.O(1618982084);
                boolean zE = dVar.e(uy6Var) | dVar.e(aVar2) | dVar.e(uq1Var);
                Object objF3 = dVar.F();
                if (zE || objF3 == ck6Var) {
                    aVar2.b = uq1Var;
                    objF3 = new c(aVar2, uy6Var);
                    dVar.V(objF3);
                }
                dVar.p(false);
                c cVar = (c) objF3;
                dVar.p(false);
                return cVar;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }
}
