package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Animator.AnimatorListener {
    public final /* synthetic */ ValueAnimator a;
    public final /* synthetic */ ComicLayoutManager b;

    public c(ComicLayoutManager comicLayoutManager, ValueAnimator valueAnimator) {
        this.b = comicLayoutManager;
        this.a = valueAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.removeAllListeners();
        ComicLayoutManager comicLayoutManager = this.b;
        q adapter = comicLayoutManager.mRecyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(0, comicLayoutManager.getItemCount());
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
