package androidx.compose.ui.platform;

import defpackage.bm6;
import defpackage.ya9;
import defpackage.za9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class l {
    public static final bm6 a(bm6 bm6Var, final String str) {
        bm6Var.getClass();
        return androidx.compose.ui.semantics.b.b(bm6Var, false, new Function1<za9, Unit>() { // from class: androidx.compose.ui.platform.TestTagKt$testTag$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull za9 za9Var) {
                za9Var.getClass();
                ya9.c(za9Var, str);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((za9) obj);
                return Unit.a;
            }
        });
    }
}
