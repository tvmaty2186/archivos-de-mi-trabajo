package defpackage;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import com.airbnb.lottie.AsyncUpdates;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v26 extends we0 implements Choreographer.FrameCallback {
    public float d;
    public boolean e;
    public long f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4341i;
    public float j;
    public float k;
    public v16 l;
    public boolean m;
    public boolean n;

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        a(i());
        j(true);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z = false;
        if (this.m) {
            j(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        v16 v16Var = this.l;
        if (v16Var == null || !this.m) {
            return;
        }
        AsyncUpdates asyncUpdates = um5.a;
        long j2 = this.f;
        float fAbs = (j2 != 0 ? j - j2 : 0L) / ((1.0E9f / v16Var.n) / Math.abs(this.d));
        float f = this.g;
        if (i()) {
            fAbs = -fAbs;
        }
        float f2 = f + fAbs;
        float fG = g();
        float f3 = f();
        PointF pointF = fl6.a;
        if (f2 >= fG && f2 <= f3) {
            z = true;
        }
        float f4 = this.g;
        float fB = fl6.b(f2, g(), f());
        this.g = fB;
        if (this.n) {
            fB = (float) Math.floor(fB);
        }
        this.f4340h = fB;
        this.f = j;
        if (z) {
            if (!this.n || this.g != f4) {
                c();
            }
        } else if (getRepeatCount() == -1 || this.f4341i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.e = !this.e;
                this.d = -this.d;
            } else {
                float f5 = i() ? f() : g();
                this.g = f5;
                this.f4340h = f5;
            }
            this.f = j;
            if (!this.n || this.g != f4) {
                c();
            }
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
            }
            this.f4341i++;
        } else {
            float fG2 = this.d < 0.0f ? g() : f();
            this.g = fG2;
            this.f4340h = fG2;
            j(true);
            if (!this.n || this.g != f4) {
                c();
            }
            a(i());
        }
        if (this.l != null) {
            float f6 = this.f4340h;
            float f7 = this.j;
            if (f6 < f7 || f6 > this.k) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(f7), Float.valueOf(this.k), Float.valueOf(this.f4340h)));
            }
        }
        AsyncUpdates asyncUpdates2 = um5.a;
    }

    public final float e() {
        v16 v16Var = this.l;
        if (v16Var == null) {
            return 0.0f;
        }
        float f = this.f4340h;
        float f2 = v16Var.l;
        return (f - f2) / (v16Var.m - f2);
    }

    public final float f() {
        v16 v16Var = this.l;
        if (v16Var == null) {
            return 0.0f;
        }
        float f = this.k;
        return f == 2.1474836E9f ? v16Var.m : f;
    }

    public final float g() {
        v16 v16Var = this.l;
        if (v16Var == null) {
            return 0.0f;
        }
        float f = this.j;
        return f == -2.1474836E9f ? v16Var.l : f;
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fG;
        float f;
        float fG2;
        if (this.l == null) {
            return 0.0f;
        }
        if (i()) {
            fG = f() - this.f4340h;
            f = f();
            fG2 = g();
        } else {
            fG = this.f4340h - g();
            f = f();
            fG2 = g();
        }
        return fG / (f - fG2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(e());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        v16 v16Var = this.l;
        if (v16Var == null) {
            return 0L;
        }
        return (long) v16Var.b();
    }

    public final boolean i() {
        return this.d < 0.0f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.m;
    }

    public final void j(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.m = false;
        }
    }

    public final void k(float f) {
        if (this.g == f) {
            return;
        }
        float fB = fl6.b(f, g(), f());
        this.g = fB;
        if (this.n) {
            fB = (float) Math.floor(fB);
        }
        this.f4340h = fB;
        this.f = 0L;
        c();
    }

    public final void l(float f, float f2) {
        if (f > f2) {
            l2c.j("minFrame (", f, ") must be <= maxFrame (", f2, ")");
            return;
        }
        v16 v16Var = this.l;
        float f3 = v16Var == null ? -3.4028235E38f : v16Var.l;
        float f4 = v16Var == null ? Float.MAX_VALUE : v16Var.m;
        float fB = fl6.b(f, f3, f4);
        float fB2 = fl6.b(f2, f3, f4);
        if (fB == this.j && fB2 == this.k) {
            return;
        }
        this.j = fB;
        this.k = fB2;
        k((int) fl6.b(this.f4340h, fB, fB2));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i2) {
        super.setRepeatMode(i2);
        if (i2 == 2 || !this.e) {
            return;
        }
        this.e = false;
        this.d = -this.d;
    }
}
