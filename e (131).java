package com.newleaf.app.android.victor.common.vote;

import android.animation.Animator;
import android.view.View;
import defpackage.ds5;
import defpackage.h25;
import defpackage.ki1;
import defpackage.qjb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e implements Animator.AnimatorListener {
    public final /* synthetic */ qjb a;
    public final /* synthetic */ View b;
    public final /* synthetic */ h25 c;

    public e(qjb qjbVar, View view, h25 h25Var) {
        this.a = qjbVar;
        this.b = view;
        this.c = h25Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ds5 mLifecycleOwner = this.a.getMLifecycleOwner();
        if (mLifecycleOwner != null) {
            ki1.C(androidx.lifecycle.b.a(mLifecycleOwner), null, null, new VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$1$1$1(this.b, this.c, null), 3);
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
