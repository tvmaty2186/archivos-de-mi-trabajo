package androidx.compose.ui.platform;

import defpackage.bm6;
import defpackage.cz4;
import defpackage.dz4;
import defpackage.j2b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i {
    public static final Function1 a = new Function1<dz4, Unit>() { // from class: androidx.compose.ui.platform.InspectableValueKt$NoInspectorInfo$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            if (obj == null) {
                invoke((dz4) null);
                return Unit.a;
            }
            j2b.c();
            return null;
        }

        public final void invoke(@NotNull dz4 dz4Var) {
            throw null;
        }
    };

    public static final bm6 a(bm6 bm6Var, Function1 function1, bm6 bm6Var2) {
        bm6Var.getClass();
        function1.getClass();
        bm6Var2.getClass();
        cz4 cz4Var = new cz4(function1);
        return bm6Var.w(cz4Var).w(bm6Var2).w(cz4Var.c);
    }
}
