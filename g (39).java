package androidx.compose.ui.platform;

import defpackage.al1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final androidx.compose.runtime.internal.a a = new androidx.compose.runtime.internal.a(-1759434350, false, new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.platform.ComposableSingletons$Wrapper_androidKt$lambda-1$1
        public final void invoke(@Nullable al1 al1Var, int i2) {
            if ((i2 & 11) == 2) {
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                if (dVar.x()) {
                    dVar.J();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((al1) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    });
}
