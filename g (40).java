package androidx.compose.ui.focus;

import androidx.compose.ui.platform.i;
import defpackage.al1;
import defpackage.bm6;
import defpackage.bu3;
import defpackage.du3;
import defpackage.qb8;
import defpackage.qhc;
import defpackage.u44;
import defpackage.zk1;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final qb8 a = qhc.I(new Function0<du3>() { // from class: androidx.compose.ui.focus.FocusRequesterModifierKt$ModifierLocalFocusRequester$1
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final du3 invoke() {
            return null;
        }
    });

    public static final bm6 a(bm6 bm6Var, final bu3 bu3Var) {
        bm6Var.getClass();
        bu3Var.getClass();
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.ui.focus.FocusRequesterModifierKt$focusRequester$2
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i2) {
                bm6Var2.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-307396750);
                bu3 bu3Var2 = bu3Var;
                dVar.O(1157296644);
                boolean zE = dVar.e(bu3Var2);
                Object objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new du3(bu3Var2);
                    dVar.V(objF);
                }
                dVar.p(false);
                du3 du3Var = (du3) objF;
                dVar.p(false);
                return du3Var;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }
}
