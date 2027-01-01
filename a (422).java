package com.newleaf.app.android.victor.rewards.widget;

import android.animation.Animator;
import com.newleaf.app.android.victor.util.c;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a implements Animator.AnimatorListener {
    public final /* synthetic */ EarnRewardBubbleAnimatorView a;

    public a(EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView) {
        this.a = earnRewardBubbleAnimatorView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        Lazy lazy = c.a;
        EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView = this.a;
        earnRewardBubbleAnimatorView.t = c.c(null, null, null, new EarnRewardBubbleAnimatorView$downAnimatorListener$1$onAnimationEnd$1(earnRewardBubbleAnimatorView, null));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
    }
}
