package defpackage;

import android.animation.ObjectAnimator;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class g71 extends x3 {
    public static final int[] k = {0, 1350, 2700, 4050};
    public static final int[] l = {667, 2017, 3367, 4717};
    public static final int[] m = {1000, 2350, 3700, 5050};
    public static final u31 n = new u31("animationFraction", 8, Float.class);
    public static final u31 o = new u31("completeEndFraction", 9, Float.class);
    public ObjectAnimator c;
    public ObjectAnimator d;
    public final gk3 e;
    public final CircularProgressIndicatorSpec f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2833i;
    public rg0 j;

    public g71(CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.g = 0;
        this.j = null;
        this.f = circularProgressIndicatorSpec;
        this.e = new gk3(1);
    }

    @Override // defpackage.x3
    public final void c() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // defpackage.x3
    public final void s() {
        this.g = 0;
        ((q13) ((ArrayList) this.b).get(0)).c = this.f.c[0];
        this.f2833i = 0.0f;
    }

    @Override // defpackage.x3
    public final void v(rg0 rg0Var) {
        this.j = rg0Var;
    }

    @Override // defpackage.x3
    public final void w() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (((ax4) this.a).isVisible()) {
            this.d.start();
        } else {
            c();
        }
    }

    @Override // defpackage.x3
    public final void y() {
        if (this.c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, n, 0.0f, 1.0f);
            this.c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.c.setInterpolator(null);
            this.c.setRepeatCount(-1);
            this.c.addListener(new f71(this, 0));
        }
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, o, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.d.setInterpolator(this.e);
            this.d.addListener(new f71(this, 1));
        }
        this.g = 0;
        ((q13) ((ArrayList) this.b).get(0)).c = this.f.c[0];
        this.f2833i = 0.0f;
        this.c.start();
    }

    @Override // defpackage.x3
    public final void z() {
        this.j = null;
    }
}
