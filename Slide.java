package androidx.transition;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import defpackage.an9;
import defpackage.f6c;
import defpackage.in7;
import defpackage.n39;
import defpackage.rk9;
import defpackage.wja;
import defpackage.ym9;
import defpackage.zg0;
import defpackage.zm9;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Slide extends Visibility {
    public static final DecelerateInterpolator I = new DecelerateInterpolator();
    public static final AccelerateInterpolator J = new AccelerateInterpolator();
    public static final ym9 K = new ym9(0);
    public static final ym9 L = new ym9(1);
    public static final zm9 M = new zm9(0);
    public static final ym9 N = new ym9(2);
    public static final ym9 O = new ym9(3);
    public static final zm9 P = new zm9(1);
    public final an9 H;

    public Slide(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        zm9 zm9Var = P;
        this.H = zm9Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n39.f3698h);
        int iV = f6c.v(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        typedArrayObtainStyledAttributes.recycle();
        if (iV == 3) {
            this.H = K;
        } else if (iV == 5) {
            this.H = N;
        } else if (iV == 48) {
            this.H = M;
        } else if (iV == 80) {
            this.H = zm9Var;
        } else if (iV == 8388611) {
            this.H = L;
        } else {
            if (iV != 8388613) {
                zg0.p("Invalid slide direction");
                throw null;
            }
            this.H = O;
        }
        rk9 rk9Var = new rk9();
        rk9Var.f = iV;
        this.v = rk9Var;
    }

    @Override // androidx.transition.Visibility
    public final Animator P(ViewGroup viewGroup, View view, wja wjaVar, wja wjaVar2) {
        if (wjaVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) wjaVar2.a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        an9 an9Var = this.H;
        return in7.s(view, wjaVar2, iArr[0], iArr[1], an9Var.b(viewGroup, view), an9Var.a(viewGroup, view), translationX, translationY, I, this);
    }

    @Override // androidx.transition.Visibility
    public final Animator Q(ViewGroup viewGroup, View view, wja wjaVar, wja wjaVar2) {
        if (wjaVar == null) {
            return null;
        }
        int[] iArr = (int[]) wjaVar.a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        an9 an9Var = this.H;
        return in7.s(view, wjaVar, iArr[0], iArr[1], translationX, translationY, an9Var.b(viewGroup, view), an9Var.a(viewGroup, view), J, this);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public final void d(wja wjaVar) {
        Visibility.N(wjaVar);
        int[] iArr = new int[2];
        wjaVar.b.getLocationOnScreen(iArr);
        wjaVar.a.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public final void g(wja wjaVar) {
        Visibility.N(wjaVar);
        int[] iArr = new int[2];
        wjaVar.b.getLocationOnScreen(iArr);
        wjaVar.a.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Transition
    public final boolean t() {
        return true;
    }
}
