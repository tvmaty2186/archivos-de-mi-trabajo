package androidx.transition;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.R;
import defpackage.in7;
import defpackage.n71;
import defpackage.wja;
import defpackage.yk7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Explode extends Visibility {
    public static final DecelerateInterpolator I = new DecelerateInterpolator();
    public static final AccelerateInterpolator J = new AccelerateInterpolator();
    public final int[] H;

    public Explode(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H = new int[2];
        this.v = new n71();
    }

    @Override // androidx.transition.Visibility
    public final Animator P(ViewGroup viewGroup, View view, wja wjaVar, wja wjaVar2) {
        if (wjaVar2 == null) {
            return null;
        }
        Rect rect = (Rect) wjaVar2.a.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = this.H;
        S(viewGroup, rect, iArr);
        return in7.s(view, wjaVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, I, this);
    }

    @Override // androidx.transition.Visibility
    public final Animator Q(ViewGroup viewGroup, View view, wja wjaVar, wja wjaVar2) {
        float f;
        float f2;
        if (wjaVar == null) {
            return null;
        }
        Rect rect = (Rect) wjaVar.a.get("android:explode:screenBounds");
        int i2 = rect.left;
        int i3 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) wjaVar.b.getTag(R.id.transition_position);
        if (iArr != null) {
            int i4 = iArr[0];
            f = (i4 - rect.left) + translationX;
            int i5 = iArr[1];
            f2 = (i5 - rect.top) + translationY;
            rect.offsetTo(i4, i5);
        } else {
            f = translationX;
            f2 = translationY;
        }
        int[] iArr2 = this.H;
        S(viewGroup, rect, iArr2);
        return in7.s(view, wjaVar, i2, i3, translationX, translationY, f + iArr2[0], f2 + iArr2[1], J, this);
    }

    public final void S(ViewGroup viewGroup, Rect rect, int[] iArr) {
        int iCenterX;
        int iCenterY;
        int[] iArr2 = this.H;
        viewGroup.getLocationOnScreen(iArr2);
        int i2 = iArr2[0];
        int i3 = iArr2[1];
        yk7 yk7Var = this.w;
        Rect rectK = yk7Var == null ? null : yk7Var.K();
        if (rectK == null) {
            iCenterX = Math.round(viewGroup.getTranslationX()) + (viewGroup.getWidth() / 2) + i2;
            iCenterY = Math.round(viewGroup.getTranslationY()) + (viewGroup.getHeight() / 2) + i3;
        } else {
            iCenterX = rectK.centerX();
            iCenterY = rectK.centerY();
        }
        float fCenterX = rect.centerX() - iCenterX;
        float fCenterY = rect.centerY() - iCenterY;
        if (fCenterX == 0.0f && fCenterY == 0.0f) {
            fCenterX = ((float) (Math.random() * 2.0d)) - 1.0f;
            fCenterY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float fSqrt = (float) Math.sqrt((fCenterY * fCenterY) + (fCenterX * fCenterX));
        int i4 = iCenterX - i2;
        int i5 = iCenterY - i3;
        float fMax = Math.max(i4, viewGroup.getWidth() - i4);
        float fMax2 = Math.max(i5, viewGroup.getHeight() - i5);
        float fSqrt2 = (float) Math.sqrt((fMax2 * fMax2) + (fMax * fMax));
        iArr[0] = Math.round((fCenterX / fSqrt) * fSqrt2);
        iArr[1] = Math.round(fSqrt2 * (fCenterY / fSqrt));
    }

    public final void T(wja wjaVar) {
        View view = wjaVar.b;
        int[] iArr = this.H;
        view.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        wjaVar.a.put("android:explode:screenBounds", new Rect(i2, i3, view.getWidth() + i2, view.getHeight() + i3));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public final void d(wja wjaVar) {
        Visibility.N(wjaVar);
        T(wjaVar);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public final void g(wja wjaVar) {
        Visibility.N(wjaVar);
        T(wjaVar);
    }

    @Override // androidx.transition.Transition
    public final boolean t() {
        return true;
    }
}
