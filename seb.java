package defpackage;

import android.graphics.Rect;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class seb {
    public final int a;
    public final int b;
    public final gn6 c;
    public final int d;
    public final x72 f;
    public final Interpolator g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4125i;
    public float j;
    public final boolean m;
    public final m94 e = new m94(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4124h = false;
    public final Rect l = new Rect();
    public long k = System.nanoTime();

    public seb(x72 x72Var, gn6 gn6Var, int i2, int i3, int i4, Interpolator interpolator, int i5, int i6) {
        this.m = false;
        this.f = x72Var;
        this.c = gn6Var;
        this.d = i3;
        if (((ArrayList) x72Var.e) == null) {
            x72Var.e = new ArrayList();
        }
        ((ArrayList) x72Var.e).add(this);
        this.g = interpolator;
        this.a = i5;
        this.b = i6;
        if (i4 == 3) {
            this.m = true;
        }
        this.j = i2 == 0 ? Float.MAX_VALUE : 1.0f / i2;
        a();
    }

    public final void a() {
        boolean z = this.f4124h;
        int i2 = this.b;
        int i3 = this.a;
        Interpolator interpolator = this.g;
        gn6 gn6Var = this.c;
        x72 x72Var = this.f;
        if (z) {
            long jNanoTime = System.nanoTime();
            long j = jNanoTime - this.k;
            this.k = jNanoTime;
            float f = this.f4125i - (((float) (j * 1.0E-6d)) * this.j);
            this.f4125i = f;
            if (f < 0.0f) {
                this.f4125i = 0.0f;
            }
            float interpolation = this.f4125i;
            if (interpolator != null) {
                interpolation = interpolator.getInterpolation(interpolation);
            }
            boolean zE = gn6Var.e(interpolation, jNanoTime, this.e, gn6Var.b);
            if (this.f4125i <= 0.0f) {
                if (i3 != -1) {
                    gn6Var.b.setTag(i3, Long.valueOf(System.nanoTime()));
                }
                if (i2 != -1) {
                    gn6Var.b.setTag(i2, null);
                }
                ((ArrayList) x72Var.f).add(this);
            }
            if (this.f4125i > 0.0f || zE) {
                ((MotionLayout) x72Var.b).invalidate();
                return;
            }
            return;
        }
        long jNanoTime2 = System.nanoTime();
        long j2 = jNanoTime2 - this.k;
        this.k = jNanoTime2;
        float f2 = (((float) (j2 * 1.0E-6d)) * this.j) + this.f4125i;
        this.f4125i = f2;
        if (f2 >= 1.0f) {
            this.f4125i = 1.0f;
        }
        float interpolation2 = this.f4125i;
        if (interpolator != null) {
            interpolation2 = interpolator.getInterpolation(interpolation2);
        }
        boolean zE2 = gn6Var.e(interpolation2, jNanoTime2, this.e, gn6Var.b);
        if (this.f4125i >= 1.0f) {
            if (i3 != -1) {
                gn6Var.b.setTag(i3, Long.valueOf(System.nanoTime()));
            }
            if (i2 != -1) {
                gn6Var.b.setTag(i2, null);
            }
            if (!this.m) {
                ((ArrayList) x72Var.f).add(this);
            }
        }
        if (this.f4125i < 1.0f || zE2) {
            ((MotionLayout) x72Var.b).invalidate();
        }
    }

    public final void b() {
        this.f4124h = true;
        int i2 = this.d;
        if (i2 != -1) {
            this.j = i2 == 0 ? Float.MAX_VALUE : 1.0f / i2;
        }
        ((MotionLayout) this.f.b).invalidate();
        this.k = System.nanoTime();
    }
}
