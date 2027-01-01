package com.google.android.material.sidesheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.c;
import androidx.customview.view.AbsSavedState;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.R;
import defpackage.bh9;
import defpackage.cp;
import defpackage.d7b;
import defpackage.dr0;
import defpackage.dv9;
import defpackage.f4;
import defpackage.fb0;
import defpackage.fr0;
import defpackage.g96;
import defpackage.h0;
import defpackage.h8b;
import defpackage.i5;
import defpackage.i96;
import defpackage.ie;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.mq5;
import defpackage.o86;
import defpackage.pe8;
import defpackage.r6b;
import defpackage.s20;
import defpackage.s60;
import defpackage.zg0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements o86 {
    public mq5 a;
    public final g96 b;
    public final ColorStateList c;
    public final bh9 d;
    public final fr0 e;
    public final float f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h8b f1059i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public WeakReference p;
    public WeakReference q;
    public final int r;
    public VelocityTracker s;
    public i96 t;
    public int u;
    public final LinkedHashSet v;
    public final dr0 w;

    public SideSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new fr0(this);
        this.g = true;
        this.f1058h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new dr0(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pe8.Z);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.c = jr0.n(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.d = bh9.d(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).b();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.r = resourceId;
            WeakReference weakReference = this.q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.q = null;
            WeakReference weakReference2 = this.p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = d7b.a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        bh9 bh9Var = this.d;
        if (bh9Var != null) {
            g96 g96Var = new g96(bh9Var);
            this.b = g96Var;
            g96Var.k(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.b.n(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        this.f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void A() {
        View view;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        d7b.l(262144, view);
        d7b.i(0, view);
        d7b.l(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, view);
        d7b.i(0, view);
        int i2 = 6;
        int i3 = 5;
        if (this.f1058h != 5) {
            d7b.m(view, f4.o, null, new ie(this, i3, i2));
        }
        int i4 = 3;
        if (this.f1058h != 3) {
            d7b.m(view, f4.m, null, new ie(this, i4, i2));
        }
    }

    @Override // defpackage.o86
    public final void a(fb0 fb0Var) {
        i96 i96Var = this.t;
        if (i96Var == null) {
            return;
        }
        i96Var.f = fb0Var;
    }

    @Override // defpackage.o86
    public final void b() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final int i2;
        i96 i96Var = this.t;
        if (i96Var == null) {
            return;
        }
        fb0 fb0Var = i96Var.f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        i96Var.f = null;
        int i3 = 5;
        if (fb0Var == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        mq5 mq5Var = this.a;
        if (mq5Var != null && mq5Var.H() != 0) {
            i3 = 3;
        }
        i5 i5Var = new i5(this, 15);
        WeakReference weakReference = this.q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            switch (this.a.a) {
                case 0:
                    i2 = marginLayoutParams.leftMargin;
                    break;
                default:
                    i2 = marginLayoutParams.rightMargin;
                    break;
            }
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: sk9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.a.a.n0(marginLayoutParams, ho.c(valueAnimator.getAnimatedFraction(), i2, 0));
                    view.requestLayout();
                }
            };
        }
        i96Var.b(fb0Var, i3, i5Var, animatorUpdateListener);
    }

    @Override // defpackage.o86
    public final void c(fb0 fb0Var) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        i96 i96Var = this.t;
        if (i96Var == null) {
            return;
        }
        mq5 mq5Var = this.a;
        int i2 = (mq5Var == null || mq5Var.H() == 0) ? 5 : 3;
        fb0 fb0Var2 = i96Var.f;
        i96Var.f = fb0Var;
        if (fb0Var2 != null) {
            i96Var.c(i2, fb0Var.c, fb0Var.d == 0);
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.p.get();
        WeakReference weakReference2 = this.q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.a.n0(marginLayoutParams, (int) ((view.getScaleX() * this.l) + this.o));
        view2.requestLayout();
    }

    @Override // defpackage.o86
    public final void d() {
        i96 i96Var = this.t;
        if (i96Var == null) {
            return;
        }
        i96Var.a();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void g(c cVar) {
        this.p = null;
        this.f1059i = null;
        this.t = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void j() {
        this.p = null;
        this.f1059i = null;
        this.t = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        h8b h8bVar;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && d7b.e(view) == null) || !this.g) {
            this.j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
            this.j = false;
            return false;
        }
        return (this.j || (h8bVar = this.f1059i) == null || !h8bVar.t(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i2) {
        View view2;
        View view3;
        int left;
        int i3;
        int iF;
        int i4;
        View viewFindViewById;
        WeakHashMap weakHashMap = d7b.a;
        int i5 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.p;
        g96 g96Var = this.b;
        int i6 = 0;
        if (weakReference == null) {
            this.p = new WeakReference(view);
            this.t = new i96(view);
            if (g96Var != null) {
                view.setBackground(g96Var);
                float fI = this.f;
                if (fI == -1.0f) {
                    fI = r6b.i(view);
                }
                g96Var.m(fI);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    r6b.q(view, colorStateList);
                }
            }
            int i7 = this.f1058h == 5 ? 4 : 0;
            if (view.getVisibility() != i7) {
                view.setVisibility(i7);
            }
            A();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (d7b.e(view) == null) {
                d7b.p(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i8 = Gravity.getAbsoluteGravity(((c) view.getLayoutParams()).c, i2) == 3 ? 1 : 0;
        mq5 mq5Var = this.a;
        if (mq5Var == null || mq5Var.H() != i8) {
            c cVar = null;
            bh9 bh9Var = this.d;
            if (i8 == 0) {
                this.a = new mq5(this, i5);
                if (bh9Var != null) {
                    WeakReference weakReference2 = this.p;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof c)) {
                        cVar = (c) view3.getLayoutParams();
                    }
                    if (cVar == null || ((ViewGroup.MarginLayoutParams) cVar).rightMargin <= 0) {
                        s60 s60VarG = bh9Var.g();
                        s60VarG.f = new h0(0.0f);
                        s60VarG.g = new h0(0.0f);
                        bh9 bh9VarB = s60VarG.b();
                        if (g96Var != null) {
                            g96Var.setShapeAppearanceModel(bh9VarB);
                        }
                    }
                }
            } else {
                if (i8 != 1) {
                    zg0.p(ij6.k(i8, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                    return false;
                }
                this.a = new mq5(this, i6);
                if (bh9Var != null) {
                    WeakReference weakReference3 = this.p;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof c)) {
                        cVar = (c) view2.getLayoutParams();
                    }
                    if (cVar == null || ((ViewGroup.MarginLayoutParams) cVar).leftMargin <= 0) {
                        s60 s60VarG2 = bh9Var.g();
                        s60VarG2.e = new h0(0.0f);
                        s60VarG2.f4094h = new h0(0.0f);
                        bh9 bh9VarB2 = s60VarG2.b();
                        if (g96Var != null) {
                            g96Var.setShapeAppearanceModel(bh9VarB2);
                        }
                    }
                }
            }
        }
        if (this.f1059i == null) {
            this.f1059i = new h8b(coordinatorLayout.getContext(), coordinatorLayout, this.w);
        }
        int iF2 = this.a.F(view);
        coordinatorLayout.v(i2, view);
        this.m = coordinatorLayout.getWidth();
        switch (this.a.a) {
            case 0:
                left = coordinatorLayout.getLeft();
                break;
            default:
                left = coordinatorLayout.getRight();
                break;
        }
        this.n = left;
        this.l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            switch (this.a.a) {
                case 0:
                    i3 = marginLayoutParams.leftMargin;
                    break;
                default:
                    i3 = marginLayoutParams.rightMargin;
                    break;
            }
        } else {
            i3 = 0;
        }
        this.o = i3;
        int i9 = this.f1058h;
        if (i9 == 1 || i9 == 2) {
            iF = iF2 - this.a.F(view);
        } else if (i9 == 3) {
            iF = 0;
        } else {
            if (i9 != 5) {
                cp.h(this.f1058h, "Unexpected value: ");
                return false;
            }
            iF = this.a.C();
        }
        view.offsetLeftAndRight(iF);
        if (this.q == null && (i4 = this.r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i4)) != null) {
            this.q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                j2b.c();
                return false;
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i2, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i4, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void r(View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.getSuperState() != null) {
            savedState.getSuperState();
        }
        int i2 = savedState.a;
        if (i2 == 1 || i2 == 2) {
            i2 = 5;
        }
        this.f1058h = i2;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable s(View view) {
        return new SavedState((Parcelable) View.BaseSavedState.EMPTY_STATE, (SideSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1058h == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.f1059i.m(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.j && y()) {
            float fAbs = Math.abs(this.u - motionEvent.getX());
            h8b h8bVar = this.f1059i;
            if (fAbs > h8bVar.b) {
                h8bVar.c(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.j;
    }

    public final void w(int i2) {
        if (i2 == 1 || i2 == 2) {
            throw new IllegalArgumentException(dv9.l(new StringBuilder("STATE_"), i2 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            x(i2);
            return;
        }
        View view = (View) this.p.get();
        s20 s20Var = new s20(this, i2, 24);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = d7b.a;
            if (view.isAttachedToWindow()) {
                view.post(s20Var);
                return;
            }
        }
        s20Var.run();
    }

    public final void x(int i2) {
        View view;
        if (this.f1058h == i2) {
            return;
        }
        this.f1058h = i2;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i3 = this.f1058h == 5 ? 4 : 0;
        if (view.getVisibility() != i3) {
            view.setVisibility(i3);
        }
        Iterator it = this.v.iterator();
        if (it.hasNext()) {
            throw dv9.e(it);
        }
        A();
    }

    public final boolean y() {
        if (this.f1059i != null) {
            return this.g || this.f1058h == 1;
        }
        return false;
    }

    public final void z(View view, int i2, boolean z) {
        int iZ;
        if (i2 == 3) {
            iZ = this.a.z();
        } else {
            if (i2 != 5) {
                zg0.p(dv9.h("Invalid state to get outer edge offset: ", i2));
                return;
            }
            iZ = this.a.C();
        }
        h8b h8bVar = this.f1059i;
        if (h8bVar == null || (!z ? h8bVar.u(view, iZ, view.getTop()) : h8bVar.s(iZ, view.getTop()))) {
            x(i2);
        } else {
            x(2);
            this.e.b(i2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final int a;

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.a);
        }

        public SavedState(@NonNull Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(Parcelable parcelable, @NonNull SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.a = sideSheetBehavior.f1058h;
        }
    }

    public SideSheetBehavior() {
        this.e = new fr0(this);
        this.g = true;
        this.f1058h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new dr0(this, 1);
    }
}
