package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.R;
import defpackage.bfb;
import defpackage.f6c;
import defpackage.n39;
import defpackage.wja;
import defpackage.xj3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Fade extends Visibility {
    public Fade(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n39.f);
        R(f6c.v(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, this.F));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float T(wja wjaVar, float f) {
        Float f2;
        return (wjaVar == null || (f2 = (Float) wjaVar.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // androidx.transition.Visibility
    public final Animator P(ViewGroup viewGroup, View view, wja wjaVar, wja wjaVar2) {
        bfb.a.getClass();
        return S(view, T(wjaVar, 0.0f), 1.0f);
    }

    @Override // androidx.transition.Visibility
    public final Animator Q(ViewGroup viewGroup, View view, wja wjaVar, wja wjaVar2) {
        bfb.a.getClass();
        ObjectAnimator objectAnimatorS = S(view, T(wjaVar, 1.0f), 0.0f);
        if (objectAnimatorS == null) {
            bfb.b(view, T(wjaVar2, 1.0f));
        }
        return objectAnimatorS;
    }

    public final ObjectAnimator S(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        bfb.b(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, bfb.b, f2);
        xj3 xj3Var = new xj3(view);
        objectAnimatorOfFloat.addListener(xj3Var);
        o().a(xj3Var);
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public final void g(wja wjaVar) {
        Visibility.N(wjaVar);
        View view = wjaVar.b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = view.getVisibility() == 0 ? Float.valueOf(bfb.a.J(view)) : Float.valueOf(0.0f);
        }
        wjaVar.a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.Transition
    public final boolean t() {
        return true;
    }

    public Fade(int i2) {
        R(i2);
    }
}
