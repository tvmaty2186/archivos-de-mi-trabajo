package androidx.core.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import defpackage.dw9;
import defpackage.po;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final void a(ValueAnimator valueAnimator, dw9 dw9Var) {
        valueAnimator.addPauseListener(new po(dw9Var, new Function1<Animator, Unit>() { // from class: androidx.core.animation.AnimatorKt$addPauseListener$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.a;
            }

            public final void invoke(@NotNull Animator animator) {
            }
        }));
    }
}
