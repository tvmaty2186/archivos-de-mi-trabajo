package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z27 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewPropertyAnimator b;
    public final /* synthetic */ RecyclerView c;

    public /* synthetic */ z27(ViewPropertyAnimator viewPropertyAnimator, RecyclerView recyclerView, int i2) {
        this.a = i2;
        this.b = viewPropertyAnimator;
        this.c = recyclerView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        RecyclerView recyclerView = this.c;
        ViewPropertyAnimator viewPropertyAnimator = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                viewPropertyAnimator.setListener(null);
                recyclerView.setAlpha(1.0f);
                break;
            default:
                viewPropertyAnimator.setListener(null);
                recyclerView.setAlpha(1.0f);
                break;
        }
    }
}
