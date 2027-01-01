package com.newleaf.app.android.victor.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import defpackage.fza;
import defpackage.gza;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ p b;
    public final /* synthetic */ Ref$IntRef c;
    public final /* synthetic */ gza d;
    public final /* synthetic */ Ref$BooleanRef e;
    public final /* synthetic */ Ref$BooleanRef f;
    public final /* synthetic */ Object g;

    public m(gza gzaVar, p pVar, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$BooleanRef ref$BooleanRef3, Ref$IntRef ref$IntRef) {
        this.b = pVar;
        this.c = ref$IntRef;
        this.d = gzaVar;
        this.e = ref$BooleanRef;
        this.f = ref$BooleanRef2;
        this.g = ref$BooleanRef3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
        Object obj = this.g;
        animator.getClass();
        switch (i2) {
            case 0:
                p pVar = this.b;
                ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
                if (valueAnimatorSet$State != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State != ValueAnimatorSet$State.ERROR) {
                    Ref$BooleanRef ref$BooleanRef = this.f;
                    if (!ref$BooleanRef.element) {
                        ref$BooleanRef.element = true;
                    }
                    p.i((fza) obj, this.d, pVar, this.e, ref$BooleanRef, this.c);
                    break;
                }
                break;
            default:
                p pVar2 = this.b;
                ValueAnimatorSet$State valueAnimatorSet$State2 = pVar2.c;
                if (valueAnimatorSet$State2 != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State2 != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State2 != ValueAnimatorSet$State.ERROR) {
                    Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) obj;
                    if (!ref$BooleanRef2.element) {
                        ref$BooleanRef2.element = true;
                    }
                    p.k(this.d, pVar2, this.e, this.f, ref$BooleanRef2, this.c);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        Object obj = this.g;
        animator.getClass();
        switch (i2) {
            case 0:
                p pVar = this.b;
                ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
                if (valueAnimatorSet$State != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State != ValueAnimatorSet$State.ERROR) {
                    p.i((fza) obj, this.d, pVar, this.e, this.f, this.c);
                    break;
                }
                break;
            default:
                p pVar2 = this.b;
                ValueAnimatorSet$State valueAnimatorSet$State2 = pVar2.c;
                if (valueAnimatorSet$State2 != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State2 != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State2 != ValueAnimatorSet$State.ERROR) {
                    p.k(this.d, pVar2, this.e, this.f, (Ref$BooleanRef) obj, this.c);
                    break;
                }
                break;
        }
    }

    public m(fza fzaVar, gza gzaVar, p pVar, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$IntRef ref$IntRef) {
        this.b = pVar;
        this.c = ref$IntRef;
        this.d = gzaVar;
        this.e = ref$BooleanRef;
        this.g = fzaVar;
        this.f = ref$BooleanRef2;
    }
}
