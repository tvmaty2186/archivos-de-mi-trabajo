package androidx.compose.ui.layout;

import defpackage.al1;
import defpackage.bm6;
import defpackage.d94;
import defpackage.sm9;
import defpackage.u44;
import defpackage.xk1;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final androidx.compose.runtime.internal.a a(final bm6 bm6Var) {
        bm6Var.getClass();
        return new androidx.compose.runtime.internal.a(-1586257396, true, new u44() { // from class: androidx.compose.ui.layout.LayoutKt$materializerOf$1
            {
                super(3);
            }

            @Override // defpackage.u44
            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m81invokeDeg8D_g(((sm9) obj).a, (al1) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke-Deg8D_g, reason: not valid java name */
            public final void m81invokeDeg8D_g(@NotNull al1 al1Var, @Nullable al1 al1Var2, int i2) {
                al1Var.getClass();
                bm6 bm6VarB = androidx.compose.ui.b.b(al1Var2, bm6Var);
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(509942095);
                xk1.Y8.getClass();
                d94.O(dVar, bm6VarB, androidx.compose.ui.node.a.c);
                dVar.p(false);
            }
        });
    }
}
