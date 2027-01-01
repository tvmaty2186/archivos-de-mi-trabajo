package androidx.compose.ui.semantics;

import androidx.compose.ui.platform.i;
import defpackage.al1;
import defpackage.bm6;
import defpackage.ta9;
import defpackage.u44;
import defpackage.va9;
import defpackage.zk1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final Object a(ta9 ta9Var, f fVar) {
        ta9Var.getClass();
        fVar.getClass();
        SemanticsConfigurationKt$getOrNull$1 semanticsConfigurationKt$getOrNull$1 = new Function0<Object>() { // from class: androidx.compose.ui.semantics.SemanticsConfigurationKt$getOrNull$1
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Object invoke() {
                return null;
            }
        };
        semanticsConfigurationKt$getOrNull$1.getClass();
        Object obj = ta9Var.a.get(fVar);
        return obj == null ? semanticsConfigurationKt$getOrNull$1.invoke() : obj;
    }

    public static final bm6 b(bm6 bm6Var, final boolean z, final Function1 function1) {
        bm6Var.getClass();
        function1.getClass();
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.ui.semantics.SemanticsModifierKt$semantics$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i2) {
                bm6Var2.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-140499264);
                dVar.O(-492369756);
                Object objF = dVar.F();
                if (objF == zk1.a) {
                    objF = Integer.valueOf(va9.c.addAndGet(1));
                    dVar.V(objF);
                }
                dVar.p(false);
                va9 va9Var = new va9(((Number) objF).intValue(), z, function1);
                dVar.p(false);
                return va9Var;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }
}
