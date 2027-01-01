package androidx.compose.ui.input.rotary;

import androidx.compose.ui.platform.i;
import defpackage.bm6;
import defpackage.it3;
import defpackage.j09;
import defpackage.j2b;
import defpackage.jt3;
import defpackage.qb8;
import defpackage.qhc;
import defpackage.zl6;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final qb8 a = qhc.I(new Function0<jt3>() { // from class: androidx.compose.ui.input.rotary.RotaryInputModifierKt$ModifierLocalRotaryScrollParent$1
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final jt3 invoke() {
            return null;
        }
    });

    public static final bm6 a(final Function1 function1) {
        function1.getClass();
        return i.a(zl6.a, i.a, new jt3(new Function1<it3, Boolean>() { // from class: androidx.compose.ui.input.rotary.RotaryInputModifierKt$focusAwareCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull it3 it3Var) {
                it3Var.getClass();
                if (it3Var instanceof j09) {
                    return (Boolean) function1.invoke(it3Var);
                }
                j2b.h("FocusAwareEvent is dispatched to the wrong FocusAwareParent.");
                return null;
            }
        }, a));
    }
}
