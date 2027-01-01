package defpackage;

import android.animation.Animator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class po implements Animator.AnimatorPauseListener {
    final /* synthetic */ Function1<Animator, Unit> a;
    final /* synthetic */ Function1<Animator, Unit> b;

    public po(Function1 function1, Function1 function2) {
        this.a = function1;
        this.b = function2;
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.a.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        this.b.invoke(animator);
    }
}
