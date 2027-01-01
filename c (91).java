package androidx.compose.foundation.relocation;

import android.view.View;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i;
import defpackage.al1;
import defpackage.ax2;
import defpackage.bm6;
import defpackage.bx2;
import defpackage.ck6;
import defpackage.gs0;
import defpackage.hs0;
import defpackage.hya;
import defpackage.il;
import defpackage.ok;
import defpackage.u44;
import defpackage.zk1;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final bm6 a(bm6 bm6Var, final gs0 gs0Var) {
        bm6Var.getClass();
        gs0Var.getClass();
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.foundation.relocation.BringIntoViewRequesterKt$bringIntoViewRequester$2
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i2) {
                bm6Var2.getClass();
                d dVar = (d) al1Var;
                dVar.O(-992853993);
                dVar.O(-1031410916);
                View view = (View) dVar.j(AndroidCompositionLocals_androidKt.f);
                dVar.O(1157296644);
                boolean zE = dVar.e(view);
                Object objF = dVar.F();
                ck6 ck6Var = zk1.a;
                if (zE || objF == ck6Var) {
                    objF = new ok(view);
                    dVar.V(objF);
                }
                dVar.p(false);
                ok okVar = (ok) objF;
                dVar.p(false);
                dVar.O(1157296644);
                boolean zE2 = dVar.e(okVar);
                Object objF2 = dVar.F();
                if (zE2 || objF2 == ck6Var) {
                    objF2 = new hs0(okVar);
                    dVar.V(objF2);
                }
                dVar.p(false);
                final hs0 hs0Var = (hs0) objF2;
                final gs0 gs0Var2 = gs0Var;
                if (gs0Var2 instanceof b) {
                    hya.b(gs0Var2, new Function1<bx2, ax2>() { // from class: androidx.compose.foundation.relocation.BringIntoViewRequesterKt$bringIntoViewRequester$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final ax2 invoke(@NotNull bx2 bx2Var) {
                            bx2Var.getClass();
                            ((b) gs0Var2).a.b(hs0Var);
                            return new il(1, gs0Var2, hs0Var);
                        }
                    }, dVar);
                }
                dVar.p(false);
                return hs0Var;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }
}
