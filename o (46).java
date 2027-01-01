package com.newleaf.app.android.victor.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ p b;
    public final /* synthetic */ Ref$IntRef c;
    public final /* synthetic */ Ref$BooleanRef d;

    public /* synthetic */ o(p pVar, Ref$IntRef ref$IntRef, Ref$BooleanRef ref$BooleanRef, int i2) {
        this.a = i2;
        this.b = pVar;
        this.c = ref$IntRef;
        this.d = ref$BooleanRef;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
        Ref$BooleanRef ref$BooleanRef = this.d;
        Ref$IntRef ref$IntRef = this.c;
        p pVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
                if (valueAnimatorSet$State != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State != ValueAnimatorSet$State.ERROR) {
                    p.n(pVar, ref$IntRef, ref$BooleanRef);
                    break;
                }
                break;
            default:
                ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
                if (valueAnimatorSet$State2 != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State2 != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State2 != ValueAnimatorSet$State.ERROR) {
                    int i3 = ref$IntRef.element - 1;
                    ref$IntRef.element = i3;
                    if (i3 == 0 && !ref$BooleanRef.element) {
                        pVar.c();
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        Ref$BooleanRef ref$BooleanRef = this.d;
        Ref$IntRef ref$IntRef = this.c;
        p pVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
                if (valueAnimatorSet$State != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State != ValueAnimatorSet$State.ERROR) {
                    p.n(pVar, ref$IntRef, ref$BooleanRef);
                    break;
                }
                break;
            default:
                ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
                if (valueAnimatorSet$State2 != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State2 != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State2 != ValueAnimatorSet$State.ERROR) {
                    int i3 = ref$IntRef.element - 1;
                    ref$IntRef.element = i3;
                    if (i3 == 0 && !ref$BooleanRef.element) {
                        pVar.c();
                        break;
                    }
                }
                break;
        }
    }
}
