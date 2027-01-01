package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.a;
import androidx.coordinatorlayout.widget.c;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ab6;
import defpackage.ah3;
import defpackage.bh3;
import defpackage.bh9;
import defpackage.ch3;
import defpackage.d7b;
import defpackage.dv9;
import defpackage.h9c;
import defpackage.hf2;
import defpackage.i5;
import defpackage.i93;
import defpackage.j2b;
import defpackage.j72;
import defpackage.jna;
import defpackage.nf0;
import defpackage.pe8;
import defpackage.u31;
import defpackage.wn6;
import defpackage.yk7;
import defpackage.zg3;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements a {
    public static final u31 I;
    public static final u31 J;
    public static final u31 K;
    public static final u31 L;
    public int A;
    public final ExtendedFloatingActionButtonBehavior B;
    public boolean C;
    public boolean D;
    public boolean E;
    public ColorStateList F;
    public int G;
    public int H;
    public int t;
    public final zg3 u;
    public final zg3 v;
    public final bh3 w;
    public final ah3 x;
    public final int y;
    public int z;

    static {
        Class<Float> cls = Float.class;
        I = new u31(TJAdUnitConstants.String.WIDTH, 11, cls);
        J = new u31(TJAdUnitConstants.String.HEIGHT, 12, cls);
        K = new u31("paddingStart", 13, cls);
        L = new u31("paddingEnd", 14, cls);
    }

    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon), attributeSet, i2);
        boolean z = false;
        this.t = 0;
        int i3 = 5;
        h9c h9cVar = new h9c(i3, z);
        bh3 bh3Var = new bh3(this, h9cVar);
        this.w = bh3Var;
        ah3 ah3Var = new ah3(this, h9cVar);
        this.x = ah3Var;
        this.C = true;
        this.D = false;
        this.E = false;
        Context context2 = getContext();
        this.B = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayL = jna.L(context2, attributeSet, pe8.q, i2, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, new int[0]);
        wn6 wn6VarA = wn6.a(context2, typedArrayL, 5);
        wn6 wn6VarA2 = wn6.a(context2, typedArrayL, 4);
        wn6 wn6VarA3 = wn6.a(context2, typedArrayL, 2);
        wn6 wn6VarA4 = wn6.a(context2, typedArrayL, 6);
        this.y = typedArrayL.getDimensionPixelSize(0, -1);
        int i4 = typedArrayL.getInt(3, 1);
        WeakHashMap weakHashMap = d7b.a;
        this.z = getPaddingStart();
        this.A = getPaddingEnd();
        h9c h9cVar2 = new h9c(i3, z);
        ch3 ab6Var = new ab6(this, 24);
        j72 j72Var = new j72(this, 11, ab6Var, false);
        boolean z2 = true;
        i93 i93Var = new i93(this, 1 == true ? 1 : 0, j72Var, ab6Var);
        if (i4 != 1) {
            ab6Var = i4 != 2 ? i93Var : j72Var;
            z2 = true;
        }
        zg3 zg3Var = new zg3(this, h9cVar2, ab6Var, z2);
        this.v = zg3Var;
        zg3 zg3Var2 = new zg3(this, h9cVar2, new h9c(this, 23), false);
        this.u = zg3Var2;
        bh3Var.f = wn6VarA;
        ah3Var.f = wn6VarA2;
        zg3Var.f = wn6VarA3;
        zg3Var2.f = wn6VarA4;
        typedArrayL.recycle();
        setShapeAppearanceModel(bh9.c(context2, attributeSet, i2, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, bh9.m).b());
        this.F = getTextColors();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0041  */
    /* JADX WARN: Code duplicated, block: B:29:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x0049  */
    /* JADX WARN: Code duplicated, block: B:32:0x004f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f A[LOOP:0: B:35:0x007d->B:36:0x007f, LOOP_END] */
    public static void e(ExtendedFloatingActionButton extendedFloatingActionButton, int i2) {
        nf0 nf0Var;
        int i3;
        AnimatorSet animatorSetA;
        ArrayList arrayList;
        int size;
        ViewGroup.LayoutParams layoutParams;
        if (i2 == 0) {
            nf0Var = extendedFloatingActionButton.w;
        } else if (i2 == 1) {
            nf0Var = extendedFloatingActionButton.x;
        } else if (i2 == 2) {
            nf0Var = extendedFloatingActionButton.u;
        } else {
            if (i2 != 3) {
                j2b.h(dv9.h("Unknown strategy type: ", i2));
                return;
            }
            nf0Var = extendedFloatingActionButton.v;
        }
        if (nf0Var.h()) {
            return;
        }
        WeakHashMap weakHashMap = d7b.a;
        if (!extendedFloatingActionButton.isLaidOut()) {
            int visibility = extendedFloatingActionButton.getVisibility();
            int i4 = extendedFloatingActionButton.t;
            if (visibility == 0 ? i4 == 1 : i4 != 2) {
                if (extendedFloatingActionButton.E) {
                    if (!extendedFloatingActionButton.isInEditMode()) {
                        if (i2 == 2) {
                            layoutParams = extendedFloatingActionButton.getLayoutParams();
                            if (layoutParams != null) {
                                extendedFloatingActionButton.G = layoutParams.width;
                                extendedFloatingActionButton.H = layoutParams.height;
                            } else {
                                extendedFloatingActionButton.G = extendedFloatingActionButton.getWidth();
                                extendedFloatingActionButton.H = extendedFloatingActionButton.getHeight();
                            }
                        }
                        i3 = 0;
                        extendedFloatingActionButton.measure(0, 0);
                        animatorSetA = nf0Var.a();
                        animatorSetA.addListener(new i5(nf0Var, 6));
                        arrayList = (ArrayList) nf0Var.c;
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            animatorSetA.addListener((Animator.AnimatorListener) obj);
                        }
                        animatorSetA.start();
                        return;
                    }
                }
            }
        } else if (!extendedFloatingActionButton.isInEditMode()) {
            if (i2 == 2) {
                layoutParams = extendedFloatingActionButton.getLayoutParams();
                if (layoutParams != null) {
                    extendedFloatingActionButton.G = layoutParams.width;
                    extendedFloatingActionButton.H = layoutParams.height;
                } else {
                    extendedFloatingActionButton.G = extendedFloatingActionButton.getWidth();
                    extendedFloatingActionButton.H = extendedFloatingActionButton.getHeight();
                }
            }
            i3 = 0;
            extendedFloatingActionButton.measure(0, 0);
            animatorSetA = nf0Var.a();
            animatorSetA.addListener(new i5(nf0Var, 6));
            arrayList = (ArrayList) nf0Var.c;
            size = arrayList.size();
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                animatorSetA.addListener((Animator.AnimatorListener) obj2);
            }
            animatorSetA.start();
            return;
        }
        nf0Var.g();
    }

    public final void f(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.a
    @NonNull
    public CoordinatorLayout.Behavior<ExtendedFloatingActionButton> getBehavior() {
        return this.B;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i2 = this.y;
        if (i2 >= 0) {
            return i2;
        }
        WeakHashMap weakHashMap = d7b.a;
        return getIconSize() + (Math.min(getPaddingStart(), getPaddingEnd()) * 2);
    }

    @Nullable
    public wn6 getExtendMotionSpec() {
        return (wn6) this.v.f;
    }

    @Nullable
    public wn6 getHideMotionSpec() {
        return (wn6) this.x.f;
    }

    @Nullable
    public wn6 getShowMotionSpec() {
        return (wn6) this.w.f;
    }

    @Nullable
    public wn6 getShrinkMotionSpec() {
        return (wn6) this.u.f;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.C && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.C = false;
            this.u.g();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.E = z;
    }

    public void setExtendMotionSpec(@Nullable wn6 wn6Var) {
        this.v.f = wn6Var;
    }

    public void setExtendMotionSpecResource(int i2) {
        setExtendMotionSpec(wn6.b(i2, getContext()));
    }

    public void setExtended(boolean z) {
        if (this.C == z) {
            return;
        }
        zg3 zg3Var = z ? this.v : this.u;
        if (zg3Var.h()) {
            return;
        }
        zg3Var.g();
    }

    public void setHideMotionSpec(@Nullable wn6 wn6Var) {
        this.x.f = wn6Var;
    }

    public void setHideMotionSpecResource(int i2) {
        setHideMotionSpec(wn6.b(i2, getContext()));
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
        super.setPadding(i2, i3, i4, i5);
        if (!this.C || this.D) {
            return;
        }
        WeakHashMap weakHashMap = d7b.a;
        this.z = getPaddingStart();
        this.A = getPaddingEnd();
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int i2, int i3, int i4, int i5) {
        super.setPaddingRelative(i2, i3, i4, i5);
        if (!this.C || this.D) {
            return;
        }
        this.z = i2;
        this.A = i4;
    }

    public void setShowMotionSpec(@Nullable wn6 wn6Var) {
        this.w.f = wn6Var;
    }

    public void setShowMotionSpecResource(int i2) {
        setShowMotionSpec(wn6.b(i2, getContext()));
    }

    public void setShrinkMotionSpec(@Nullable wn6 wn6Var) {
        this.u.f = wn6Var;
    }

    public void setShrinkMotionSpecResource(int i2) {
        setShrinkMotionSpec(wn6.b(i2, getContext()));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i2) {
        super.setTextColor(i2);
        this.F = getTextColors();
    }

    @Override // android.widget.TextView
    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.F = getTextColors();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.Behavior<T> {
        public Rect a;
        public final boolean b;
        public final boolean c;

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pe8.r);
            this.b = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.c = typedArrayObtainStyledAttributes.getBoolean(1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final /* bridge */ /* synthetic */ boolean e(Rect rect, View view) {
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final void g(c cVar) {
            if (cVar.f206h == 0) {
                cVar.f206h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                w(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof c ? ((c) layoutParams).a instanceof BottomSheetBehavior : false) {
                    x(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            List listO = coordinatorLayout.o(extendedFloatingActionButton);
            int size = listO.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view2 = (View) listO.get(i3);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof c ? ((c) layoutParams).a instanceof BottomSheetBehavior : false) && x(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (w(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.v(i2, extendedFloatingActionButton);
            return true;
        }

        public final boolean w(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            c cVar = (c) extendedFloatingActionButton.getLayoutParams();
            boolean z = this.b;
            boolean z2 = this.c;
            if ((!z && !z2) || cVar.f != appBarLayout.getId()) {
                return false;
            }
            if (this.a == null) {
                this.a = new Rect();
            }
            Rect rect = this.a;
            hf2.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, z2 ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, z2 ? 3 : 0);
            }
            return true;
        }

        public final boolean x(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            c cVar = (c) extendedFloatingActionButton.getLayoutParams();
            boolean z = this.b;
            boolean z2 = this.c;
            if ((!z && !z2) || cVar.f != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((c) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, z2 ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, z2 ? 3 : 0);
            }
            return true;
        }

        public ExtendedFloatingActionButtonBehavior() {
            this.b = false;
            this.c = true;
        }
    }

    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.extendedFloatingActionButtonStyle);
    }
}
