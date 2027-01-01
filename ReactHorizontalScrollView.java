package com.facebook.react.views.scroll;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Trace;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import androidx.annotation.Nullable;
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
import defpackage.gi8;
import defpackage.hh8;
import defpackage.ih8;
import defpackage.jk8;
import defpackage.jr0;
import defpackage.lu0;
import defpackage.nk8;
import defpackage.ok8;
import defpackage.pk8;
import defpackage.pv9;
import defpackage.qba;
import defpackage.qk8;
import defpackage.r6b;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ReactHorizontalScrollView extends HorizontalScrollView implements hh8, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, bh8, ak8, pk8, rk8, nk8, ok8, qk8, cib {
    public static Field L = null;
    public static boolean M = false;
    public int A;
    public int B;
    public pv9 C;
    public tk8 D;
    public PointerEvents E;
    public long F;
    public int G;
    public View H;
    public y46 I;
    public int J;
    public int K;
    public int a;
    public final we7 b;
    public final OverScroller c;
    public final sk4 d;
    public final Rect e;
    public final ObjectAnimator f;
    public Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dib f943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f944i;
    public Rect j;
    public Overflow k;
    public boolean l;
    public boolean m;
    public Runnable n;
    public boolean o;
    public boolean p;
    public boolean q;
    public ColorDrawable r;
    public int s;
    public boolean t;
    public int u;
    public List v;
    public boolean w;
    public boolean x;
    public int y;
    public boolean z;

    public ReactHorizontalScrollView(qba qbaVar) {
        super(qbaVar);
        this.a = Integer.MIN_VALUE;
        this.b = new we7();
        this.d = new sk4();
        this.e = new Rect();
        this.f = ObjectAnimator.ofInt(this, "scrollX", 0, 0);
        this.g = new Rect();
        this.k = Overflow.SCROLL;
        this.m = false;
        this.p = true;
        this.s = 0;
        this.t = false;
        this.u = 0;
        this.w = true;
        this.x = true;
        this.y = 0;
        this.z = false;
        this.A = -1;
        this.B = -1;
        this.C = null;
        this.E = PointerEvents.AUTO;
        this.F = 0L;
        this.G = 0;
        this.J = 0;
        this.K = 0;
        d7b.o(this, new jk8());
        this.c = getOverScrollerFromParent();
        setOnHierarchyChangeListener(this);
        setClipChildren(false);
        n();
    }

    private View getContentView() {
        return getChildAt(0);
    }

    @Nullable
    private OverScroller getOverScrollerFromParent() {
        if (!M) {
            M = true;
            try {
                Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
                L = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                xi3.o("ReactHorizontalScrollView", "Failed to get mScroller field for HorizontalScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = L;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    xi3.o("ReactHorizontalScrollView", "Failed to cast mScroller field in HorizontalScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e) {
                x7c.o("Failed to get mScroller from HorizontalScrollView!", e);
            }
        }
        return overScroller;
    }

    private int getSnapInterval() {
        int i2 = this.u;
        return i2 != 0 ? i2 : getWidth();
    }

    public static HorizontalScrollView h(View view, MotionEvent motionEvent, boolean z) {
        if (view == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return null;
        }
        if (!z && (view instanceof HorizontalScrollView)) {
            WeakHashMap weakHashMap = d7b.a;
            if (r6b.p(view) && (view instanceof ReactHorizontalScrollView) && ((ReactHorizontalScrollView) view).p) {
                return (HorizontalScrollView) view;
            }
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        int i2 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i2 >= viewGroup.getChildCount()) {
                return null;
            }
            HorizontalScrollView horizontalScrollViewH = h(viewGroup.getChildAt(i2), motionEvent, false);
            if (horizontalScrollViewH != null) {
                return horizontalScrollViewH;
            }
            i2++;
        }
    }

    @Override // defpackage.qk8
    public final void a(int i2, int i3) {
        scrollTo(i2, i3);
        p(i2, Integer.MAX_VALUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i2, int i3) {
        if (!this.m || this.z) {
            super.addFocusables(arrayList, i2, i3);
            return;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        super.addFocusables(arrayList2, i2, i3);
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            View view = arrayList2.get(i4);
            i4++;
            View view2 = view;
            if (l(view2) == 0 || c(view2) || view2.isFocused()) {
                arrayList.add(view2);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean arrowScroll(int i2) {
        if (!this.m) {
            return super.arrowScroll(i2);
        }
        boolean z = true;
        this.z = true;
        if (getChildCount() > 0) {
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus(), i2);
            View contentView = getContentView();
            if (contentView == null || viewFindNextFocus == null || viewFindNextFocus.getParent() != contentView) {
                q(i2);
            } else {
                if (l(viewFindNextFocus) != 0) {
                    int iL = l(viewFindNextFocus);
                    Rect rect = this.e;
                    viewFindNextFocus.getDrawingRect(rect);
                    if (iL == 0 || Math.abs(iL) >= rect.width() / 2) {
                        q(i2);
                    }
                }
                viewFindNextFocus.requestFocus();
            }
        } else {
            z = false;
        }
        this.z = false;
        return z;
    }

    @Override // defpackage.qk8
    public final void b(int i2, int i3) {
        vk8.o(this, i2, i3);
        View contentView = getContentView();
        if (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) {
            this.A = i2;
            this.B = i3;
        } else {
            this.A = -1;
            this.B = -1;
        }
    }

    @Override // defpackage.bh8
    public final boolean c(View view) {
        int iL = l(view);
        Rect rect = this.e;
        view.getDrawingRect(rect);
        return iL != 0 && Math.abs(iL) < rect.width();
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        return this.p && super.canScrollHorizontally(i2);
    }

    @Override // defpackage.nk8
    public final void d(int i2, int i3) {
        ObjectAnimator objectAnimator = this.f;
        objectAnimator.cancel();
        int iF = vk8.f(getContext());
        objectAnimator.setDuration(iF).setIntValues(i2, i3);
        objectAnimator.start();
        if (this.q) {
            vk8.c(this, ScrollEventType.MOMENTUM_BEGIN, iF > 0 ? (i3 - i2) / iF : 0, 0.0f);
            getFlingAnimator().addListener(new uk8(this, 0));
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (!PointerEvents.canChildrenBeTouchTarget(this.E)) {
            return false;
        }
        if (motionEvent.getActionMasked() != 8 || motionEvent.getAxisValue(10) == 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        boolean zDispatchGenericMotionEvent = super.dispatchGenericMotionEvent(motionEvent);
        if (zDispatchGenericMotionEvent && (this.m || this.u != 0 || this.v != null || this.y != 0)) {
            Runnable runnable = this.n;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            gi5 gi5Var = new gi5(this, 19);
            this.n = gi5Var;
            postOnAnimationDelayed(gi5Var, 20L);
        }
        return zDispatchGenericMotionEvent;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        if (this.s != 0) {
            View contentView = getContentView();
            if (this.r != null && contentView != null && contentView.getRight() < getWidth()) {
                this.r.setBounds(contentView.getRight(), 0, getWidth(), getHeight());
                this.r.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // defpackage.ak8
    public final void e(int i2, int i3, int i4, int i5) {
        this.g.set(i2, i3, i4, i5);
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.p || !(keyCode == 21 || keyCode == 22)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // defpackage.hh8
    public final void f(Rect rect) {
        Rect rect2 = this.j;
        yzb.f(rect2);
        rect.set(rect2);
    }

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i2) {
        if (Build.VERSION.SDK_INT == 28) {
            i2 = (int) (Math.signum(this.b.c) * Math.abs(i2));
        }
        int i3 = i2;
        if (this.m) {
            j(i3);
        } else if (this.c != null) {
            int width = getWidth();
            WeakHashMap weakHashMap = d7b.a;
            this.c.fling(getScrollX(), getScrollY(), i3, 0, 0, Integer.MAX_VALUE, 0, 0, ((width - getPaddingStart()) - getPaddingEnd()) / 2, 0);
            postInvalidateOnAnimation();
        } else {
            super.fling(i3);
        }
        m(i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i2) {
        View viewD;
        View viewFocusSearch = super.focusSearch(view, i2);
        return (!d12.c.enableCustomFocusSearchOnClippedElementsAndroid() || !(viewFocusSearch == null || findViewById(viewFocusSearch.getId()) == null) || (viewD = vk8.d(this, view, i2)) == null) ? viewFocusSearch : viewD;
    }

    @Override // defpackage.hh8
    public final void g(Set set) {
        if (this.o) {
            Trace.beginSection(rv.r0("ReactHorizontalScrollView.updateClippingRect"));
            try {
                yzb.f(this.j);
                ih8.a(this, this.j);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof hh8) {
                    ((hh8) contentView).g(set);
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    public int getFadingEdgeLengthEnd() {
        return this.K;
    }

    public int getFadingEdgeLengthStart() {
        return this.J;
    }

    @Override // defpackage.nk8
    public ValueAnimator getFlingAnimator() {
        return this.f;
    }

    @Override // defpackage.ok8
    public long getLastScrollDispatchTime() {
        return this.F;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getLeftFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? this.K : this.J) / Math.max(this.J, this.K);
    }

    @Override // defpackage.ak8
    @Nullable
    public String getOverflow() {
        int i2 = gi8.a[this.k.ordinal()];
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
        return this.g;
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
        return this.o;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getRightFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? this.J : this.K) / Math.max(this.J, this.K);
    }

    @Override // defpackage.bh8
    public boolean getScrollEnabled() {
        return this.p;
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

    @Override // defpackage.cib
    public dib getVirtualViewContainerState() {
        if (this.f943h == null) {
            this.f943h = d12.c.enableVirtualViewContainerStateExperimental() ? new fib(this) : new eib(this);
        }
        return this.f943h;
    }

    public final void i() {
        awakenScrollBars();
    }

    public final void j(int i2) {
        int iMin;
        int iMax;
        int iIntValue;
        OverScroller overScroller;
        int scrollX = i2;
        if (getChildCount() <= 0) {
            return;
        }
        if (this.u == 0 && this.v == null && this.y == 0) {
            double snapInterval = getSnapInterval();
            double dG = vk8.g(this, getScrollX(), getReactScrollViewScrollState().a.x, scrollX);
            double dO = o(i2);
            double d = dG / snapInterval;
            int iFloor = (int) Math.floor(d);
            int iCeil = (int) Math.ceil(d);
            int iRound = (int) Math.round(d);
            int iRound2 = (int) Math.round(dO / snapInterval);
            if (scrollX > 0 && iCeil == iFloor) {
                iCeil++;
            } else if (scrollX < 0 && iFloor == iCeil) {
                iFloor--;
            }
            if (scrollX > 0 && iRound < iCeil && iRound2 > iFloor) {
                iRound = iCeil;
            } else if (scrollX < 0 && iRound > iFloor && iRound2 < iCeil) {
                iRound = iFloor;
            }
            double d2 = ((double) iRound) * snapInterval;
            if (d2 != dG) {
                this.f944i = true;
                b((int) d2, getScrollY());
                return;
            }
            return;
        }
        boolean z = getFlingAnimator() != this.f;
        int iMax2 = Math.max(0, computeHorizontalScrollRange() - getWidth());
        int iO = o(i2);
        if (this.t) {
            iO = getScrollX();
        }
        int width = getWidth();
        WeakHashMap weakHashMap = d7b.a;
        int paddingStart = (width - getPaddingStart()) - getPaddingEnd();
        if (getLayoutDirection() == 1) {
            iO = iMax2 - iO;
            scrollX = -scrollX;
        }
        List list = this.v;
        if (list == null || list.isEmpty()) {
            int i3 = this.y;
            if (i3 != 0) {
                int i4 = this.u;
                if (i4 > 0) {
                    double d3 = ((double) iO) / ((double) i4);
                    double dFloor = Math.floor(d3);
                    int i5 = this.u;
                    int iMax3 = Math.max(k(i3, (int) (dFloor * ((double) i5)), i5, paddingStart), 0);
                    int i6 = this.y;
                    double dCeil = Math.ceil(d3);
                    int i7 = this.u;
                    iMin = Math.min(k(i6, (int) (dCeil * ((double) i7)), i7, paddingStart), iMax2);
                    iMax2 = iMax2;
                    iMax = iMax3;
                    iIntValue = 0;
                } else {
                    ViewGroup viewGroup = (ViewGroup) getContentView();
                    int iMin2 = iMax2;
                    int i8 = iMin2;
                    int i9 = 0;
                    int iMax4 = 0;
                    for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                        View childAt = viewGroup.getChildAt(i10);
                        int iK = k(this.y, childAt.getLeft(), childAt.getWidth(), paddingStart);
                        if (iK <= iO && iO - iK < iO - i9) {
                            i9 = iK;
                        }
                        if (iK >= iO && iK - iO < i8 - iO) {
                            i8 = iK;
                        }
                        iMin2 = Math.min(iMin2, iK);
                        iMax4 = Math.max(iMax4, iK);
                    }
                    iMax = Math.max(i9, iMin2);
                    iMin = Math.min(i8, iMax4);
                }
            } else {
                double snapInterval2 = getSnapInterval();
                double d4 = ((double) iO) / snapInterval2;
                int iFloor2 = (int) (Math.floor(d4) * snapInterval2);
                iMin = Math.min((int) (Math.ceil(d4) * snapInterval2), iMax2);
                iMax = iFloor2;
            }
            iIntValue = 0;
        } else {
            iIntValue = ((Integer) this.v.get(0)).intValue();
            iMax2 = ((Integer) v10.c(1, this.v)).intValue();
            iMin = iMax2;
            iMax = 0;
            for (int i11 = 0; i11 < this.v.size(); i11++) {
                int iIntValue2 = ((Integer) this.v.get(i11)).intValue();
                if (iIntValue2 <= iO && iO - iIntValue2 < iO - iMax) {
                    iMax = iIntValue2;
                }
                if (iIntValue2 >= iO && iIntValue2 - iO < iMin - iO) {
                    iMin = iIntValue2;
                }
            }
        }
        int i12 = iO - iMax;
        int i13 = iMin - iO;
        int i14 = Math.abs(i12) < Math.abs(i13) ? iMax : iMin;
        int scrollX2 = getScrollX();
        if (getLayoutDirection() == 1) {
            scrollX2 = iMax2 - scrollX2;
        }
        if (this.x || iO < iMax2) {
            if (this.w || iO > iIntValue) {
                if (scrollX > 0) {
                    if (!z) {
                        scrollX += (int) (((double) i13) * 10.0d);
                    }
                    iO = iMin;
                } else if (scrollX < 0) {
                    if (!z) {
                        scrollX -= (int) (((double) i12) * 10.0d);
                    }
                    iO = iMax;
                } else {
                    iO = i14;
                }
            } else if (scrollX2 > iIntValue) {
                iO = iIntValue;
            }
        } else if (scrollX2 < iMax2) {
            iO = iMax2;
        }
        int iMin3 = Math.min(Math.max(0, iO), iMax2);
        if (getLayoutDirection() == 1) {
            iMin3 = iMax2 - iMin3;
            scrollX = -scrollX;
        }
        int i15 = iMin3;
        if (z || (overScroller = this.c) == null) {
            b(i15, getScrollY());
            return;
        }
        this.f944i = true;
        int scrollX3 = getScrollX();
        int scrollY = getScrollY();
        if (scrollX == 0) {
            scrollX = i15 - getScrollX();
        }
        overScroller.fling(scrollX3, scrollY, scrollX, 0, i15, i15, 0, 0, (i15 == 0 || i15 == iMax2) ? paddingStart / 2 : 0, 0);
        postInvalidateOnAnimation();
    }

    public final int k(int i2, int i3, int i4, int i5) {
        int i6;
        if (i2 == 1) {
            return i3;
        }
        if (i2 == 2) {
            i6 = (i5 - i4) / 2;
        } else {
            if (i2 != 3) {
                cp.h(this.y, "Invalid SnapToAlignment value: ");
                return 0;
            }
            i6 = i5 - i4;
        }
        return i3 - i6;
    }

    public final int l(View view) {
        Rect rect = this.e;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return computeScrollDeltaToGetChildRectOnScreen(rect);
    }

    public final void m(int i2, int i3) {
        if (this.n != null) {
            return;
        }
        if (this.q) {
            CopyOnWriteArrayList copyOnWriteArrayList = vk8.a;
            vk8.c(this, ScrollEventType.MOMENTUM_BEGIN, i2, i3);
        }
        this.f944i = false;
        t50 t50Var = new t50(this, 2);
        this.n = t50Var;
        postOnAnimationDelayed(t50Var, 20L);
    }

    public final void n() {
        this.g = new Rect();
        this.f943h = null;
        this.f944i = false;
        this.j = null;
        this.k = d12.c.enablePropsUpdateReconciliationAndroid() ? Overflow.VISIBLE : Overflow.SCROLL;
        this.l = false;
        this.m = false;
        this.n = null;
        this.o = false;
        this.p = true;
        this.q = false;
        this.r = null;
        this.s = 0;
        this.t = false;
        this.u = 0;
        this.v = null;
        this.w = true;
        this.x = true;
        this.y = 0;
        this.z = false;
        this.A = -1;
        this.B = -1;
        this.C = null;
        this.D = new tk8();
        this.E = PointerEvents.AUTO;
        this.F = 0L;
        this.G = 0;
        this.H = null;
        this.I = null;
        this.J = 0;
        this.K = 0;
    }

    public final int o(int i2) {
        return getFlingAnimator() == this.f ? vk8.l(this, i2, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x : vk8.g(this, getScrollX(), getReactScrollViewScrollState().a.x, i2) + vk8.l(this, i2, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.o) {
            g(null);
        }
        y46 y46Var = this.I;
        if (y46Var != null) {
            y46Var.c();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        this.H = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        View view3 = this.H;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
        this.H = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        dm8 dm8Var;
        super.onDetachedFromWindow();
        y46 y46Var = this.I;
        if (y46Var != null) {
            y46Var.d();
        }
        dib dibVar = this.f943h;
        if (dibVar == null || (dm8Var = dibVar.g) == null) {
            return;
        }
        dibVar.f2624h.getViewTreeObserver().removeOnWindowFocusChangeListener(dm8Var);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.k != Overflow.VISIBLE) {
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

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.p && (motionEvent.getAction() != 0 || h(this, motionEvent, true) == null)) {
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
                    this.l = true;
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

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        OverScroller overScroller;
        int i6 = this.a;
        if (i6 != Integer.MIN_VALUE && (overScroller = this.c) != null && i6 != overScroller.getFinalX() && !overScroller.isFinished()) {
            overScroller.startScroll(this.a, overScroller.getFinalY(), 0, 0);
            overScroller.forceFinished(true);
            this.a = Integer.MIN_VALUE;
        }
        View contentView = getContentView();
        if (contentView != null && contentView.getWidth() != 0 && contentView.getHeight() != 0) {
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
        dib dibVar = this.f943h;
        if (dibVar != null) {
            dibVar.c(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (this.H == null) {
            return;
        }
        if (view.getLayoutDirection() == 1) {
            if (getFlingAnimator().isRunning()) {
                getFlingAnimator().end();
            }
            int i10 = i4 - i2;
            int scrollX = i10 - (i8 - getScrollX());
            scrollTo(scrollX, getScrollY());
            p(scrollX, i10 - getWidth());
        } else {
            y46 y46Var = this.I;
            if (y46Var != null && e94.x(y46Var.a.getId()) != 2) {
                y46Var.e();
            }
        }
        vk8.a(this);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        OverScroller overScroller;
        f94.f(i2, i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        boolean z = getMeasuredHeight() != size2;
        setMeasuredDimension(size, size2);
        if (!z || (overScroller = this.c) == null) {
            return;
        }
        this.a = overScroller.getCurrX();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onOverScrolled(int i2, int i3, boolean z, boolean z2) {
        int iMax;
        OverScroller overScroller = this.c;
        if (overScroller != null && !overScroller.isFinished() && overScroller.getCurrX() != overScroller.getFinalX() && i2 >= (iMax = Math.max(computeHorizontalScrollRange() - getWidth(), 0))) {
            overScroller.abortAnimation();
            i2 = iMax;
        }
        super.onOverScrolled(i2, i3, z, z2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        we7 we7Var = this.b;
        Trace.beginSection(rv.r0("ReactHorizontalScrollView.onScrollChanged"));
        try {
            super.onScrollChanged(i2, i3, i4, i5);
            this.f944i = true;
            if (we7Var.a(i2, i3)) {
                if (this.o) {
                    g(null);
                }
                float f = we7Var.c;
                float f2 = we7Var.d;
                CopyOnWriteArrayList copyOnWriteArrayList = vk8.a;
                vk8.q(this, getScrollX(), getScrollY());
                vk8.c(this, ScrollEventType.SCROLL, f, f2);
                dib dibVar = this.f943h;
                if (dibVar != null) {
                    dibVar.c(null);
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.o) {
            g(null);
        }
        dib dibVar = this.f943h;
        if (dibVar != null) {
            dibVar.c(null);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        if (!this.p || !PointerEvents.canBeTouchTarget(this.E)) {
            return false;
        }
        sk4 sk4Var = this.d;
        sk4Var.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 && this.l) {
            vk8.p(this);
            float f = sk4Var.a;
            float f2 = sk4Var.b;
            vk8.c(this, ScrollEventType.END_DRAG, f, f2);
            if (!d12.c.shouldTriggerResponderTransferOnScrollAndroid()) {
                e94.D(this, motionEvent);
            }
            this.l = false;
            m(Math.round(f), Math.round(f2));
        }
        if (actionMasked == 0 && (runnable = this.n) != null) {
            removeCallbacks(runnable);
            this.n = null;
            getFlingAnimator().cancel();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(int i2, int i3) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.c;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currX = overScroller.getCurrX();
        boolean zComputeScrollOffset = overScroller.computeScrollOffset();
        overScroller.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo((overScroller.getCurrX() - currX) + i2, getScrollY());
            return;
        }
        this.c.fling(i2, getScrollY(), (int) (overScroller.getCurrVelocity() * Math.signum(overScroller.getFinalX() - overScroller.getStartX())), 0, 0, i3, 0, 0);
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean pageScroll(int i2) {
        boolean zPageScroll = super.pageScroll(i2);
        if (this.m && zPageScroll) {
            m(0, 0);
        }
        return zPageScroll;
    }

    public final void q(int i2) {
        int width = getWidth();
        int scrollX = getScrollX();
        int i3 = scrollX / width;
        if (scrollX % width != 0) {
            i3++;
        }
        int i4 = i2 == 17 ? i3 - 1 : i3 + 1;
        if (i4 < 0) {
            i4 = 0;
        }
        b(i4 * width, getScrollY());
        m(0, 0);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        int iL;
        if (view2 != null && !this.m && (iL = l(view2)) != 0) {
            scrollBy(iL, 0);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void scrollTo(int i2, int i3) {
        super.scrollTo(i2, i3);
        vk8.p(this);
        View contentView = getContentView();
        if (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) {
            this.A = i2;
            this.B = i3;
        } else {
            this.A = -1;
            this.B = -1;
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

    public void setDecelerationRate(float f) {
        getReactScrollViewScrollState().f = f;
        OverScroller overScroller = this.c;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f);
        }
    }

    public void setDisableIntervalMomentum(boolean z) {
        this.t = z;
    }

    public void setEndFillColor(int i2) {
        if (i2 != this.s) {
            this.s = i2;
            this.r = new ColorDrawable(this.s);
        }
    }

    public void setFadingEdgeLengthEnd(int i2) {
        this.K = i2;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i2) {
        this.J = i2;
        invalidate();
    }

    @Override // defpackage.ok8
    public void setLastScrollDispatchTime(long j) {
        this.F = j;
    }

    public void setMaintainVisibleContentPosition(@Nullable x46 x46Var) {
        y46 y46Var;
        if (x46Var != null && this.I == null) {
            y46 y46Var2 = new y46(this, true);
            this.I = y46Var2;
            y46Var2.c();
        } else if (x46Var == null && (y46Var = this.I) != null) {
            y46Var.d();
            this.I = null;
        }
        y46 y46Var3 = this.I;
        if (y46Var3 != null) {
            y46Var3.c = x46Var;
        }
    }

    public void setOverflow(@Nullable String str) {
        if (str == null) {
            this.k = Overflow.SCROLL;
        } else {
            Overflow overflowFromString = Overflow.fromString(str);
            if (overflowFromString == null) {
                overflowFromString = d12.c.enablePropsUpdateReconciliationAndroid() ? Overflow.VISIBLE : Overflow.SCROLL;
            }
            this.k = overflowFromString;
        }
        invalidate();
    }

    public void setPagingEnabled(boolean z) {
        this.m = z;
    }

    public void setPointerEvents(PointerEvents pointerEvents) {
        this.E = pointerEvents;
    }

    @Override // defpackage.pk8
    public void setReactScrollViewScrollState(tk8 tk8Var) {
        this.D = tk8Var;
        rj8 rj8Var = d12.c;
        if (rj8Var.enableViewCulling() || rj8Var.useTraitHiddenOnAndroid()) {
            Point point = tk8Var.c;
            scrollTo(point.x, point.y);
        }
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (z && this.j == null) {
            this.j = new Rect();
        }
        this.o = z;
        g(null);
    }

    public void setScrollEnabled(boolean z) {
        this.p = z;
    }

    public void setScrollEventThrottle(int i2) {
        this.G = i2;
    }

    public void setSendMomentumEvents(boolean z) {
        this.q = z;
    }

    public void setSnapInterval(int i2) {
        this.u = i2;
    }

    public void setSnapOffsets(@Nullable List<Integer> list) {
        this.v = list;
    }

    public void setSnapToAlignment(int i2) {
        this.y = i2;
    }

    public void setSnapToEnd(boolean z) {
        this.x = z;
    }

    public void setSnapToStart(boolean z) {
        this.w = z;
    }

    public void setStateWrapper(pv9 pv9Var) {
        this.C = pv9Var;
    }

    public void setScrollPerfTag(@Nullable String str) {
    }
}
