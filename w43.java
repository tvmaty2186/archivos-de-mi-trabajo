package defpackage;

import android.animation.Animator;
import android.view.ViewPropertyAnimator;
import com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleAnimatorView;
import com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleShimmerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w43 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ EarnRewardBubbleAnimatorView b;

    public /* synthetic */ w43(EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView, int i2) {
        this.a = i2;
        this.b = earnRewardBubbleAnimatorView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView = this.b;
        switch (i2) {
            case 0:
                earnRewardBubbleAnimatorView.setVisibility(8);
                earnRewardBubbleAnimatorView.setScaleX(1.0f);
                earnRewardBubbleAnimatorView.setScaleY(1.0f);
                earnRewardBubbleAnimatorView.setAlpha(1.0f);
                earnRewardBubbleAnimatorView.z = 0;
                earnRewardBubbleAnimatorView.t();
                break;
            default:
                animator.getClass();
                EarnRewardBubbleShimmerView earnRewardBubbleShimmerView = earnRewardBubbleAnimatorView.getMBinding().q;
                earnRewardBubbleShimmerView.getClass();
                if (!r32.z().booleanValue()) {
                    if (earnRewardBubbleShimmerView.getVisibility() != 0) {
                        earnRewardBubbleShimmerView.setVisibility(0);
                    }
                    earnRewardBubbleShimmerView.c = 1;
                    earnRewardBubbleShimmerView.c();
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = earnRewardBubbleAnimatorView.animate();
                viewPropertyAnimatorAnimate.translationY(0.0f);
                viewPropertyAnimatorAnimate.setDuration(900L);
                viewPropertyAnimatorAnimate.setInterpolator(zl7.b(0.27f, 0.0f, 0.41f, 1.0f));
                viewPropertyAnimatorAnimate.setListener(earnRewardBubbleAnimatorView.D);
                viewPropertyAnimatorAnimate.start();
                earnRewardBubbleAnimatorView.w = viewPropertyAnimatorAnimate;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}
