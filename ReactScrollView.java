package com.facebook.react.views.scroll;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.Overflow;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ak8;
import defpackage.bh8;
import defpackage.cib;
import defpackage.cp;
import defpackage.d12;
import defpackage.d7b;
import defpackage.dib;
import defpackage.dm8;
import defpackage.e94;
import defpackage.eib;
import defpackage.f94;
import defpackage.fib;
import defpackage.gi5;
import defpackage.hh8;
import defpackage.ih8;
import defpackage.ik8;
import defpackage.jk8;
import defpackage.jr0;
import defpackage.lu0;
import defpackage.nk8;
import defpackage.ok8;
import defpackage.pk8;
import defpackage.pv9;
import defpackage.qba;
import defpackage.qk8;
import defpackage.rj8;
import defpackage.rk8;
import defpackage.rv;
import defpackage.sk4;
import defpackage.t50;
import defpackage.tk8;
import defpackage.uk8;
import defpackage.v10;
import defpackage.vk8;
import defpackage.vq5;
import defpackage.we7;
import defpackage.x46;
import defpackage.x7c;
import defpackage.xi3;
import defpackage.y46;
import defpackage.yzb;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ReactScrollView extends ScrollView implements hh8, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, bh8, ak8, pk8, rk8, nk8, ok8, qk8, cib {
    public static Field K = null;
    public static boolean L = false;
    public int A;
    public int B;
    public pv9 C;
    public tk8 D;
    public PointerEvents E;
    public long F;
    public int G;
    public y46 H;
    public int I;
    public int J;
    public final we7 a;
    public final OverScroller b;
    public final sk4 c;
    public final Rect d;
    public final ObjectAnimator e;
    public Rect f;
    public dib g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f946i;
    public Overflow j;
    public boolean k;
    public boolean l;
    public Runnable m;
    public boolean n;
    public boolean o;
    public boolean p;
    public ColorDrawable q;
    public int r;
    public boolean s;
    public int t;
    public List u;
    public boolean v;
    public boolean w;
    public int x;
    public View y;
    public ReadableMap z;

    public ReactScrollView(qba qbaVar) {
        super(qbaVar);
        this.a = new we7();
        this.c = new sk4();
        this.d = new Rect();
        this.e = ObjectAnimator.ofInt(this, "scrollY", 0, 0);
        this.b = getOverScrollerFromParent();
        setOnHierarchyChangeListener(this);
        setScrollBarStyle(33554432);
        setClipChildren(false);
        d7b.o(this, new jk8());
        l();
    }

    private View getContentView() {
        return getChildAt(0);
    }

    private int getMaxScrollY() {
        View view = this.y;
        return Math.max(0, (view == null ? 0 : view.getHeight()) - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
    }

    private int getSnapInterval() {
        int i2 = this.t;
        return i2 != 0 ? i2 : getHeight();
    }

    @Override // defpackage.qk8
    public final void a(int i2, int i3) {
        scrollTo(i2, i3);
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.b;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currY = overScroller.getCurrY();
        boolean zComputeScrollOffset = overScroller.computeScrollOffset();
        overScroller.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo(getScrollX(), (overScroller.getCurrY() - currY) + i3);
            return;
        }
        this.b.fling(getScrollX(), i3, 0, (int) (overScroller.getCurrVelocity() * Math.signum(overScroller.getFinalY() - overScroller.getStartY())), 0, 0, 0, Integer.MAX_VALUE);
    }

    @Override // defpackage.qk8
    public final void b(int i2, int i3) {
        vk8.o(this, i2, i3);
        if (m()) {
            this.A = -1;
            this.B = -1;
        } else {
            this.A = i2;
            this.B = i3;
        }
    }

    @Override // defpackage.bh8
    public final boolean c(View view) {
        Rect rect = this.d;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        view.getDrawingRect(rect);
        return iComputeScrollDeltaToGetChildRectOnScreen != 0 && Math.abs(iComputeScrollDeltaToGetChildRectOnScreen) < rect.width();
    }

    @Override // defpackage.nk8
    public final void d(int i2, int i3) {
        ObjectAnimator objectAnimator = this.e;
        objectAnimator.cancel();
        int iF = vk8.f(getContext());
        objectAnimator.setDuration(iF).setIntValues(i2, i3);
        objectAnimator.start();
        if (this.p) {
            vk8.c(this, ScrollEventType.MOMENTUM_BEGIN, 0.0f, iF > 0 ? (i3 - i2) / iF : 0);
            getFlingAnimator().addListener(new uk8(this, 0));
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (!PointerEvents.canChildrenBeTouchTarget(this.E)) {
            return false;
        }
        if (motionEvent.getActionMasked() != 8 || motionEvent.getAxisValue(9) == 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        boolean zDispatchGenericMotionEvent = super.dispatchGenericMotionEvent(motionEvent);
        if (zDispatchGenericMotionEvent && (this.l || this.t != 0 || this.u != null || this.x != 0)) {
            Runnable runnable = this.m;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            gi5 gi5Var = new gi5(this, 20);
            this.m = gi5Var;
            postOnAnimationDelayed(gi5Var, 20L);
        }
        return zDispatchGenericMotionEvent;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void draw(Canvas canvas) {
        if (this.r != 0) {
            View contentView = getContentView();
            if (this.q != null && contentView != null && contentView.getBottom() < getHeight()) {
                this.q.setBounds(0, contentView.getBottom(), getWidth(), getHeight());
                this.q.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // defpackage.ak8
    public final void e(int i2, int i3, int i4, int i5) {
        this.f.set(i2, i3, i4, i5);
    }

    @Override // android.widget.ScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.o || !(keyCode == 19 || keyCode == 20)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // defpackage.hh8
    public final void f(Rect rect) {
        Rect rect2 = this.f946i;
        yzb.f(rect2);
        rect.set(rect2);
    }

    @Override // android.widget.ScrollView
    public final void fling(int i2) {
        if (Build.VERSION.SDK_INT == 28) {
            float fSignum = Math.signum(this.a.d);
            if (fSignum == 0.0f) {
                fSignum = Math.signum(i2);
            }
            i2 = (int) (Math.abs(i2) * fSignum);
        }
        int i3 = i2;
        if (this.l) {
            i(i3);
        } else if (this.b != null) {
            this.b.fling(getScrollX(), getScrollY(), 0, i3, 0, 0, 0, Integer.MAX_VALUE, 0, ((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
            WeakHashMap weakHashMap = d7b.a;
            postInvalidateOnAnimation();
        } else {
            super.fling(i3);
        }
        k(0, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i2) {
        View viewD;
        View viewFocusSearch = super.focusSearch(view, i2);
        return (!d12.c.enableCustomFocusSearchOnClippedElementsAndroid() || !(viewFocusSearch == null || findViewById(viewFocusSearch.getId()) == null) || (viewD = vk8.d(this, view, i2)) == null) ? viewFocusSearch : viewD;
    }

    @Override // defpackage.hh8
    public final void g(Set set) {
        if (this.n) {
            Trace.beginSection(rv.r0("ReactScrollView.updateClippingRect"));
            try {
                yzb.f(this.f946i);
                ih8.a(this, this.f946i);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof hh8) {
                    ((hh8) contentView).g(set);
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public float getBottomFadingEdgeStrength() {
        return this.J / Math.max(this.I, this.J);
    }

    public int getFadingEdgeLengthEnd() {
        return this.J;
    }

    public int getFadingEdgeLengthStart() {
        return this.I;
    }

    @Override // defpackage.nk8
    @NonNull
    public ValueAnimator getFlingAnimator() {
        return this.e;
    }

    @Override // defpackage.ok8
    public long getLastScrollDispatchTime() {
        return this.F;
    }

    @Nullable
    public OverScroller getOverScrollerFromParent() {
        if (!L) {
            L = true;
            try {
                Field declaredField = ScrollView.class.getDeclaredField("mScroller");
                K = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                xi3.o("ReactNative", "Failed to get mScroller field for ScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = K;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    xi3.o("ReactNative", "Failed to cast mScroller field in ScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e) {
                x7c.o("Failed to get mScroller from ScrollView!", e);
            }
        }
        return overScroller;
    }

    @Override // defpackage.ak8
    @Nullable
    public String getOverflow() {
        int i2 = ik8.a[this.j.ordinal()];
        if (i2 == 1) {
            return TJAdUnitConstants.String.HIDDEN;
        }
        if (i2 == 2) {
            return "scroll";
        }
        if (i2 != 3) {
            return null;
        }
        return TJAdUnitConstants.String.VISIBLE;
    }

    @Override // defpackage.ak8
    public Rect getOverflowInset() {
        return this.f;
    }

    public PointerEvents getPointerEvents() {
        return this.E;
    }

    @Override // defpackage.pk8
    public tk8 getReactScrollViewScrollState() {
        return this.D;
    }

    @Override // defpackage.hh8
    /* JADX INFO: renamed from: getRemoveClippedSubviews */
    public boolean get_removeClippedSubviews() {
        return this.n;
    }

    @Override // defpackage.bh8
    public boolean getScrollEnabled() {
        return this.o;
    }

    @Override // defpackage.ok8
    public int getScrollEventThrottle() {
        return this.G;
    }

    @Override // defpackage.rk8
    @Nullable
    public pv9 getStateWrapper() {
        return this.C;
    }

    @Override // android.widget.ScrollView, android.view.View
    public float getTopFadingEdgeStrength() {
        return this.I / Math.max(this.I, this.J);
    }

    @Override // defpackage.cib
    public dib getVirtualViewContainerState() {
        if (this.g == null) {
            this.g = d12.c.enableVirtualViewContainerStateExperimental() ? new fib(this) : new eib(this);
        }
        return this.g;
    }

    public final void h() {
        awakenScrollBars();
    }

    public final void i(int i2) {
        int iFloor;
        int iMin;
        int iIntValue;
        int iIntValue2;
        int top;
        int top2;
        int height;
        OverScroller overScroller;
        int scrollY = i2;
        if (getChildCount() <= 0) {
            return;
        }
        int i3 = 1;
        if (this.t == 0 && this.u == null && this.x == 0) {
            double snapInterval = getSnapInterval();
            double dG = vk8.g(this, getScrollY(), getReactScrollViewScrollState().a.y, scrollY);
            double dN = n(i2);
            double d = dG / snapInterval;
            int iFloor2 = (int) Math.floor(d);
            int iCeil = (int) Math.ceil(d);
            int iRound = (int) Math.round(d);
            int iRound2 = (int) Math.round(dN / snapInterval);
            if (scrollY > 0 && iCeil == iFloor2) {
                iCeil++;
            } else if (scrollY < 0 && iFloor2 == iCeil) {
                iFloor2--;
            }
            if (scrollY > 0 && iRound < iCeil && iRound2 > iFloor2) {
                iRound = iCeil;
            } else if (scrollY < 0 && iRound > iFloor2 && iRound2 < iCeil) {
                iRound = iFloor2;
            }
            double d2 = ((double) iRound) * snapInterval;
            if (d2 != dG) {
                this.f945h = true;
                b(getScrollX(), (int) d2);
                return;
            }
            return;
        }
        boolean z = getFlingAnimator() != this.e;
        int maxScrollY = getMaxScrollY();
        int iN = n(i2);
        if (this.s) {
            iN = getScrollY();
        }
        int height2 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        List list = this.u;
        if (list != null) {
            iIntValue2 = ((Integer) list.get(0)).intValue();
            iIntValue = ((Integer) v10.c(1, this.u)).intValue();
            iMin = maxScrollY;
            iFloor = 0;
            for (int i4 = 0; i4 < this.u.size(); i4++) {
                int iIntValue3 = ((Integer) this.u.get(i4)).intValue();
                if (iIntValue3 <= iN && iN - iIntValue3 < iN - iFloor) {
                    iFloor = iIntValue3;
                }
                if (iIntValue3 >= iN && iIntValue3 - iN < iMin - iN) {
                    iMin = iIntValue3;
                }
            }
        } else {
            int i5 = this.x;
            if (i5 != 0) {
                int i6 = this.t;
                if (i6 > 0) {
                    double d3 = ((double) iN) / ((double) i6);
                    double dFloor = Math.floor(d3);
                    int i7 = this.t;
                    iFloor = Math.max(j(i5, (int) (dFloor * ((double) i7)), i7, height2), 0);
                    int i8 = this.x;
                    double dCeil = Math.ceil(d3);
                    int i9 = this.t;
                    iMin = Math.min(j(i8, (int) (dCeil * ((double) i9)), i9, height2), maxScrollY);
                } else {
                    ViewGroup viewGroup = (ViewGroup) getContentView();
                    int iMin2 = maxScrollY;
                    int i10 = iMin2;
                    int i11 = 0;
                    int i12 = 0;
                    int iMax = 0;
                    while (i11 < viewGroup.getChildCount()) {
                        View childAt = viewGroup.getChildAt(i11);
                        int i13 = this.x;
                        if (i13 != i3) {
                            if (i13 == 2) {
                                top2 = childAt.getTop();
                                height = (height2 - childAt.getHeight()) / 2;
                            } else if (i13 != 3) {
                                cp.h(this.x, "Invalid SnapToAlignment value: ");
                                return;
                            } else {
                                top2 = childAt.getTop();
                                height = height2 - childAt.getHeight();
                            }
                            top = top2 - height;
                        } else {
                            top = childAt.getTop();
                        }
                        if (top <= iN && iN - top < iN - i12) {
                            i12 = top;
                        }
                        if (top >= iN && top - iN < i10 - iN) {
                            i10 = top;
                        }
                        iMin2 = Math.min(iMin2, top);
                        iMax = Math.max(iMax, top);
                        i11++;
                        i3 = 1;
                    }
                    int iMax2 = Math.max(i12, iMin2);
                    iMin = Math.min(i10, iMax);
                    iFloor = iMax2;
                }
            } else {
                double snapInterval2 = getSnapInterval();
                double d4 = ((double) iN) / snapInterval2;
                iFloor = (int) (Math.floor(d4) * snapInterval2);
                iMin = Math.min((int) (Math.ceil(d4) * snapInterval2), maxScrollY);
            }
            iIntValue = maxScrollY;
            iIntValue2 = 0;
        }
        int i14 = iN - iFloor;
        int i15 = iMin - iN;
        int i16 = Math.abs(i14) < Math.abs(i15) ? iFloor : iMin;
        if (this.w || iN < iIntValue) {
            if (this.v || iN > iIntValue2) {
                if (scrollY > 0) {
                    if (!z) {
                        scrollY += (int) (((double) i15) * 10.0d);
                    }
                    iN = iMin;
                } else if (scrollY < 0) {
                    if (!z) {
                        scrollY -= (int) (((double) i14) * 10.0d);
                    }
                    iN = iFloor;
                } else {
                    iN = i16;
                }
            } else if (getScrollY() > iIntValue2) {
                iN = iIntValue2;
            }
        } else if (getScrollY() < iIntValue) {
            iN = iIntValue;
        }
        int iMin3 = Math.min(Math.max(0, iN), maxScrollY);
        if (z || (overScroller = this.b) == null) {
            b(getScrollX(), iMin3);
            return;
        }
        this.f945h = true;
        int scrollX = getScrollX();
        int scrollY2 = getScrollY();
        if (scrollY == 0) {
            scrollY = iMin3 - getScrollY();
        }
        overScroller.fling(scrollX, scrollY2, 0, scrollY, 0, 0, iMin3, iMin3, 0, (iMin3 == 0 || iMin3 == maxScrollY) ? height2 / 2 : 0);
        postInvalidateOnAnimation();
    }

    public final int j(int i2, int i3, int i4, int i5) {
        int i6;
        if (i2 == 1) {
            return i3;
        }
        if (i2 == 2) {
            i6 = (i5 - i4) / 2;
        } else {
            if (i2 != 3) {
                cp.h(this.x, "Invalid SnapToAlignment value: ");
                return 0;
            }
            i6 = i5 - i4;
        }
        return i3 - i6;
    }

    public final void k(int i2, int i3) {
        if (this.m != null) {
            return;
        }
        if (this.p) {
            CopyOnWriteArrayList copyOnWriteArrayList = vk8.a;
            vk8.c(this, ScrollEventType.MOMENTUM_BEGIN, i2, i3);
        }
        this.f945h = false;
        t50 t50Var = new t50(this, 3);
        this.m = t50Var;
        postOnAnimationDelayed(t50Var, 20L);
    }

    public final void l() {
        this.f = new Rect();
        this.g = null;
        this.f945h = false;
        this.f946i = null;
        this.j = d12.c.enablePropsUpdateReconciliationAndroid() ? Overflow.VISIBLE : Overflow.SCROLL;
        this.k = false;
        this.l = false;
        this.m = null;
        this.n = false;
        this.o = true;
        this.p = false;
        this.q = null;
        this.r = 0;
        this.s = false;
        this.t = 0;
        this.u = null;
        this.v = true;
        this.w = true;
        this.x = 0;
        this.y = null;
        this.z = null;
        this.A = -1;
        this.B = -1;
        this.C = null;
        this.D = new tk8();
        this.E = PointerEvents.AUTO;
        this.F = 0L;
        this.G = 0;
        this.H = null;
        this.I = 0;
        this.J = 0;
    }

    public final boolean m() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    public final int n(int i2) {
        return getFlingAnimator() == this.e ? vk8.l(this, 0, i2, 0, getMaxScrollY()).y : vk8.g(this, getScrollY(), getReactScrollViewScrollState().a.y, i2) + vk8.l(this, 0, i2, 0, getMaxScrollY()).y;
    }

    public final void o(int i2, boolean z) {
        int childCount = getChildCount();
        yzb.e(childCount <= 1, "React Native ScrollView should not have more than one child, it should have exactly 1 child; a content View");
        if (childCount > 0) {
            for (int i3 = 0; i3 < childCount; i3++) {
                getChildAt(i3).setTranslationY(i2);
            }
            setPadding(0, 0, 0, i2);
        }
        if (z) {
            getReactScrollViewScrollState().b = i2;
            vk8.e(this);
        }
        setRemoveClippedSubviews(this.n);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.n) {
            g(null);
        }
        y46 y46Var = this.H;
        if (y46Var != null) {
            y46Var.c();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        this.y = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        View view3 = this.y;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
            this.y = null;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        dm8 dm8Var;
        super.onDetachedFromWindow();
        y46 y46Var = this.H;
        if (y46Var != null) {
            y46Var.d();
        }
        dib dibVar = this.g;
        if (dibVar == null || (dm8Var = dibVar.g) == null) {
            return;
        }
        dibVar.f2624h.getViewTreeObserver().removeOnWindowFocusChangeListener(dm8Var);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.j != Overflow.VISIBLE) {
            lu0.p(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(R.id.react_test_id);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.o) {
            if (!PointerEvents.canChildrenBeTouchTarget(this.E)) {
                return true;
            }
            try {
                if (super.onInterceptTouchEvent(motionEvent)) {
                    if (!d12.c.shouldTriggerResponderTransferOnScrollAndroid()) {
                        e94.E(this, motionEvent);
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList = vk8.a;
                    vk8.c(this, ScrollEventType.BEGIN_DRAG, 0.0f, 0.0f);
                    this.k = true;
                    getFlingAnimator().cancel();
                    return true;
                }
            } catch (IllegalArgumentException e) {
                xi3.m(e, "ReactNative", "Error intercepting touch event.");
                return false;
            }
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (m()) {
            int scrollX = this.A;
            if (scrollX == -1) {
                scrollX = getScrollX();
            }
            int scrollY = this.B;
            if (scrollY == -1) {
                scrollY = getScrollY();
            }
            scrollTo(scrollX, scrollY);
        }
        vk8.b(this);
        dib dibVar = this.g;
        if (dibVar != null) {
            dibVar.c(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (this.y == null) {
            return;
        }
        y46 y46Var = this.H;
        if (y46Var != null && e94.x(y46Var.a.getId()) != 2) {
            y46Var.e();
        }
        if (isShown() && m()) {
            int scrollY = getScrollY();
            int maxScrollY = getMaxScrollY();
            if (scrollY > maxScrollY) {
                scrollTo(getScrollX(), maxScrollY);
            }
        }
        vk8.a(this);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        f94.f(i2, i3);
        setMeasuredDimension(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onOverScrolled(int i2, int i3, boolean z, boolean z2) {
        int maxScrollY;
        OverScroller overScroller = this.b;
        if (overScroller != null && this.y != null && !overScroller.isFinished() && overScroller.getCurrY() != overScroller.getFinalY() && i3 >= (maxScrollY = getMaxScrollY())) {
            overScroller.abortAnimation();
            i3 = maxScrollY;
        }
        super.onOverScrolled(i2, i3, z, z2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        we7 we7Var = this.a;
        Trace.beginSection(rv.r0("ReactScrollView.onScrollChanged"));
        try {
            super.onScrollChanged(i2, i3, i4, i5);
            this.f945h = true;
            if (we7Var.a(i2, i3)) {
                if (this.n) {
                    g(null);
                }
                float f = we7Var.c;
                float f2 = we7Var.d;
                CopyOnWriteArrayList copyOnWriteArrayList = vk8.a;
                vk8.q(this, getScrollX(), getScrollY());
                vk8.c(this, ScrollEventType.SCROLL, f, f2);
                dib dibVar = this.g;
                if (dibVar != null) {
                    dibVar.c(null);
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.n) {
            g(null);
        }
        dib dibVar = this.g;
        if (dibVar != null) {
            dibVar.c(null);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        if (!this.o || !PointerEvents.canBeTouchTarget(this.E)) {
            return false;
        }
        sk4 sk4Var = this.c;
        sk4Var.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 && this.k) {
            vk8.p(this);
            float f = sk4Var.a;
            float f2 = sk4Var.b;
            vk8.c(this, ScrollEventType.END_DRAG, f, f2);
            if (!d12.c.shouldTriggerResponderTransferOnScrollAndroid()) {
                e94.D(this, motionEvent);
            }
            this.k = false;
            k(Math.round(f), Math.round(f2));
        }
        if (actionMasked == 0 && (runnable = this.m) != null) {
            removeCallbacks(runnable);
            this.m = null;
            getFlingAnimator().cancel();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (view2 != null) {
            View view3 = null;
            for (View view4 = view2; view4 != null && view4 != this; view4 = (View) view4.getParent()) {
                if (view4 instanceof ReactScrollView) {
                    view3 = view4;
                }
            }
            if (view3 == null) {
                view3 = view2;
            }
            Rect rect = new Rect();
            view3.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view3, rect);
            int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
            if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
                scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void scrollTo(int i2, int i3) {
        super.scrollTo(i2, i3);
        vk8.p(this);
        if (m()) {
            this.A = -1;
            this.B = -1;
        } else {
            this.A = i2;
            this.B = i3;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        lu0.n0(this, Integer.valueOf(i2));
    }

    public void setBorderRadius(float f) {
        lu0.p0(this, BorderRadiusProp.values()[BorderRadiusProp.BORDER_RADIUS.ordinal()], Float.isNaN(f) ? null : new vq5(jr0.S(f), LengthPercentageType.POINT));
    }

    public void setBorderStyle(@Nullable String str) {
        lu0.q0(this, str == null ? null : BorderStyle.fromString(str));
    }

    public void setContentOffset(@Nullable ReadableMap readableMap) {
        ReadableMap readableMap2 = this.z;
        if (readableMap2 == null || !readableMap2.equals(readableMap)) {
            this.z = readableMap;
            if (readableMap != null) {
                scrollTo((int) jr0.U((float) (readableMap.hasKey("x") ? readableMap.getDouble("x") : 0.0d)), (int) jr0.U((float) (readableMap.hasKey("y") ? readableMap.getDouble("y") : 0.0d)));
            } else {
                scrollTo(0, 0);
            }
        }
    }

    public void setDecelerationRate(float f) {
        getReactScrollViewScrollState().f = f;
        OverScroller overScroller = this.b;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f);
        }
    }

    public void setDisableIntervalMomentum(boolean z) {
        this.s = z;
    }

    public void setEndFillColor(int i2) {
        if (i2 != this.r) {
            this.r = i2;
            this.q = new ColorDrawable(this.r);
        }
    }

    public void setFadingEdgeLengthEnd(int i2) {
        this.J = i2;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i2) {
        this.I = i2;
        invalidate();
    }

    @Override // defpackage.ok8
    public void setLastScrollDispatchTime(long j) {
        this.F = j;
    }

    public void setMaintainVisibleContentPosition(@Nullable x46 x46Var) {
        y46 y46Var;
        if (x46Var != null && this.H == null) {
            y46 y46Var2 = new y46(this, false);
            this.H = y46Var2;
            y46Var2.c();
        } else if (x46Var == null && (y46Var = this.H) != null) {
            y46Var.d();
            this.H = null;
        }
        y46 y46Var3 = this.H;
        if (y46Var3 != null) {
            y46Var3.c = x46Var;
        }
    }

    public void setOverflow(@Nullable String str) {
        if (str == null) {
            this.j = Overflow.SCROLL;
        } else {
            Overflow overflowFromString = Overflow.fromString(str);
            if (overflowFromString == null) {
                overflowFromString = d12.c.enablePropsUpdateReconciliationAndroid() ? Overflow.VISIBLE : Overflow.SCROLL;
            }
            this.j = overflowFromString;
        }
        invalidate();
    }

    public void setPagingEnabled(boolean z) {
        this.l = z;
    }

    public void setPointerEvents(PointerEvents pointerEvents) {
        this.E = pointerEvents;
    }

    @Override // defpackage.pk8
    public void setReactScrollViewScrollState(tk8 tk8Var) {
        this.D = tk8Var;
        rj8 rj8Var = d12.c;
        if (rj8Var.enableViewCulling() || rj8Var.useTraitHiddenOnAndroid()) {
            o(tk8Var.b, false);
            Point point = tk8Var.c;
            scrollTo(point.x, point.y);
        }
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (z && this.f946i == null) {
            this.f946i = new Rect();
        }
        this.n = z;
        g(null);
    }

    public void setScrollAwayTopPaddingEnabledUnstable(int i2) {
        o(i2, true);
    }

    public void setScrollEnabled(boolean z) {
        this.o = z;
    }

    public void setScrollEventThrottle(int i2) {
        this.G = i2;
    }

    public void setSendMomentumEvents(boolean z) {
        this.p = z;
    }

    public void setSnapInterval(int i2) {
        this.t = i2;
    }

    public void setSnapOffsets(@Nullable List<Integer> list) {
        this.u = list;
    }

    public void setSnapToAlignment(int i2) {
        this.x = i2;
    }

    public void setSnapToEnd(boolean z) {
        this.w = z;
    }

    public void setSnapToStart(boolean z) {
        this.v = z;
    }

    public void setStateWrapper(pv9 pv9Var) {
        this.C = pv9Var;
    }

    public void setScrollPerfTag(@Nullable String str) {
    }
}
