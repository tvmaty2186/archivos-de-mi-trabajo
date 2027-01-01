package defpackage;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vsb extends wsb {
    public final WindowInsetsAnimation e;

    public vsb(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static wy4 e(WindowInsetsAnimation.Bounds bounds) {
        return wy4.c(bounds.getUpperBound());
    }

    public static wy4 f(WindowInsetsAnimation.Bounds bounds) {
        return wy4.c(bounds.getLowerBound());
    }

    public static void g(View view, z41 z41Var) {
        view.setWindowInsetsAnimationCallback(z41Var != null ? new usb(z41Var) : null);
    }

    @Override // defpackage.wsb
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.wsb
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.wsb
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.wsb
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
