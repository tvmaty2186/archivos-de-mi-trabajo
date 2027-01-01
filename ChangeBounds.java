package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.newleaf.app.android.victor.R;
import defpackage.bfb;
import defpackage.cp8;
import defpackage.f6c;
import defpackage.lu0;
import defpackage.mb7;
import defpackage.n39;
import defpackage.u31;
import defpackage.v31;
import defpackage.vja;
import defpackage.w31;
import defpackage.wja;
import defpackage.x31;
import defpackage.y31;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ChangeBounds extends Transition {
    public static final u31 H;
    public static final u31 I;
    public static final u31 J;
    public static final u31 K;
    public static final u31 L;
    public boolean F;
    public static final String[] G = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final cp8 M = new cp8(1);

    static {
        String str = "topLeft";
        Class<PointF> cls = PointF.class;
        H = new u31(str, 0, cls);
        String str2 = "bottomRight";
        I = new u31(str2, 1, cls);
        J = new u31(str2, 2, cls);
        K = new u31(str, 3, cls);
        L = new u31(RequestParameters.POSITION, 4, cls);
    }

    public ChangeBounds(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n39.d);
        boolean z = f6c.x((XmlResourceParser) attributeSet, "resizeClip") ? typedArrayObtainStyledAttributes.getBoolean(0, false) : false;
        typedArrayObtainStyledAttributes.recycle();
        this.F = z;
    }

    public final void N(wja wjaVar) {
        View view = wjaVar.b;
        HashMap map = wjaVar.a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
        if (this.F) {
            map.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.Transition
    public final void d(wja wjaVar) {
        N(wjaVar);
    }

    @Override // androidx.transition.Transition
    public final void g(wja wjaVar) {
        Rect rect;
        N(wjaVar);
        if (!this.F || (rect = (Rect) wjaVar.b.getTag(R.id.transition_clip)) == null) {
            return;
        }
        wjaVar.a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.Transition
    public final Animator k(ViewGroup viewGroup, wja wjaVar, wja wjaVar2) {
        int i2;
        int i3;
        Rect rect;
        Animator animator;
        Animator animatorA;
        if (wjaVar != null) {
            HashMap map = wjaVar.a;
            if (wjaVar2 != null) {
                HashMap map2 = wjaVar2.a;
                ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
                ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
                if (viewGroup2 != null && viewGroup3 != null) {
                    View view = wjaVar2.b;
                    Rect rect2 = (Rect) map.get("android:changeBounds:bounds");
                    Rect rect3 = (Rect) map2.get("android:changeBounds:bounds");
                    int i4 = rect2.left;
                    int i5 = rect3.left;
                    int i6 = rect2.top;
                    int i7 = rect3.top;
                    int i8 = rect2.right;
                    int i9 = rect3.right;
                    int i10 = rect2.bottom;
                    int i11 = rect3.bottom;
                    int i12 = i8 - i4;
                    int i13 = i10 - i6;
                    int i14 = i9 - i5;
                    int i15 = i11 - i7;
                    Rect rect4 = (Rect) map.get("android:changeBounds:clip");
                    Rect rect5 = (Rect) map2.get("android:changeBounds:clip");
                    if ((i12 == 0 || i13 == 0) && (i14 == 0 || i15 == 0)) {
                        i2 = 0;
                    } else {
                        i2 = (i4 == i5 && i6 == i7) ? 0 : 1;
                        if (i8 != i9 || i10 != i11) {
                            i2++;
                        }
                    }
                    if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                        i2++;
                    }
                    int i16 = i2;
                    if (i16 <= 0) {
                        return null;
                    }
                    boolean z = this.F;
                    u31 u31Var = L;
                    if (z) {
                        bfb.a(view, i4, i6, i4 + Math.max(i12, i14), i6 + Math.max(i13, i15));
                        ObjectAnimator objectAnimatorA = (i4 == i5 && i6 == i7) ? null : mb7.a(view, u31Var, this.x.a(i4, i6, i5, i7));
                        boolean z2 = rect4 == null;
                        if (z2) {
                            i3 = 0;
                            rect = new Rect(0, 0, i12, i13);
                        } else {
                            i3 = 0;
                            rect = rect4;
                        }
                        int i17 = rect5 == null ? 1 : i3;
                        Rect rect6 = i17 != 0 ? new Rect(i3, i3, i14, i15) : rect5;
                        if (rect.equals(rect6)) {
                            animator = null;
                        } else {
                            view.setClipBounds(rect);
                            Animator animatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", M, rect, rect6);
                            w31 w31Var = new w31(view, rect, z2, rect6, i17, i4, i6, i8, i10, i5, i7, i9, i11);
                            animatorOfObject.addListener(w31Var);
                            a(w31Var);
                            animator = animatorOfObject;
                        }
                        boolean z3 = vja.a;
                        animatorA = objectAnimatorA;
                        if (objectAnimatorA == null) {
                            animatorA = animator;
                        } else if (animator != null) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorA, animator);
                            animatorA = animatorSet;
                        }
                    } else {
                        bfb.a(view, i4, i6, i8, i10);
                        if (i16 != 2) {
                            animatorA = (i4 == i5 && i6 == i7) ? mb7.a(view, J, this.x.a(i8, i10, i9, i11)) : mb7.a(view, K, this.x.a(i4, i6, i5, i7));
                        } else if (i12 == i14 && i13 == i15) {
                            animatorA = mb7.a(view, u31Var, this.x.a(i4, i6, i5, i7));
                        } else {
                            y31 y31Var = new y31(view);
                            ObjectAnimator objectAnimatorA2 = mb7.a(y31Var, H, this.x.a(i4, i6, i5, i7));
                            ObjectAnimator objectAnimatorA3 = mb7.a(y31Var, I, this.x.a(i8, i10, i9, i11));
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.playTogether(objectAnimatorA2, objectAnimatorA3);
                            animatorSet2.addListener(new v31(y31Var));
                            animatorA = animatorSet2;
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                        lu0.z0(viewGroup4, true);
                        o().a(new x31(viewGroup4));
                    }
                    return animatorA;
                }
            }
        }
        return null;
    }

    @Override // androidx.transition.Transition
    public final String[] q() {
        return G;
    }
}
