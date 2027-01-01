package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class cr3 {
    public static final gk3 A = ho.c;
    public static final int B = R.attr.motionDurationLong2;
    public static final int C = R.attr.motionEasingEmphasizedInterpolator;
    public static final int D = R.attr.motionDurationMedium1;
    public static final int E = R.attr.motionEasingEmphasizedAccelerateInterpolator;
    public static final int[] F = {android.R.attr.state_pressed, android.R.attr.state_enabled};
    public static final int[] G = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] H = {android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] I = {android.R.attr.state_hovered, android.R.attr.state_enabled};
    public static final int[] J = {android.R.attr.state_enabled};
    public static final int[] K = new int[0];
    public bh9 a;
    public dr3 b;
    public RippleDrawable c;
    public nq0 d;
    public RippleDrawable e;
    public boolean f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2565i;
    public float j;
    public int k;
    public Animator l;
    public wn6 m;
    public wn6 n;
    public int p;
    public ArrayList r;
    public ArrayList s;
    public ArrayList t;
    public final FloatingActionButton u;
    public final ab6 v;
    public boolean g = true;
    public float o = 1.0f;
    public int q = 0;
    public final Rect w = new Rect();
    public final RectF x = new RectF();
    public final RectF y = new RectF();
    public final Matrix z = new Matrix();

    public cr3(FloatingActionButton floatingActionButton, ab6 ab6Var) {
        int i2 = 0;
        this.u = floatingActionButton;
        this.v = ab6Var;
        ah6 ah6Var = new ah6(17);
        er3 er3Var = (er3) this;
        ah6Var.u(d(new ar3(er3Var, 1)));
        ah6Var.u(d(new ar3(er3Var, i2)));
        ah6Var.u(d(new ar3(er3Var, i2)));
        ah6Var.u(d(new ar3(er3Var, i2)));
        ah6Var.u(d(new ar3(er3Var, 2)));
        ah6Var.u(d(new zq3(er3Var)));
        floatingActionButton.getRotation();
    }

    public static ValueAnimator d(br3 br3Var) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(A);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(br3Var);
        valueAnimator.addUpdateListener(br3Var);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.u.getDrawable();
        if (drawable == null || this.p == 0) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF = this.x;
        rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        float f2 = this.p;
        RectF rectF2 = this.y;
        rectF2.set(0.0f, 0.0f, f2, f2);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f3 = this.p / 2.0f;
        matrix.postScale(f, f, f3, f3);
    }

    public final AnimatorSet b(wn6 wn6Var, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        int i2 = 1;
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.u;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        wn6Var.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f2);
        wn6Var.f("scale").a(objectAnimatorOfFloat2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 == 26) {
            kq3 kq3Var = new kq3(i2);
            kq3Var.b = new FloatEvaluator();
            objectAnimatorOfFloat2.setEvaluator(kq3Var);
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f2);
        wn6Var.f("scale").a(objectAnimatorOfFloat3);
        if (i3 == 26) {
            kq3 kq3Var2 = new kq3(i2);
            kq3Var2.b = new FloatEvaluator();
            objectAnimatorOfFloat3.setEvaluator(kq3Var2);
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.z;
        a(f3, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new mf0(), new xq3(this), new Matrix(matrix));
        wn6Var.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        w34.E(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f, float f2, float f3, int i2, int i3) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.u;
        valueAnimatorOfFloat.addUpdateListener(new yq3(this, floatingActionButton.getAlpha(), f, floatingActionButton.getScaleX(), f2, floatingActionButton.getScaleY(), this.o, f3, new Matrix(this.z)));
        arrayList.add(valueAnimatorOfFloat);
        w34.E(animatorSet, arrayList);
        animatorSet.setDuration(lb0.T(floatingActionButton.getContext(), i2, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(lb0.U(floatingActionButton.getContext(), i3, ho.b));
        return animatorSet;
    }

    public abstract void e(float f, float f2, float f3);

    public final void f() {
        ArrayList arrayList = this.t;
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                vq3 vq3Var = (vq3) obj;
                oz6 oz6Var = vq3Var.a;
                FloatingActionButton floatingActionButton = vq3Var.b;
                oz6Var.getClass();
                BottomAppBar bottomAppBar = (BottomAppBar) oz6Var.b;
                bottomAppBar.V.o((floatingActionButton.getVisibility() == 0 && bottomAppBar.d0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.t;
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                vq3 vq3Var = (vq3) obj;
                oz6 oz6Var = vq3Var.a;
                FloatingActionButton floatingActionButton = vq3Var.b;
                oz6Var.getClass();
                BottomAppBar bottomAppBar = (BottomAppBar) oz6Var.b;
                int i3 = bottomAppBar.d0;
                g96 g96Var = bottomAppBar.V;
                if (i3 == 1) {
                    float translationX = floatingActionButton.getTranslationX();
                    if (bottomAppBar.getTopEdgeTreatment().f4757i != translationX) {
                        bottomAppBar.getTopEdgeTreatment().f4757i = translationX;
                        g96Var.invalidateSelf();
                    }
                    float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
                    if (bottomAppBar.getTopEdgeTreatment().f4756h != fMax) {
                        bottomAppBar.getTopEdgeTreatment().w(fMax);
                        g96Var.invalidateSelf();
                    }
                    g96Var.o(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
                }
            }
        }
    }

    public final void h(bh9 bh9Var) {
        this.a = bh9Var;
        dr3 dr3Var = this.b;
        if (dr3Var != null) {
            dr3Var.setShapeAppearanceModel(bh9Var);
        }
        Drawable.Callback callback = this.c;
        if (callback instanceof zh9) {
            ((zh9) callback).setShapeAppearanceModel(bh9Var);
        }
        nq0 nq0Var = this.d;
        if (nq0Var != null) {
            nq0Var.o = bh9Var;
            nq0Var.invalidateSelf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    public final void i() {
        er3 er3Var = (er3) this;
        ab6 ab6Var = er3Var.v;
        boolean z = ((FloatingActionButton) ab6Var.b).k;
        boolean z2 = er3Var.f;
        Rect rect = this.w;
        FloatingActionButton floatingActionButton = er3Var.u;
        if (z) {
            int iMax = z2 ? Math.max((er3Var.k - floatingActionButton.getSizeDimension()) / 2, 0) : 0;
            float elevation = er3Var.g ? floatingActionButton.getElevation() + er3Var.j : 0.0f;
            int iMax2 = Math.max(iMax, (int) Math.ceil(elevation));
            int iMax3 = Math.max(iMax, (int) Math.ceil(elevation * 1.5f));
            rect.set(iMax2, iMax3, iMax2, iMax3);
        } else if (z2) {
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i2 = er3Var.k;
            if (sizeDimension >= i2) {
                rect.set(0, 0, 0, 0);
            } else {
                int sizeDimension2 = (i2 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
            }
        } else {
            rect.set(0, 0, 0, 0);
        }
        abc.q(this.e, "Didn't initialize content background");
        boolean z3 = ((FloatingActionButton) ab6Var.b).k;
        ab6 ab6Var2 = this.v;
        if (z3 || (er3Var.f && floatingActionButton.getSizeDimension() < er3Var.k)) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            RippleDrawable rippleDrawable = this.e;
            if (rippleDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(rippleDrawable);
            } else {
                ab6Var2.getClass();
            }
        }
        int i3 = rect.left;
        int i4 = rect.top;
        int i5 = rect.right;
        int i6 = rect.bottom;
        FloatingActionButton floatingActionButton2 = (FloatingActionButton) ab6Var2.b;
        floatingActionButton2.l.set(i3, i4, i5, i6);
        int i7 = floatingActionButton2.f1035i;
        floatingActionButton2.setPadding(i3 + i7, i4 + i7, i5 + i7, i6 + i7);
    }
}
