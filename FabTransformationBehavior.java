package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import defpackage.cr0;
import defpackage.d7b;
import defpackage.f61;
import defpackage.hl9;
import defpackage.ho;
import defpackage.hw6;
import defpackage.j2b;
import defpackage.j72;
import defpackage.k05;
import defpackage.l03;
import defpackage.l13;
import defpackage.o71;
import defpackage.r6b;
import defpackage.r71;
import defpackage.s71;
import defpackage.sa2;
import defpackage.t71;
import defpackage.ux;
import defpackage.w34;
import defpackage.wn6;
import defpackage.xn6;
import defpackage.yi3;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect c;
    public final RectF d;
    public final RectF e;
    public final int[] f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1082h;

    public FabTransformationBehavior() {
        this.c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }

    public static float B(j72 j72Var, xn6 xn6Var, float f) {
        long j = xn6Var.a;
        long j2 = xn6Var.b;
        xn6 xn6VarF = ((wn6) j72Var.b).f("expansion");
        return ho.a(f, 0.0f, xn6Var.b().getInterpolation((((xn6VarF.a + xn6VarF.b) + 17) - j) / j2));
    }

    public static Pair y(float f, float f2, boolean z, j72 j72Var) {
        xn6 xn6VarF;
        xn6 xn6VarF2;
        if (f == 0.0f || f2 == 0.0f) {
            xn6VarF = ((wn6) j72Var.b).f("translationXLinear");
            xn6VarF2 = ((wn6) j72Var.b).f("translationYLinear");
        } else if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
            xn6VarF = ((wn6) j72Var.b).f("translationXCurveDownwards");
            xn6VarF2 = ((wn6) j72Var.b).f("translationYCurveDownwards");
        } else {
            xn6VarF = ((wn6) j72Var.b).f("translationXCurveUpwards");
            xn6VarF2 = ((wn6) j72Var.b).f("translationYCurveUpwards");
        }
        return new Pair(xn6VarF, xn6VarF2);
    }

    public final float A(View view, View view2, k05 k05Var) {
        RectF rectF = this.d;
        C(view, rectF);
        rectF.offset(this.g, this.f1082h);
        RectF rectF2 = this.e;
        C(view2, rectF2);
        k05Var.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void C(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract j72 D(Context context, boolean z);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean f(View view, View view2) {
        int expandedComponentIdHint;
        if (view.getVisibility() != 8) {
            return (view2 instanceof FloatingActionButton) && ((expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint()) == 0 || expandedComponentIdHint == view.getId());
        }
        j2b.h("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void g(c cVar) {
        if (cVar.f206h == 0) {
            cVar.f206h = 80;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0152  */
    /* JADX WARN: Code duplicated, block: B:97:0x035b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet x(View view, View view2, boolean z, boolean z2) {
        ObjectAnimator objectAnimatorOfFloat;
        float f;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList;
        AnimatorSet animatorSetT;
        int i2;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2;
        j72 j72VarD = D(view2.getContext(), z);
        if (z) {
            this.g = view.getTranslationX();
            this.f1082h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        WeakHashMap weakHashMap = d7b.a;
        float fI = r6b.i(view2) - r6b.i(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-fI);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fI);
        }
        ((wn6) j72VarD.b).f("elevation").a(objectAnimatorOfFloat);
        arrayList2.add(objectAnimatorOfFloat);
        float fZ = z(view, view2, (k05) j72VarD.c);
        float fA = A(view, view2, (k05) j72VarD.c);
        Pair pairY = y(fZ, fA, z, j72VarD);
        xn6 xn6Var = (xn6) pairY.first;
        xn6 xn6Var2 = (xn6) pairY.second;
        RectF rectF = this.e;
        Rect rect = this.c;
        RectF rectF2 = this.d;
        if (z) {
            f = 0.0f;
            if (!z2) {
                view2.setTranslationX(-fZ);
                view2.setTranslationY(-fA);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fB = B(j72VarD, xn6Var, -fZ);
            float fB2 = B(j72VarD, xn6Var2, -fA);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF2.set(rect);
            C(view2, rectF);
            rectF.offset(fB, fB2);
            rectF.intersect(rectF2);
            rectF2.set(rectF);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            f = 0.0f;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fZ);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fA);
        }
        xn6Var.a(objectAnimatorOfFloat2);
        xn6Var2.a(objectAnimatorOfFloat3);
        arrayList2.add(objectAnimatorOfFloat2);
        arrayList2.add(objectAnimatorOfFloat3);
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        float fZ2 = z(view, view2, (k05) j72VarD.c);
        float fA2 = A(view, view2, (k05) j72VarD.c);
        Pair pairY2 = y(fZ2, fA2, z, j72VarD);
        xn6 xn6Var3 = (xn6) pairY2.first;
        xn6 xn6Var4 = (xn6) pairY2.second;
        Property property = View.TRANSLATION_X;
        if (!z) {
            fZ2 = this.g;
        }
        float f2 = fA2;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fZ2);
        Property property2 = View.TRANSLATION_Y;
        if (!z) {
            f2 = this.f1082h;
        }
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, f2);
        xn6Var3.a(objectAnimatorOfFloat7);
        xn6Var4.a(objectAnimatorOfFloat8);
        arrayList2.add(objectAnimatorOfFloat7);
        arrayList2.add(objectAnimatorOfFloat8);
        boolean z3 = view2 instanceof t71;
        if (z3 && (view instanceof ImageView)) {
            t71 t71Var = (t71) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList3;
            } else {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, l03.a, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, l03.a, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new cr0(view2, 2));
                ((wn6) j72VarD.b).f("iconFade").a(objectAnimatorOfInt2);
                arrayList2.add(objectAnimatorOfInt2);
                l13 l13Var = new l13(1, t71Var, drawable);
                arrayList = arrayList3;
                arrayList.add(l13Var);
            }
        } else {
            arrayList = arrayList3;
        }
        if (z3) {
            t71 t71Var2 = (t71) view2;
            k05 k05Var = (k05) j72VarD.c;
            C(view, rectF2);
            rectF2.offset(this.g, this.f1082h);
            C(view2, rectF);
            rectF.offset(-z(view, view2, k05Var), f);
            float fCenterX = rectF2.centerX() - rectF.left;
            k05 k05Var2 = (k05) j72VarD.c;
            C(view, rectF2);
            rectF2.offset(this.g, this.f1082h);
            C(view2, rectF);
            rectF.offset(0.0f, -A(view, view2, k05Var2));
            float fCenterY = rectF2.centerY() - rectF.top;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (floatingActionButton.isLaidOut()) {
                rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                floatingActionButton.j(rect);
            }
            float fWidth2 = rect.width() / 2.0f;
            xn6 xn6VarF = ((wn6) j72VarD.b).f("expansion");
            if (z) {
                if (!z2) {
                    t71Var2.setRevealInfo(new s71(fCenterX, fCenterY, fWidth2));
                }
                if (z2) {
                    fWidth2 = t71Var2.getRevealInfo().c;
                }
                animatorSetT = hw6.T(t71Var2, fCenterX, fCenterY, sa2.p(fCenterX, fCenterY, fWidth, fHeight));
                animatorSetT.addListener(new o71(t71Var2, 1));
                long j = xn6VarF.a;
                int i3 = (int) fCenterX;
                int i4 = (int) fCenterY;
                if (j > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i3, i4, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j);
                    arrayList2.add(animatorCreateCircularReveal);
                }
            } else {
                float f3 = t71Var2.getRevealInfo().c;
                AnimatorSet animatorSetT2 = hw6.T(t71Var2, fCenterX, fCenterY, fWidth2);
                long j2 = xn6VarF.a;
                int i5 = (int) fCenterX;
                int i6 = (int) fCenterY;
                if (j2 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i5, i6, f3, f3);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j2);
                    arrayList2.add(animatorCreateCircularReveal2);
                }
                long j3 = xn6VarF.a;
                long j4 = xn6VarF.b;
                hl9 hl9Var = ((wn6) j72VarD.b).a;
                long jMax = 0;
                int i7 = 0;
                for (int i8 = hl9Var.c; i7 < i8; i8 = i8) {
                    xn6 xn6Var5 = (xn6) hl9Var.k(i7);
                    jMax = Math.max(jMax, xn6Var5.a + xn6Var5.b);
                    i7++;
                    hl9Var = hl9Var;
                }
                long j5 = j3 + j4;
                if (j5 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i5, i6, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j5);
                    animatorCreateCircularReveal3.setDuration(jMax - j5);
                    arrayList2.add(animatorCreateCircularReveal3);
                }
                animatorSetT = animatorSetT2;
            }
            xn6VarF.a(animatorSetT);
            arrayList2.add(animatorSetT);
            arrayList.add(new o71(t71Var2, 0));
        }
        if (z3) {
            t71 t71Var3 = (t71) view2;
            WeakHashMap weakHashMap2 = d7b.a;
            ColorStateList colorStateListG = r6b.g(view);
            int colorForState = colorStateListG != null ? colorStateListG.getColorForState(view.getDrawableState(), colorStateListG.getDefaultColor()) : 0;
            int i9 = 16777215 & colorForState;
            if (z) {
                if (!z2) {
                    t71Var3.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(t71Var3, r71.a, i9);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(t71Var3, r71.a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(ux.b);
            ((wn6) j72VarD.b).f(TtmlNode.ATTR_TTS_COLOR).a(objectAnimatorOfInt);
            arrayList2.add(objectAnimatorOfInt);
        }
        if (view2 instanceof ViewGroup) {
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            ViewGroup viewGroup = null;
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            } else if ((view2 instanceof TransformationChildLayout) || (view2 instanceof TransformationChildCard)) {
                View childAt = ((ViewGroup) view2).getChildAt(0);
                if (childAt instanceof ViewGroup) {
                    viewGroup = (ViewGroup) childAt;
                }
            } else {
                viewGroup = (ViewGroup) view2;
            }
            if (viewGroup == null) {
                i2 = 0;
            } else {
                if (z) {
                    if (!z2) {
                        f61.a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    i2 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, f61.a, 1.0f);
                } else {
                    i2 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, f61.a, 0.0f);
                }
                ((wn6) j72VarD.b).f("contentFade").a(objectAnimatorOfFloat4);
                arrayList2.add(objectAnimatorOfFloat4);
            }
        } else {
            i2 = 0;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        w34.E(animatorSet, arrayList2);
        animatorSet.addListener(new yi3(z, view2, view));
        int size = arrayList.size();
        for (int i10 = i2; i10 < size; i10++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList.get(i10));
        }
        return animatorSet;
    }

    public final float z(View view, View view2, k05 k05Var) {
        RectF rectF = this.d;
        C(view, rectF);
        rectF.offset(this.g, this.f1082h);
        RectF rectF2 = this.e;
        C(view2, rectF2);
        k05Var.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }
}
