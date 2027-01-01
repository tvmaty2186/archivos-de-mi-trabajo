package com.newleaf.app.android.victor.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import defpackage.fza;
import defpackage.gza;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ p b;
    public final /* synthetic */ Ref$IntRef c;
    public final /* synthetic */ Ref$BooleanRef d;
    public final /* synthetic */ Ref$BooleanRef e;
    public final /* synthetic */ Object f;

    public n(gza gzaVar, p pVar, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$BooleanRef ref$BooleanRef3, Ref$IntRef ref$IntRef) {
        this.b = pVar;
        this.c = ref$IntRef;
        this.d = ref$BooleanRef;
        this.e = ref$BooleanRef2;
        this.f = ref$BooleanRef3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
        Ref$BooleanRef ref$BooleanRef = this.e;
        Ref$BooleanRef ref$BooleanRef2 = this.d;
        Ref$IntRef ref$IntRef = this.c;
        Object obj = this.f;
        p pVar = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
                if (valueAnimatorSet$State != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State != ValueAnimatorSet$State.ERROR) {
                    if (!ref$BooleanRef.element) {
                        ref$BooleanRef.element = true;
                    }
                    int i3 = ref$IntRef.element - 1;
                    ref$IntRef.element = i3;
                    if (i3 == 0 && !ref$BooleanRef2.element) {
                        ((fza) obj).invoke();
                        break;
                    }
                }
                break;
            default:
                ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
                if (valueAnimatorSet$State2 != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State2 != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State2 != ValueAnimatorSet$State.ERROR) {
                    Ref$BooleanRef ref$BooleanRef3 = (Ref$BooleanRef) obj;
                    if (!ref$BooleanRef3.element) {
                        ref$BooleanRef3.element = true;
                    }
                    int i4 = ref$IntRef.element - 1;
                    ref$IntRef.element = i4;
                    if (i4 == 0 && !ref$BooleanRef2.element && !ref$BooleanRef.element) {
                        Function1 function1 = pVar.k;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(pVar.e));
                        }
                        pVar.e++;
                        pVar.m();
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
                    int i3 = ref$IntRef.element - 1;
                    ref$IntRef.element = i3;
                    if (i3 == 0 && !ref$BooleanRef.element) {
                        ((fza) this.f).invoke();
                        break;
                    }
                }
                break;
            default:
                ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
                if (valueAnimatorSet$State2 != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State2 != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State2 != ValueAnimatorSet$State.ERROR) {
                    int i4 = ref$IntRef.element - 1;
                    ref$IntRef.element = i4;
                    if (i4 == 0 && !ref$BooleanRef.element && !this.e.element) {
                        Function1 function1 = pVar.k;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(pVar.e));
                        }
                        pVar.e++;
                        pVar.m();
                        break;
                    }
                }
                break;
        }
    }

    public n(fza fzaVar, gza gzaVar, p pVar, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$IntRef ref$IntRef) {
        this.b = pVar;
        this.c = ref$IntRef;
        this.d = ref$BooleanRef;
        this.f = fzaVar;
        this.e = ref$BooleanRef2;
    }
}
