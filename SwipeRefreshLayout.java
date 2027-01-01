package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.az6;
import defpackage.b71;
import defpackage.bz6;
import defpackage.cf8;
import defpackage.d7b;
import defpackage.j71;
import defpackage.m3a;
import defpackage.m71;
import defpackage.n3a;
import defpackage.o3a;
import defpackage.p3a;
import defpackage.pq1;
import defpackage.q3a;
import defpackage.r6b;
import defpackage.vz;
import defpackage.xy6;
import defpackage.yy6;
import defpackage.zy6;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class SwipeRefreshLayout extends ViewGroup implements az6, zy6, xy6, bz6 {
    public static final int[] L = {R.attr.enabled};
    public n3a A;
    public n3a B;
    public o3a C;
    public o3a D;
    public boolean E;
    public int F;
    public boolean G;
    public boolean H;
    public final m3a I;
    public final n3a J;
    public final n3a K;
    public View a;
    public q3a b;
    public boolean c;
    public final int d;
    public float e;
    public float f;
    public final vz g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final yy6 f271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f272i;
    public final int[] j;
    public final int[] k;
    public boolean l;
    public final int m;
    public int n;
    public float o;
    public float p;
    public boolean q;
    public int r;
    public final DecelerateInterpolator s;
    public final b71 t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public final m71 z;

    public SwipeRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = false;
        this.e = -1.0f;
        this.f272i = new int[2];
        this.j = new int[2];
        this.k = new int[2];
        this.r = -1;
        this.u = -1;
        this.I = new m3a(this, 0);
        this.J = new n3a(this, 2);
        this.K = new n3a(this, 3);
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.m = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.s = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.F = (int) (displayMetrics.density * 40.0f);
        b71 b71Var = new b71(getContext());
        float f = b71Var.getContext().getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = b71Var.getContext().obtainStyledAttributes(cf8.a);
        b71Var.b = typedArrayObtainStyledAttributes.getColor(0, -328966);
        typedArrayObtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap weakHashMap = d7b.a;
        r6b.s(b71Var, f * 4.0f);
        shapeDrawable.getPaint().setColor(b71Var.b);
        b71Var.setBackground(shapeDrawable);
        this.t = b71Var;
        m71 m71Var = new m71(getContext());
        this.z = m71Var;
        m71Var.c(1);
        this.t.setImageDrawable(this.z);
        this.t.setVisibility(8);
        addView(this.t);
        setChildrenDrawingOrderEnabled(true);
        int i2 = (int) (displayMetrics.density * 64.0f);
        this.x = i2;
        this.e = i2;
        this.g = new vz(8);
        this.f271h = new yy6(this);
        setNestedScrollingEnabled(true);
        int i3 = -this.F;
        this.n = i3;
        this.w = i3;
        k(1.0f);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, L);
        setEnabled(typedArrayObtainStyledAttributes2.getBoolean(0, true));
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void setColorViewAlpha(int i2) {
        this.t.getBackground().setAlpha(i2);
        this.z.setAlpha(i2);
    }

    @Override // defpackage.zy6
    public final void a(int i2, View view) {
        if (i2 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.zy6
    public final void b(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            onNestedScrollAccepted(view, view2, i2);
        }
    }

    public boolean c() {
        View view = this.a;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    public final void d() {
        if (this.a == null) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (!childAt.equals(this.t)) {
                    this.a = childAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f271h.a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.f271h.b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.f271h.c(i2, i3, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.f271h.d(i2, i3, i4, i5, iArr, 0, null);
    }

    @Override // defpackage.zy6
    public final void e(View view, int i2, int i3, int i4, int i5, int i6) {
        i(view, i2, i3, i4, i5, i6, this.k);
    }

    public final void f(float f) {
        int i2 = 1;
        if (f > this.e) {
            m(true, true);
            return;
        }
        this.c = false;
        m71 m71Var = this.z;
        j71 j71Var = m71Var.a;
        j71Var.e = 0.0f;
        j71Var.f = 0.0f;
        m71Var.invalidateSelf();
        m3a m3aVar = new m3a(this, i2);
        this.v = this.n;
        n3a n3aVar = this.K;
        n3aVar.reset();
        n3aVar.setDuration(200L);
        n3aVar.setInterpolator(this.s);
        b71 b71Var = this.t;
        b71Var.a = m3aVar;
        b71Var.clearAnimation();
        b71Var.startAnimation(n3aVar);
        j71 j71Var2 = m71Var.a;
        if (j71Var2.n) {
            j71Var2.n = false;
        }
        m71Var.invalidateSelf();
    }

    public final void g(float f) {
        float f2;
        o3a o3aVar;
        o3a o3aVar2;
        m71 m71Var = this.z;
        j71 j71Var = m71Var.a;
        if (!j71Var.n) {
            j71Var.n = true;
        }
        m71Var.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f / this.e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f) - this.e;
        int i2 = this.y;
        if (i2 > 0) {
            f2 = i2;
        } else {
            boolean z = this.G;
            int i3 = this.x;
            if (z) {
                i3 -= this.w;
            }
            f2 = i3;
        }
        double dMax = Math.max(0.0f, Math.min(fAbs, f2 * 2.0f) / f2) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i4 = this.w + ((int) ((f2 * fMin) + (f2 * fPow * 2.0f)));
        b71 b71Var = this.t;
        if (b71Var.getVisibility() != 0) {
            b71Var.setVisibility(0);
        }
        b71Var.setScaleX(1.0f);
        b71Var.setScaleY(1.0f);
        if (f < this.e) {
            if (m71Var.a.t > 76 && ((o3aVar2 = this.C) == null || !o3aVar2.hasStarted() || o3aVar2.hasEnded())) {
                o3a o3aVar3 = new o3a(this, m71Var.a.t, 76);
                o3aVar3.setDuration(300L);
                b71Var.a = null;
                b71Var.clearAnimation();
                b71Var.startAnimation(o3aVar3);
                this.C = o3aVar3;
            }
        } else if (m71Var.a.t < 255 && ((o3aVar = this.D) == null || !o3aVar.hasStarted() || o3aVar.hasEnded())) {
            o3a o3aVar4 = new o3a(this, m71Var.a.t, 255);
            o3aVar4.setDuration(300L);
            b71Var.a = null;
            b71Var.clearAnimation();
            b71Var.startAnimation(o3aVar4);
            this.D = o3aVar4;
        }
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        j71 j71Var2 = m71Var.a;
        j71Var2.e = 0.0f;
        j71Var2.f = fMin2;
        m71Var.invalidateSelf();
        float fMin3 = Math.min(1.0f, fMax);
        j71 j71Var3 = m71Var.a;
        if (fMin3 != j71Var3.p) {
            j71Var3.p = fMin3;
        }
        m71Var.invalidateSelf();
        m71Var.a.g = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
        m71Var.invalidateSelf();
        setTargetOffsetTopAndBottom(i4 - this.n);
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i2, int i3) {
        int i4 = this.u;
        if (i4 < 0) {
            return i3;
        }
        if (i3 == i2 - 1) {
            return i4;
        }
        return i3 >= i4 ? i3 + 1 : i3;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.g.c();
    }

    public int getProgressCircleDiameter() {
        return this.F;
    }

    public int getProgressViewEndOffset() {
        return this.x;
    }

    public int getProgressViewStartOffset() {
        return this.w;
    }

    @Override // defpackage.zy6
    public final void h(View view, int i2, int i3, int[] iArr, int i4) {
        if (i4 == 0) {
            onNestedPreScroll(view, i2, i3, iArr);
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f271h.f(0);
    }

    @Override // defpackage.az6
    public final void i(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (i6 != 0) {
            return;
        }
        int i7 = iArr[1];
        if (i6 == 0) {
            this.f271h.d(i2, i3, i4, i5, this.j, i6, iArr);
        }
        int i8 = i5 - (iArr[1] - i7);
        int i9 = i8 == 0 ? this.j[1] + i5 : i8;
        if (i9 >= 0 || c()) {
            return;
        }
        float fAbs = this.f + Math.abs(i9);
        this.f = fAbs;
        g(fAbs);
        iArr[1] = iArr[1] + i8;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f271h.d;
    }

    @Override // defpackage.zy6
    public final boolean j(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            return onStartNestedScroll(view, view2, i2);
        }
        return false;
    }

    public final void k(float f) {
        int i2 = this.v;
        setTargetOffsetTopAndBottom((i2 + ((int) ((this.w - i2) * f))) - this.t.getTop());
    }

    public final void l() {
        this.t.clearAnimation();
        this.z.stop();
        this.t.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.w - this.n);
        this.n = this.t.getTop();
    }

    public final void m(boolean z, boolean z2) {
        if (this.c != z) {
            this.E = z2;
            d();
            this.c = z;
            b71 b71Var = this.t;
            m3a m3aVar = this.I;
            if (!z) {
                n3a n3aVar = new n3a(this, 1);
                this.B = n3aVar;
                n3aVar.setDuration(150L);
                b71Var.a = m3aVar;
                b71Var.clearAnimation();
                b71Var.startAnimation(this.B);
                return;
            }
            this.v = this.n;
            n3a n3aVar2 = this.J;
            n3aVar2.reset();
            n3aVar2.setDuration(200L);
            n3aVar2.setInterpolator(this.s);
            if (m3aVar != null) {
                b71Var.a = m3aVar;
            }
            b71Var.clearAnimation();
            b71Var.startAnimation(n3aVar2);
        }
    }

    public final void n(float f) {
        float f2 = this.p;
        float f3 = f - f2;
        float f4 = this.d;
        if (f3 <= f4 || this.q) {
            return;
        }
        this.o = f2 + f4;
        this.q = true;
        this.z.setAlpha(76);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        d();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !c() && !this.c && !this.l) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.q = false;
                    this.r = -1;
                } else if (actionMasked == 2) {
                    int i2 = this.r;
                    if (i2 == -1) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                    if (iFindPointerIndex >= 0) {
                        n(motionEvent.getY(iFindPointerIndex));
                    }
                } else if (actionMasked == 3) {
                    this.q = false;
                    this.r = -1;
                } else if (actionMasked == 6) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == this.r) {
                        this.r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    }
                }
                return this.q;
            }
            setTargetOffsetTopAndBottom(this.w - this.t.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.r = pointerId;
            this.q = false;
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 >= 0) {
                this.p = motionEvent.getY(iFindPointerIndex2);
                return this.q;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.a == null) {
            d();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.t.getMeasuredWidth();
        int measuredHeight2 = this.t.getMeasuredHeight();
        int i6 = measuredWidth / 2;
        int i7 = measuredWidth2 / 2;
        int i8 = this.n;
        this.t.layout(i6 - i7, i8, i6 + i7, measuredHeight2 + i8);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.a == null) {
            d();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.t.measure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(this.F, 1073741824));
        this.u = -1;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == this.t) {
                this.u = i4;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.f271h.a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.f271h.b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        if (i3 > 0) {
            float f = this.f;
            if (f > 0.0f) {
                float f2 = i3;
                if (f2 > f) {
                    iArr[1] = (int) f;
                    this.f = 0.0f;
                } else {
                    this.f = f - f2;
                    iArr[1] = i3;
                }
                g(this.f);
            }
        }
        if (this.G && i3 > 0 && this.f == 0.0f && Math.abs(i3 - iArr[1]) > 0) {
            this.t.setVisibility(8);
        }
        int i4 = i2 - iArr[0];
        int i5 = i3 - iArr[1];
        int[] iArr2 = this.f272i;
        if (dispatchNestedPreScroll(i4, i5, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        i(view, i2, i3, i4, i5, 0, this.k);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        this.g.b = i2;
        startNestedScroll(i2 & 2);
        this.f = 0.0f;
        this.l = true;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRefreshing(savedState.a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return (!isEnabled() || this.c || (i2 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.g.b = 0;
        this.l = false;
        float f = this.f;
        if (f > 0.0f) {
            f(f);
            this.f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !c() && !this.c && !this.l) {
            if (actionMasked == 0) {
                this.r = motionEvent.getPointerId(0);
                this.q = false;
                return true;
            }
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.r);
                if (iFindPointerIndex < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.q) {
                    float y = (motionEvent.getY(iFindPointerIndex) - this.o) * 0.5f;
                    this.q = false;
                    f(y);
                }
                this.r = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.r);
                if (iFindPointerIndex2 < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(iFindPointerIndex2);
                n(y2);
                if (this.q) {
                    float f = (y2 - this.o) * 0.5f;
                    if (f > 0.0f) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        g(f);
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.r) {
                            this.r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            return true;
                        }
                    }
                    return true;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (actionIndex2 < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.r = motionEvent.getPointerId(actionIndex2);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent;
        View view = this.a;
        if (view != null) {
            WeakHashMap weakHashMap = d7b.a;
            if (!r6b.p(view)) {
                if (this.H || (parent = getParent()) == null) {
                    return;
                }
                parent.requestDisallowInterceptTouchEvent(z);
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setAnimationProgress(float f) {
        this.t.setScaleX(f);
        this.t.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        d();
        m71 m71Var = this.z;
        j71 j71Var = m71Var.a;
        j71Var.f3377i = iArr;
        j71Var.a(0);
        j71Var.a(0);
        m71Var.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = pq1.getColor(context, iArr[i2]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i2) {
        this.e = i2;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        l();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z) {
        this.H = z;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f271h.g(z);
    }

    public void setOnRefreshListener(@Nullable q3a q3aVar) {
        this.b = q3aVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i2) {
        setProgressBackgroundColorSchemeResource(i2);
    }

    public void setProgressBackgroundColorSchemeColor(int i2) {
        this.t.setBackgroundColor(i2);
    }

    public void setProgressBackgroundColorSchemeResource(int i2) {
        setProgressBackgroundColorSchemeColor(pq1.getColor(getContext(), i2));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.c == z) {
            m(z, false);
            return;
        }
        this.c = z;
        boolean z2 = this.G;
        int i2 = this.x;
        if (!z2) {
            i2 += this.w;
        }
        setTargetOffsetTopAndBottom(i2 - this.n);
        this.E = false;
        b71 b71Var = this.t;
        b71Var.setVisibility(0);
        this.z.setAlpha(255);
        n3a n3aVar = new n3a(this, 0);
        this.A = n3aVar;
        n3aVar.setDuration(this.m);
        m3a m3aVar = this.I;
        if (m3aVar != null) {
            b71Var.a = m3aVar;
        }
        b71Var.clearAnimation();
        b71Var.startAnimation(this.A);
    }

    public void setSize(int i2) {
        if (i2 == 0 || i2 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i2 == 0) {
                this.F = (int) (displayMetrics.density * 56.0f);
            } else {
                this.F = (int) (displayMetrics.density * 40.0f);
            }
            this.t.setImageDrawable(null);
            this.z.c(i2);
            this.t.setImageDrawable(this.z);
        }
    }

    public void setSlingshotDistance(int i2) {
        this.y = i2;
    }

    public void setTargetOffsetTopAndBottom(int i2) {
        b71 b71Var = this.t;
        b71Var.bringToFront();
        WeakHashMap weakHashMap = d7b.a;
        b71Var.offsetTopAndBottom(i2);
        this.n = b71Var.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i2) {
        return this.f271h.h(i2, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.f271h.i(0);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final boolean a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcelable parcelable, boolean z) {
            super(parcelable);
            this.a = z;
        }
    }

    public void setOnChildScrollUpCallback(@Nullable p3a p3aVar) {
    }
}
