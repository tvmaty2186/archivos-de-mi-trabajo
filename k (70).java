package com.newleaf.app.android.victor.util;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.Choreographer;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k implements Choreographer.FrameCallback {
    public final ValueAnimator a;
    public final Function0 b;
    public long c;
    public boolean d;
    public long e;
    public long f;
    public final /* synthetic */ p g;

    public k(p pVar, ValueAnimator valueAnimator, Function0 function0) {
        valueAnimator.getClass();
        this.g = pVar;
        this.a = valueAnimator;
        this.b = function0;
        this.c = -1L;
        this.e = -1L;
    }

    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.c = -1L;
        this.e = -1L;
        ValueAnimator valueAnimator = this.a;
        this.f = valueAnimator.getStartDelay();
        ArrayList<Animator.AnimatorListener> listeners = valueAnimator.getListeners();
        if (listeners != null) {
            int size = listeners.size();
            int i2 = 0;
            while (i2 < size) {
                Animator.AnimatorListener animatorListener = listeners.get(i2);
                i2++;
                animatorListener.onAnimationStart(valueAnimator);
            }
        }
        Object value = this.g.l.getValue();
        value.getClass();
        ((Choreographer) value).postFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        ValueAnimatorSet$State valueAnimatorSet$State;
        p pVar = this.g;
        Lazy lazy = pVar.l;
        if (!this.d || (valueAnimatorSet$State = pVar.c) == ValueAnimatorSet$State.CANCELLED || valueAnimatorSet$State == ValueAnimatorSet$State.COMPLETED) {
            return;
        }
        long j2 = this.f;
        if (j2 > 0 && this.e == -1) {
            this.e = j;
            Object value = lazy.getValue();
            value.getClass();
            ((Choreographer) value).postFrameCallback(this);
            return;
        }
        long j3 = this.e;
        if (j3 != -1) {
            if ((j - j3) / 1000000 < j2) {
                Object value2 = lazy.getValue();
                value2.getClass();
                ((Choreographer) value2).postFrameCallback(this);
                return;
            }
            this.c = j;
            this.e = 0L;
        }
        if (this.c == -1) {
            this.c = j;
        }
        long j4 = (j - this.c) / 1000000;
        ValueAnimator valueAnimator = this.a;
        long duration = valueAnimator.getDuration();
        if (j4 < duration) {
            valueAnimator.setCurrentPlayTime(j4);
            Object value3 = lazy.getValue();
            value3.getClass();
            ((Choreographer) value3).postFrameCallback(this);
            return;
        }
        valueAnimator.setCurrentPlayTime(duration);
        int i2 = 0;
        this.d = false;
        ArrayList<Animator.AnimatorListener> listeners = valueAnimator.getListeners();
        if (listeners != null) {
            int size = listeners.size();
            while (i2 < size) {
                Animator.AnimatorListener animatorListener = listeners.get(i2);
                i2++;
                animatorListener.onAnimationEnd(valueAnimator);
            }
        }
        this.b.invoke();
    }
}
