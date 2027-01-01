package com.google.android.material.bottomsheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.c;
import androidx.customview.view.AbsSavedState;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.R;
import defpackage.bh9;
import defpackage.cr0;
import defpackage.d7b;
import defpackage.dr0;
import defpackage.dv9;
import defpackage.eg0;
import defpackage.er0;
import defpackage.f4;
import defpackage.f94;
import defpackage.fb0;
import defpackage.fr0;
import defpackage.g96;
import defpackage.gk3;
import defpackage.h8b;
import defpackage.ho;
import defpackage.i5;
import defpackage.jr0;
import defpackage.m10;
import defpackage.o86;
import defpackage.pe8;
import defpackage.r3;
import defpackage.r6b;
import defpackage.s86;
import defpackage.wu;
import defpackage.xsb;
import defpackage.xy4;
import defpackage.zg0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements o86 {
    public final fr0 A;
    public final ValueAnimator B;
    public final int C;
    public int D;
    public int E;
    public final float F;
    public int G;
    public final float H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public h8b M;
    public boolean N;
    public int O;
    public boolean P;
    public final float Q;
    public int R;
    public int S;
    public int T;
    public WeakReference U;
    public WeakReference V;
    public WeakReference W;
    public final ArrayList X;
    public VelocityTracker Y;
    public s86 Z;
    public final int a;
    public int a0;
    public boolean b;
    public int b0;
    public final float c;
    public boolean c0;
    public final int d;
    public HashMap d0;
    public int e;
    public final SparseIntArray e0;
    public boolean f;
    public final dr0 f0;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g96 f1008i;
    public final ColorStateList j;
    public final int k;
    public final int l;
    public int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public int v;
    public int w;
    public final boolean x;
    public final bh9 y;
    public boolean z;

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i2;
        super(context, attributeSet);
        int i3 = 0;
        this.a = 0;
        this.b = true;
        this.k = -1;
        this.l = -1;
        this.A = new fr0(this);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.X = new ArrayList();
        this.b0 = -1;
        this.e0 = new SparseIntArray();
        this.f0 = new dr0(this, i3);
        this.f1007h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pe8.g);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.j = jr0.n(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.y = bh9.d(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).b();
        }
        bh9 bh9Var = this.y;
        if (bh9Var != null) {
            g96 g96Var = new g96(bh9Var);
            this.f1008i = g96Var;
            g96Var.k(context);
            ColorStateList colorStateList = this.j;
            if (colorStateList != null) {
                this.f1008i.n(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f1008i.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(y(), 1.0f);
        this.B = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.B.addUpdateListener(new cr0(this, i3));
        this.H = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue == null || (i2 = typedValuePeekValue.data) != -1) {
            M(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        } else {
            M(i2);
        }
        L(typedArrayObtainStyledAttributes.getBoolean(8, false));
        this.n = typedArrayObtainStyledAttributes.getBoolean(13, false);
        K(typedArrayObtainStyledAttributes.getBoolean(6, true));
        this.J = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.K = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f <= 0.0f || f >= 1.0f) {
            zg0.p("ratio must be a float value between 0 and 1");
            throw null;
        }
        this.F = f;
        if (this.U != null) {
            this.E = (int) ((1.0f - f) * this.T);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
            if (dimensionPixelOffset < 0) {
                zg0.p("offset must be greater than or equal to 0");
                throw null;
            }
            this.C = dimensionPixelOffset;
            T(this.L, true);
        } else {
            int i4 = typedValuePeekValue2.data;
            if (i4 < 0) {
                zg0.p("offset must be greater than or equal to 0");
                throw null;
            }
            this.C = i4;
            T(this.L, true);
        }
        this.d = typedArrayObtainStyledAttributes.getInt(11, 500);
        this.o = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.p = typedArrayObtainStyledAttributes.getBoolean(18, false);
        this.q = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.r = typedArrayObtainStyledAttributes.getBoolean(20, true);
        this.s = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.t = typedArrayObtainStyledAttributes.getBoolean(15, false);
        this.u = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.x = typedArrayObtainStyledAttributes.getBoolean(23, true);
        typedArrayObtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static View C(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = d7b.a;
        if (r6b.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewC = C(viewGroup.getChildAt(i2));
            if (viewC != null) {
                return viewC;
            }
        }
        return null;
    }

    public static BottomSheetBehavior D(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            zg0.p("The view is not a child of CoordinatorLayout");
            return null;
        }
        CoordinatorLayout.Behavior behavior = ((c) layoutParams).a;
        if (behavior instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behavior;
        }
        zg0.p("The view is not associated with BottomSheetBehavior");
        return null;
    }

    public static int E(int i2, int i3, int i4, int i5) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, i3, i5);
        if (i4 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i4), 1073741824);
        }
        if (size != 0) {
            i4 = Math.min(size, i4);
        }
        return View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
    }

    public final void A(int i2, View view) {
        if (view == null) {
            return;
        }
        d7b.l(524288, view);
        d7b.i(0, view);
        d7b.l(262144, view);
        d7b.i(0, view);
        d7b.l(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, view);
        d7b.i(0, view);
        SparseIntArray sparseIntArray = this.e0;
        int i3 = sparseIntArray.get(i2, -1);
        if (i3 != -1) {
            d7b.l(i3, view);
            d7b.i(0, view);
            sparseIntArray.delete(i2);
        }
    }

    public final void B(int i2) {
        View view = (View) this.U.get();
        if (view != null) {
            ArrayList arrayList = this.X;
            if (arrayList.isEmpty()) {
                return;
            }
            int i3 = this.G;
            if (i2 <= i3 && i3 != F()) {
                F();
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((er0) arrayList.get(i4)).b(view);
            }
        }
    }

    public final int F() {
        if (this.b) {
            return this.D;
        }
        return Math.max(this.C, this.r ? 0 : this.w);
    }

    public final int G(int i2) {
        if (i2 == 3) {
            return F();
        }
        if (i2 == 4) {
            return this.G;
        }
        if (i2 == 5) {
            return this.T;
        }
        if (i2 == 6) {
            return this.E;
        }
        zg0.p(dv9.h("Invalid state to get top offset: ", i2));
        return 0;
    }

    public final boolean H() {
        WeakReference weakReference = this.U;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.U.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void I() {
        this.a0 = -1;
        this.b0 = -1;
        VelocityTracker velocityTracker = this.Y;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.Y = null;
        }
    }

    public final void J(BottomSheetDragHandleView bottomSheetDragHandleView) {
        WeakReference weakReference;
        if (bottomSheetDragHandleView != null || (weakReference = this.V) == null) {
            this.V = new WeakReference(bottomSheetDragHandleView);
            S(1, bottomSheetDragHandleView);
        } else {
            A(1, (View) weakReference.get());
            this.V = null;
        }
    }

    public final void K(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        if (this.U != null) {
            x();
        }
        O((this.b && this.L == 6) ? 3 : this.L);
        T(this.L, true);
        R();
    }

    public final void L(boolean z) {
        if (this.I != z) {
            this.I = z;
            if (!z && this.L == 5) {
                N(4);
            }
            R();
        }
    }

    public final void M(int i2) {
        boolean z = this.f;
        if (i2 == -1) {
            if (z) {
                return;
            } else {
                this.f = true;
            }
        } else {
            if (!z && this.e == i2) {
                return;
            }
            this.f = false;
            this.e = Math.max(0, i2);
        }
        V();
    }

    public final void N(int i2) {
        if (i2 == 1 || i2 == 2) {
            throw new IllegalArgumentException(dv9.l(new StringBuilder("STATE_"), i2 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (this.I || i2 != 5) {
            int i3 = (i2 == 6 && this.b && G(i2) <= this.D) ? 3 : i2;
            WeakReference weakReference = this.U;
            if (weakReference == null || weakReference.get() == null) {
                O(i2);
                return;
            }
            View view = (View) this.U.get();
            wu wuVar = new wu(this, view, i3);
            ViewParent parent = view.getParent();
            if (parent != null && parent.isLayoutRequested()) {
                WeakHashMap weakHashMap = d7b.a;
                if (view.isAttachedToWindow()) {
                    view.post(wuVar);
                    return;
                }
            }
            wuVar.run();
        }
    }

    public final void O(int i2) {
        View view;
        if (this.L == i2) {
            return;
        }
        this.L = i2;
        if (i2 != 4 && i2 != 3 && i2 != 6) {
            boolean z = this.I;
        }
        WeakReference weakReference = this.U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i3 = 0;
        if (i2 == 3) {
            U(true);
        } else if (i2 == 6 || i2 == 5 || i2 == 4) {
            U(false);
        }
        T(i2, true);
        while (true) {
            ArrayList arrayList = this.X;
            if (i3 >= arrayList.size()) {
                R();
                return;
            } else {
                ((er0) arrayList.get(i3)).c(i2, view);
                i3++;
            }
        }
    }

    public final boolean P(View view, float f) {
        if (this.J) {
            return true;
        }
        if (view.getTop() < this.G) {
            return false;
        }
        return Math.abs(((f * this.Q) + ((float) view.getTop())) - ((float) this.G)) / ((float) z()) > 0.5f;
    }

    public final void Q(View view, int i2, boolean z) {
        int iG = G(i2);
        h8b h8bVar = this.M;
        if (h8bVar == null || (!z ? h8bVar.u(view, view.getLeft(), iG) : h8bVar.s(view.getLeft(), iG))) {
            O(i2);
            return;
        }
        O(2);
        T(i2, true);
        this.A.b(i2);
    }

    public final void R() {
        WeakReference weakReference = this.U;
        if (weakReference != null) {
            S(0, (View) weakReference.get());
        }
        WeakReference weakReference2 = this.V;
        if (weakReference2 != null) {
            S(1, (View) weakReference2.get());
        }
    }

    public final void S(int i2, View view) {
        int iB;
        int i3;
        if (view == null) {
            return;
        }
        A(i2, view);
        int i4 = 3;
        int i5 = 6;
        if (!this.b && this.L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            m10 m10Var = new m10(this, i5, i4);
            ArrayList arrayListF = d7b.f(view);
            int i6 = 0;
            while (true) {
                if (i6 >= arrayListF.size()) {
                    int i7 = 0;
                    int i8 = -1;
                    while (true) {
                        int[] iArr = d7b.d;
                        if (i7 >= 32 || i8 != -1) {
                            break;
                        }
                        int i9 = iArr[i7];
                        boolean z = true;
                        for (int i10 = 0; i10 < arrayListF.size(); i10++) {
                            z &= ((f4) arrayListF.get(i10)).b() != i9;
                        }
                        if (z) {
                            i8 = i9;
                        }
                        i7++;
                    }
                    iB = i8;
                    break;
                }
                if (TextUtils.equals(string, ((f4) arrayListF.get(i6)).c())) {
                    iB = ((f4) arrayListF.get(i6)).b();
                    break;
                }
                i6++;
            }
            if (iB != -1) {
                i3 = iB;
                f4 f4Var = new f4(null, i3, string, m10Var, null);
                r3 r3VarC = d7b.c(view);
                if (r3VarC == null) {
                    r3VarC = new r3();
                }
                d7b.o(view, r3VarC);
                d7b.l(f4Var.b(), view);
                d7b.f(view).add(f4Var);
                d7b.i(0, view);
            } else {
                i3 = iB;
            }
            this.e0.put(i2, i3);
        }
        if (this.I) {
            int i11 = 5;
            if (this.L != 5) {
                d7b.m(view, f4.o, null, new m10(this, i11, i4));
            }
        }
        int i12 = this.L;
        int i13 = 4;
        if (i12 == 3) {
            d7b.m(view, f4.n, null, new m10(this, this.b ? 4 : 6, i4));
            return;
        }
        if (i12 == 4) {
            d7b.m(view, f4.m, null, new m10(this, this.b ? 3 : 6, i4));
        } else {
            if (i12 != 6) {
                return;
            }
            d7b.m(view, f4.n, null, new m10(this, i13, i4));
            d7b.m(view, f4.m, null, new m10(this, i4, i4));
        }
    }

    public final void T(int i2, boolean z) {
        g96 g96Var;
        if (i2 == 2) {
            return;
        }
        boolean z2 = this.L == 3 && (this.x || H());
        if (this.z == z2 || (g96Var = this.f1008i) == null) {
            return;
        }
        this.z = z2;
        ValueAnimator valueAnimator = this.B;
        if (!z || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            g96Var.o(this.z ? y() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
        } else {
            valueAnimator.setFloatValues(g96Var.a.f2750i, z2 ? y() : 1.0f);
            valueAnimator.start();
        }
    }

    public final void U(boolean z) {
        WeakReference weakReference = this.U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.d0 != null) {
                    return;
                } else {
                    this.d0 = new HashMap(childCount);
                }
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = coordinatorLayout.getChildAt(i2);
                if (childAt != this.U.get() && z) {
                    this.d0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.d0 = null;
        }
    }

    public final void V() {
        View view;
        if (this.U != null) {
            x();
            if (this.L != 4 || (view = (View) this.U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // defpackage.o86
    public final void a(fb0 fb0Var) {
        s86 s86Var = this.Z;
        if (s86Var == null) {
            return;
        }
        s86Var.f = fb0Var;
    }

    @Override // defpackage.o86
    public final void b() {
        s86 s86Var = this.Z;
        if (s86Var == null) {
            return;
        }
        int i2 = s86Var.d;
        int i3 = s86Var.c;
        fb0 fb0Var = s86Var.f;
        s86Var.f = null;
        if (fb0Var != null) {
            float f = fb0Var.c;
            if (Build.VERSION.SDK_INT >= 34) {
                if (!this.I) {
                    AnimatorSet animatorSetA = s86Var.a();
                    animatorSetA.setDuration(ho.c(f, i3, i2));
                    animatorSetA.start();
                    N(4);
                    return;
                }
                i5 i5Var = new i5(this, 3);
                View view = s86Var.b;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
                objectAnimatorOfFloat.setInterpolator(new gk3(1));
                objectAnimatorOfFloat.setDuration(ho.c(f, i3, i2));
                objectAnimatorOfFloat.addListener(new i5(s86Var, 10));
                objectAnimatorOfFloat.addListener(i5Var);
                objectAnimatorOfFloat.start();
                return;
            }
        }
        N(this.I ? 5 : 4);
    }

    @Override // defpackage.o86
    public final void c(fb0 fb0Var) {
        s86 s86Var = this.Z;
        if (s86Var == null) {
            return;
        }
        fb0 fb0Var2 = s86Var.f;
        s86Var.f = fb0Var;
        if (fb0Var2 == null) {
            return;
        }
        s86Var.b(fb0Var.c);
    }

    @Override // defpackage.o86
    public final void d() {
        s86 s86Var = this.Z;
        if (s86Var == null) {
            return;
        }
        fb0 fb0Var = s86Var.f;
        s86Var.f = null;
        if (fb0Var == null) {
            return;
        }
        AnimatorSet animatorSetA = s86Var.a();
        animatorSetA.setDuration(s86Var.e);
        animatorSetA.start();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void g(c cVar) {
        this.U = null;
        this.M = null;
        this.Z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void j() {
        this.U = null;
        this.M = null;
        this.Z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i2;
        h8b h8bVar;
        if (!view.isShown() || !this.K) {
            this.N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            I();
        }
        if (this.Y == null) {
            this.Y = VelocityTracker.obtain();
        }
        this.Y.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.b0 = (int) motionEvent.getY();
            if (this.L != 2) {
                WeakReference weakReference = this.W;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.t(view2, x, this.b0)) {
                    this.a0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.c0 = true;
                }
            }
            this.N = this.a0 == -1 && !coordinatorLayout.t(view, x, this.b0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.c0 = false;
            this.a0 = -1;
            if (this.N) {
                this.N = false;
                return false;
            }
        }
        if (this.N || (h8bVar = this.M) == null || !h8bVar.t(motionEvent)) {
            WeakReference weakReference2 = this.W;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.N || this.L == 1 || coordinatorLayout.t(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.M == null || (i2 = this.b0) == -1 || Math.abs(i2 - motionEvent.getY()) <= this.M.b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i2) {
        WeakHashMap weakHashMap = d7b.a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i3 = 0;
        if (this.U == null) {
            this.g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z = (Build.VERSION.SDK_INT < 29 || this.n || this.f) ? false : true;
            if (this.o || this.p || this.q || this.s || this.t || this.u || z) {
                f94.o(view, new eg0(this, z));
            }
            xsb.a(view, new xy4(view));
            this.U = new WeakReference(view);
            this.Z = new s86(view);
            g96 g96Var = this.f1008i;
            if (g96Var != null) {
                view.setBackground(g96Var);
                float fI = this.H;
                if (fI == -1.0f) {
                    fI = r6b.i(view);
                }
                g96Var.m(fI);
            } else {
                ColorStateList colorStateList = this.j;
                if (colorStateList != null) {
                    r6b.q(view, colorStateList);
                }
            }
            R();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.M == null) {
            this.M = new h8b(coordinatorLayout.getContext(), coordinatorLayout, this.f0);
        }
        int top = view.getTop();
        coordinatorLayout.v(i2, view);
        this.S = coordinatorLayout.getWidth();
        this.T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.R = height;
        int iMin = this.T;
        int i4 = iMin - height;
        int i5 = this.w;
        if (i4 < i5) {
            boolean z2 = this.r;
            int i6 = this.l;
            if (z2) {
                if (i6 != -1) {
                    iMin = Math.min(iMin, i6);
                }
                this.R = iMin;
            } else {
                int iMin2 = iMin - i5;
                if (i6 != -1) {
                    iMin2 = Math.min(iMin2, i6);
                }
                this.R = iMin2;
            }
        }
        this.D = Math.max(0, this.T - this.R);
        this.E = (int) ((1.0f - this.F) * this.T);
        x();
        int i7 = this.L;
        if (i7 == 3) {
            view.offsetTopAndBottom(F());
        } else if (i7 == 6) {
            view.offsetTopAndBottom(this.E);
        } else if (this.I && i7 == 5) {
            view.offsetTopAndBottom(this.T);
        } else if (i7 == 4) {
            view.offsetTopAndBottom(this.G);
        } else if (i7 == 1 || i7 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        T(this.L, false);
        this.W = new WeakReference(C(view));
        while (true) {
            ArrayList arrayList = this.X;
            if (i3 >= arrayList.size()) {
                return true;
            }
            ((er0) arrayList.get(i3)).a(view);
            i3++;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(E(i2, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, this.k, marginLayoutParams.width), E(i4, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.l, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean n(View view) {
        WeakReference weakReference = this.W;
        return (weakReference == null || view != weakReference.get() || this.L == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i2, int i3, int[] iArr, int i4) {
        if (i4 == 1) {
            return;
        }
        WeakReference weakReference = this.W;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i5 = top - i3;
        if (i3 > 0) {
            if (i5 < F()) {
                int iF = top - F();
                iArr[1] = iF;
                int i6 = -iF;
                WeakHashMap weakHashMap = d7b.a;
                view.offsetTopAndBottom(i6);
                O(3);
            } else {
                if (!this.K) {
                    return;
                }
                iArr[1] = i3;
                WeakHashMap weakHashMap2 = d7b.a;
                view.offsetTopAndBottom(-i3);
                O(1);
            }
        } else if (i3 < 0 && !view2.canScrollVertically(-1)) {
            int i7 = this.G;
            if (i5 > i7 && !this.I) {
                int i8 = top - i7;
                iArr[1] = i8;
                int i9 = -i8;
                WeakHashMap weakHashMap3 = d7b.a;
                view.offsetTopAndBottom(i9);
                O(4);
            } else {
                if (!this.K) {
                    return;
                }
                iArr[1] = i3;
                WeakHashMap weakHashMap4 = d7b.a;
                view.offsetTopAndBottom(-i3);
                O(1);
            }
        }
        B(view.getTop());
        this.O = i3;
        this.P = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void r(View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        savedState.getSuperState();
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 == -1 || (i2 & 1) == 1) {
                this.e = savedState.b;
            }
            if (i2 == -1 || (i2 & 2) == 2) {
                this.b = savedState.c;
            }
            if (i2 == -1 || (i2 & 4) == 4) {
                this.I = savedState.d;
            }
            if (i2 == -1 || (i2 & 8) == 8) {
                this.J = savedState.e;
            }
        }
        int i3 = savedState.a;
        if (i3 == 1 || i3 == 2) {
            this.L = 4;
        } else {
            this.L = i3;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable s(View view) {
        return new SavedState((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
        this.O = 0;
        this.P = false;
        return (i2 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i2) {
        int top;
        int top2;
        int i3;
        float yVelocity;
        int i4 = 3;
        if (view.getTop() == F()) {
            O(3);
            return;
        }
        WeakReference weakReference = this.W;
        if (weakReference != null && view2 == weakReference.get() && this.P) {
            if (this.O > 0) {
                if (!this.b && view.getTop() > this.E) {
                    i4 = 6;
                }
            } else if (this.I) {
                VelocityTracker velocityTracker = this.Y;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.c);
                    yVelocity = this.Y.getYVelocity(this.a0);
                }
                if (P(view, yVelocity)) {
                    i4 = 5;
                } else if (this.O == 0) {
                    top2 = view.getTop();
                    if (this.b) {
                        i3 = this.E;
                        if (top2 < i3) {
                            if (top2 >= Math.abs(top2 - this.G)) {
                            }
                        } else if (Math.abs(top2 - i3) < Math.abs(top2 - this.G)) {
                            i4 = 4;
                        }
                        i4 = 6;
                    } else if (Math.abs(top2 - this.D) >= Math.abs(top2 - this.G)) {
                        i4 = 4;
                    }
                } else {
                    if (!this.b) {
                        top = view.getTop();
                        if (Math.abs(top - this.E) < Math.abs(top - this.G)) {
                            i4 = 6;
                        }
                    }
                    i4 = 4;
                }
            } else if (this.O == 0) {
                top2 = view.getTop();
                if (this.b) {
                    i3 = this.E;
                    if (top2 < i3) {
                        if (top2 >= Math.abs(top2 - this.G)) {
                        }
                    } else if (Math.abs(top2 - i3) < Math.abs(top2 - this.G)) {
                        i4 = 4;
                    }
                    i4 = 6;
                } else if (Math.abs(top2 - this.D) >= Math.abs(top2 - this.G)) {
                    i4 = 4;
                }
            } else {
                if (!this.b) {
                    top = view.getTop();
                    if (Math.abs(top - this.E) < Math.abs(top - this.G)) {
                        i4 = 6;
                    }
                }
                i4 = 4;
            }
            Q(view, i4, false);
            this.P = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i2 = this.L;
        if (i2 == 1 && actionMasked == 0) {
            return true;
        }
        h8b h8bVar = this.M;
        if (h8bVar != null && (this.K || i2 == 1)) {
            h8bVar.m(motionEvent);
        }
        if (actionMasked == 0) {
            I();
        }
        if (this.Y == null) {
            this.Y = VelocityTracker.obtain();
        }
        this.Y.addMovement(motionEvent);
        if (this.M != null && ((this.K || this.L == 1) && actionMasked == 2 && !this.N)) {
            float fAbs = Math.abs(this.b0 - motionEvent.getY());
            h8b h8bVar2 = this.M;
            if (fAbs > h8bVar2.b) {
                h8bVar2.c(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.N;
    }

    public final void w(er0 er0Var) {
        ArrayList arrayList = this.X;
        if (arrayList.contains(er0Var)) {
            return;
        }
        arrayList.add(er0Var);
    }

    public final void x() {
        int iZ = z();
        boolean z = this.b;
        int i2 = this.T;
        if (z) {
            this.G = Math.max(i2 - iZ, this.D);
        } else {
            this.G = i2 - iZ;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    public final float y() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        float f;
        float f2 = 0.0f;
        g96 g96Var = this.f1008i;
        if (g96Var != null && (weakReference = this.U) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            View view = (View) this.U.get();
            if (H() && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                float fI = g96Var.i();
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    float radius = roundedCorner.getRadius();
                    if (radius <= 0.0f || fI <= 0.0f) {
                        f = 0.0f;
                    } else {
                        f = radius / fI;
                    }
                } else {
                    f = 0.0f;
                }
                float fB = g96Var.a.a.f.b(g96Var.g());
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                    float radius2 = roundedCorner2.getRadius();
                    if (radius2 > 0.0f && fB > 0.0f) {
                        f2 = radius2 / fB;
                    }
                }
                return Math.max(f, f2);
            }
        }
        return 0.0f;
    }

    public final int z() {
        int iMin;
        int i2;
        int i3;
        if (this.f) {
            iMin = Math.min(Math.max(this.g, this.T - ((this.S * 9) / 16)), this.R);
            i2 = this.v;
        } else {
            if (!this.n && !this.o && (i3 = this.m) > 0) {
                return Math.max(this.e, i3 + this.f1007h);
            }
            iMin = this.e;
            i2 = this.v;
        }
        return iMin + i2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final int a;
        public final int b;
        public final boolean c;
        public final boolean d;
        public final boolean e;

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readInt() == 1;
            this.d = parcel.readInt() == 1;
            this.e = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c ? 1 : 0);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeInt(this.e ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(Parcelable parcelable, @NonNull BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.a = bottomSheetBehavior.L;
            this.b = bottomSheetBehavior.e;
            this.c = bottomSheetBehavior.b;
            this.d = bottomSheetBehavior.I;
            this.e = bottomSheetBehavior.J;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i2) {
            super(parcelable);
            this.a = i2;
        }
    }

    public BottomSheetBehavior() {
        this.a = 0;
        this.b = true;
        this.k = -1;
        this.l = -1;
        this.A = new fr0(this);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.X = new ArrayList();
        this.b0 = -1;
        this.e0 = new SparseIntArray();
        this.f0 = new dr0(this, 0);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4, int[] iArr) {
    }
}
