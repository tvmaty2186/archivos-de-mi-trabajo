package com.newleaf.app.android.victor.hall.foryou.manage;

import android.animation.Animator;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import defpackage.abc;
import defpackage.ki1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements Animator.AnimatorListener {
    public final /* synthetic */ c a;
    public final /* synthetic */ AdvertPopBean b;
    public final /* synthetic */ Function1 c;

    public b(c cVar, AdvertPopBean advertPopBean, Function1 function1) {
        this.a = cVar;
        this.b = advertPopBean;
        this.c = function1;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        c cVar = this.a;
        if (abc.C(cVar.e)) {
            cVar.d = ki1.C(cVar.e, null, null, new PromotionHelper$runActionBgAnimations$3$1$1(cVar, this.b, this.c, null), 3);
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
