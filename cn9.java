package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import io.bidmachine.rendering.model.animation.effect.AnimationBase;
import io.bidmachine.rendering.model.animation.effect.AnimationDirection;
import io.bidmachine.rendering.utils.a;
import io.bidmachine.util.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class cn9 implements wn {
    public final AnimationDirection a;
    public final AnimationBase b;
    public float c;
    public float d;

    public cn9(AnimationDirection animationDirection, AnimationBase animationBase) {
        this.a = animationDirection;
        this.b = animationBase;
    }

    @Override // defpackage.wn
    public final boolean a() {
        return true;
    }

    @Override // defpackage.wn
    public final void b(View view) {
        view.getClass();
        this.c = view.getTranslationX();
        this.d = view.getTranslationY();
    }

    @Override // defpackage.wn
    public final boolean c() {
        return true;
    }

    @Override // defpackage.wn
    public final void d(View view) {
        int i2 = bn9.$EnumSwitchMapping$0[this.a.ordinal()];
        if (i2 == 1 || i2 == 2) {
            view.setTranslationX(this.c);
        } else if (i2 == 3 || i2 == 4) {
            view.setTranslationY(this.d);
        }
    }

    @Override // defpackage.wn
    public final Animator e(View view, boolean z) {
        View viewA;
        View viewA2;
        view.getClass();
        int i2 = bn9.$EnumSwitchMapping$0[this.a.ordinal()];
        AnimationBase animationBase = this.b;
        float width = 0.0f;
        if (i2 == 1) {
            Property property = View.TRANSLATION_X;
            float f = this.c;
            if (!z) {
                width = animationBase == AnimationBase.Screen ? (-view.getWidth()) - e.f(view).left : -view.getWidth();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f + width);
            objectAnimatorOfFloat.getClass();
            return objectAnimatorOfFloat;
        }
        if (i2 == 2) {
            Property property2 = View.TRANSLATION_X;
            float f2 = this.c;
            if (!z) {
                width = (animationBase != AnimationBase.Screen || (viewA = a.a(view)) == null) ? view.getWidth() : viewA.getWidth() - e.f(view).left;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, f2 + width);
            objectAnimatorOfFloat2.getClass();
            return objectAnimatorOfFloat2;
        }
        if (i2 == 3) {
            Property property3 = View.TRANSLATION_Y;
            float f3 = this.d;
            if (!z) {
                width = animationBase == AnimationBase.Screen ? (-view.getHeight()) - e.f(view).top : -view.getHeight();
            }
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property3, f3 + width);
            objectAnimatorOfFloat3.getClass();
            return objectAnimatorOfFloat3;
        }
        if (i2 != 4) {
            l2c.g();
            return null;
        }
        Property property4 = View.TRANSLATION_Y;
        float f4 = this.d;
        if (!z) {
            width = (animationBase != AnimationBase.Screen || (viewA2 = a.a(view)) == null) ? view.getHeight() : viewA2.getHeight() - e.f(view).top;
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property4, f4 + width);
        objectAnimatorOfFloat4.getClass();
        return objectAnimatorOfFloat4;
    }

    @Override // defpackage.wn
    public final void f(View view, boolean z) {
        View viewA;
        View viewA2;
        view.getClass();
        int i2 = bn9.$EnumSwitchMapping$0[this.a.ordinal()];
        AnimationBase animationBase = this.b;
        float width = 0.0f;
        if (i2 == 1) {
            float f = this.c;
            if (z) {
                width = (animationBase != AnimationBase.Screen || (viewA = a.a(view)) == null) ? view.getWidth() : viewA.getWidth() - e.f(view).left;
            }
            view.setTranslationX(f + width);
            return;
        }
        if (i2 == 2) {
            float f2 = this.c;
            if (z) {
                width = animationBase == AnimationBase.Screen ? (-view.getWidth()) - e.f(view).left : -view.getWidth();
            }
            view.setTranslationX(f2 + width);
            return;
        }
        if (i2 == 3) {
            float f3 = this.d;
            if (z) {
                width = (animationBase != AnimationBase.Screen || (viewA2 = a.a(view)) == null) ? view.getHeight() : viewA2.getHeight() - e.f(view).top;
            }
            view.setTranslationY(f3 + width);
            return;
        }
        if (i2 != 4) {
            return;
        }
        float f4 = this.d;
        if (z) {
            width = animationBase == AnimationBase.Screen ? (-view.getHeight()) - e.f(view).top : -view.getHeight();
        }
        view.setTranslationY(f4 + width);
    }
}
