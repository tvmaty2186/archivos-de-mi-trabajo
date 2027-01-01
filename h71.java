package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h71 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public h71(ed6 ed6Var, View[] viewArr) {
        this.a = 2;
        this.b = ed6Var;
        this.c = viewArr;
    }

    public static h71 a(View... viewArr) {
        return new h71(new ed6(17), viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m71 m71Var = (m71) obj2;
                j71 j71Var = (j71) obj;
                m71.d(fFloatValue, j71Var);
                m71Var.a(fFloatValue, j71Var, false);
                m71Var.invalidateSelf();
                break;
            case 1:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l71 l71Var = (l71) obj2;
                k71 k71Var = (k71) obj;
                l71.b(fFloatValue2, k71Var);
                l71.a(l71Var, fFloatValue2, k71Var, false);
                l71Var.invalidateSelf();
                break;
            default:
                for (View view : (View[]) obj2) {
                    switch (((ed6) obj).a) {
                        case 16:
                            view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                            break;
                        case 17:
                            view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                            break;
                        case 18:
                            Float f = (Float) valueAnimator.getAnimatedValue();
                            view.setScaleX(f.floatValue());
                            view.setScaleY(f.floatValue());
                            break;
                        default:
                            view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                            break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ h71(Drawable drawable, Object obj, int i2) {
        this.a = i2;
        this.c = drawable;
        this.b = obj;
    }
}
