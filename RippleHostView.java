package androidx.compose.material.ripple;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import defpackage.f68;
import defpackage.gf8;
import defpackage.in7;
import defpackage.jva;
import defpackage.kd1;
import defpackage.kva;
import defpackage.vc7;
import defpackage.yz7;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material/ripple/RippleHostView;", "Landroid/view/View;", "", "pressed", "", "setRippleState", "(Z)V", "material-ripple_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RippleHostView extends View {
    public static final int[] f = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] g = new int[0];
    public kva a;
    public Boolean b;
    public Long c;
    public yz7 d;
    public Function0 e;

    private final void setRippleState(boolean pressed) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.c;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (pressed || jLongValue >= 5) {
            int[] iArr = pressed ? f : g;
            kva kvaVar = this.a;
            if (kvaVar != null) {
                kvaVar.setState(iArr);
            }
        } else {
            yz7 yz7Var = new yz7(this, 14);
            this.d = yz7Var;
            postDelayed(yz7Var, 50L);
        }
        this.c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setRippleState$lambda-2, reason: not valid java name */
    public static final void m52setRippleState$lambda2(RippleHostView rippleHostView) {
        rippleHostView.getClass();
        kva kvaVar = rippleHostView.a;
        if (kvaVar != null) {
            kvaVar.setState(g);
        }
        rippleHostView.d = null;
    }

    public final void b(f68 f68Var, boolean z, long j, int i2, long j2, float f2, Function0 function0) {
        f68Var.getClass();
        long j3 = f68Var.a;
        function0.getClass();
        if (this.a == null || !Boolean.valueOf(z).equals(this.b)) {
            kva kvaVar = new kva(z);
            setBackground(kvaVar);
            this.a = kvaVar;
            this.b = Boolean.valueOf(z);
        }
        kva kvaVar2 = this.a;
        kvaVar2.getClass();
        this.e = function0;
        e(f2, i2, j, j2);
        if (z) {
            kvaVar2.setHotspot(vc7.b(j3), vc7.c(j3));
        } else {
            kvaVar2.setHotspot(kvaVar2.getBounds().centerX(), kvaVar2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.e = null;
        yz7 yz7Var = this.d;
        if (yz7Var != null) {
            removeCallbacks(yz7Var);
            yz7 yz7Var2 = this.d;
            yz7Var2.getClass();
            yz7Var2.run();
        } else {
            kva kvaVar = this.a;
            if (kvaVar != null) {
                kvaVar.setState(g);
            }
        }
        kva kvaVar2 = this.a;
        if (kvaVar2 == null) {
            return;
        }
        kvaVar2.setVisible(false, false);
        unscheduleDrawable(kvaVar2);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(float f2, int i2, long j, long j2) {
        kva kvaVar = this.a;
        if (kvaVar == null) {
            return;
        }
        Integer num = kvaVar.c;
        if (num == null || num.intValue() != i2) {
            kvaVar.c = Integer.valueOf(i2);
            jva.a.a(kvaVar, i2);
        }
        if (Build.VERSION.SDK_INT < 28) {
            f2 *= 2.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        long jA = kd1.a(j2, f2);
        kd1 kd1Var = kvaVar.b;
        if (!(kd1Var == null ? false : kd1.b(kd1Var.a, jA))) {
            kvaVar.b = new kd1(jA);
            kvaVar.setColor(ColorStateList.valueOf(in7.I0(jA)));
        }
        Rect rectH0 = in7.H0(gf8.b(vc7.b, j));
        setLeft(rectH0.left);
        setTop(rectH0.top);
        setRight(rectH0.right);
        setBottom(rectH0.bottom);
        kvaVar.setBounds(rectH0);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        drawable.getClass();
        Function0 function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }
}
