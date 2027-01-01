package com.scwang.smart.refresh.layout;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.Scroller;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.newleaf.app.android.victor.R;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper;
import com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper;
import defpackage.ar8;
import defpackage.br8;
import defpackage.bz6;
import defpackage.cr0;
import defpackage.d7b;
import defpackage.eo9;
import defpackage.f79;
import defpackage.fo9;
import defpackage.fr8;
import defpackage.go9;
import defpackage.ho9;
import defpackage.i5;
import defpackage.il9;
import defpackage.io9;
import defpackage.ja2;
import defpackage.jo9;
import defpackage.ka2;
import defpackage.ko9;
import defpackage.la2;
import defpackage.my5;
import defpackage.ne7;
import defpackage.or9;
import defpackage.r6b;
import defpackage.si5;
import defpackage.ue8;
import defpackage.v57;
import defpackage.ve7;
import defpackage.vn2;
import defpackage.vz;
import defpackage.xy6;
import defpackage.yg2;
import defpackage.yq8;
import defpackage.yy6;
import defpackage.zq8;
import java.util.LinkedList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"RestrictedApi"})
public class SmartRefreshLayout extends ViewGroup implements fr8, bz6 {
    public static final ViewGroup.MarginLayoutParams J0 = new ViewGroup.MarginLayoutParams(-1, -1);
    public final int[] A;
    public RefreshState A0;
    public boolean B;
    public long B0;
    public boolean C;
    public int C0;
    public final boolean D;
    public int D0;
    public final boolean E;
    public boolean E0;
    public final boolean F;
    public boolean F0;
    public final boolean G;
    public MotionEvent G0;
    public final boolean H;
    public Runnable H0;
    public final boolean I;
    public ValueAnimator I0;
    public final boolean J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public boolean O;
    public final boolean P;
    public boolean Q;
    public final boolean R;
    public final boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public ve7 W;
    public final int a;
    public ne7 a0;
    public int b;
    public v57 b0;
    public int c;
    public f79 c0;
    public int d;
    public int d0;
    public final int e;
    public boolean e0;
    public final int f;
    public final int[] f0;
    public final int g;
    public final yy6 g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2449h;
    public final vz h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2450i;
    public int i0;
    public float j;
    public vn2 j0;
    public float k;
    public int k0;
    public float l;
    public vn2 l0;
    public char m;
    public final int m0;
    public boolean n;
    public int n0;
    public boolean o;
    public final float o0;
    public boolean p;
    public final float p0;
    public final int q;
    public float q0;
    public final int r;
    public float r0;
    public final int s;
    public final float s0;
    public final int t;
    public br8 t0;
    public final int u;
    public ar8 u0;
    public final int v;
    public zq8 v0;
    public int w;
    public Paint w0;
    public final Scroller x;
    public final Handler x0;
    public final VelocityTracker y;
    public final si5 y0;
    public final ko9 z;
    public RefreshState z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        vn2 vn2Var = vn2.f;
        this.e = 300;
        this.f = 300;
        this.l = 0.5f;
        this.m = 'n';
        this.q = -1;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.B = true;
        this.C = false;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = false;
        this.I = true;
        this.J = true;
        this.K = false;
        this.L = true;
        this.M = false;
        this.N = true;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.f0 = new int[2];
        yy6 yy6Var = new yy6(this);
        this.g0 = yy6Var;
        this.h0 = new vz(8);
        vn2 vn2Var2 = vn2.c;
        this.j0 = vn2Var2;
        this.l0 = vn2Var2;
        this.o0 = 2.5f;
        this.p0 = 2.5f;
        this.q0 = 1.0f;
        this.r0 = 1.0f;
        this.s0 = 0.16666667f;
        this.y0 = new si5(this, 20);
        RefreshState refreshState = RefreshState.None;
        this.z0 = refreshState;
        this.A0 = refreshState;
        this.B0 = 0L;
        this.C0 = 0;
        this.D0 = 0;
        this.E0 = false;
        this.F0 = false;
        this.G0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.x0 = new Handler(Looper.getMainLooper());
        this.x = new Scroller(context);
        this.y = VelocityTracker.obtain();
        this.g = context.getResources().getDisplayMetrics().heightPixels;
        this.z = new ko9();
        this.a = viewConfiguration.getScaledTouchSlop();
        this.u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.v = viewConfiguration.getScaledMaximumFlingVelocity();
        float f = ko9.a;
        this.k0 = (int) ((60.0f * f) + 0.5f);
        this.i0 = (int) ((100.0f * f) + 0.5f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ue8.a);
        if (!typedArrayObtainStyledAttributes.hasValue(1)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(0)) {
            super.setClipChildren(false);
        }
        this.l = typedArrayObtainStyledAttributes.getFloat(5, this.l);
        this.o0 = typedArrayObtainStyledAttributes.getFloat(32, 2.5f);
        this.p0 = typedArrayObtainStyledAttributes.getFloat(27, 2.5f);
        this.q0 = typedArrayObtainStyledAttributes.getFloat(34, this.q0);
        this.r0 = typedArrayObtainStyledAttributes.getFloat(29, this.r0);
        this.B = typedArrayObtainStyledAttributes.getBoolean(20, this.B);
        this.f = typedArrayObtainStyledAttributes.getInt(36, 300);
        this.C = typedArrayObtainStyledAttributes.getBoolean(13, this.C);
        this.i0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(30, this.i0);
        this.k0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(25, this.k0);
        this.m0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(31, this.m0);
        this.n0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(26, this.n0);
        this.R = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.S = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.F = typedArrayObtainStyledAttributes.getBoolean(12, true);
        this.G = typedArrayObtainStyledAttributes.getBoolean(11, true);
        this.I = typedArrayObtainStyledAttributes.getBoolean(18, true);
        this.L = typedArrayObtainStyledAttributes.getBoolean(6, this.L);
        this.J = typedArrayObtainStyledAttributes.getBoolean(16, true);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.M = z;
        this.N = typedArrayObtainStyledAttributes.getBoolean(21, this.N);
        this.O = typedArrayObtainStyledAttributes.getBoolean(22, this.O);
        this.P = typedArrayObtainStyledAttributes.getBoolean(14, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.H = z2;
        this.H = typedArrayObtainStyledAttributes.getBoolean(10, z2);
        this.D = typedArrayObtainStyledAttributes.getBoolean(8, true);
        this.E = typedArrayObtainStyledAttributes.getBoolean(7, true);
        this.K = typedArrayObtainStyledAttributes.getBoolean(17, this.K);
        this.q = typedArrayObtainStyledAttributes.getResourceId(24, -1);
        this.r = typedArrayObtainStyledAttributes.getResourceId(23, -1);
        this.s = typedArrayObtainStyledAttributes.getResourceId(33, -1);
        this.t = typedArrayObtainStyledAttributes.getResourceId(28, -1);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(15, this.Q);
        this.Q = z3;
        yy6Var.g(z3);
        this.V = this.V || typedArrayObtainStyledAttributes.hasValue(13);
        typedArrayObtainStyledAttributes.hasValue(12);
        typedArrayObtainStyledAttributes.hasValue(11);
        this.j0 = typedArrayObtainStyledAttributes.hasValue(30) ? vn2Var : this.j0;
        this.l0 = typedArrayObtainStyledAttributes.hasValue(25) ? vn2Var : this.l0;
        int color = typedArrayObtainStyledAttributes.getColor(2, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(35, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.A = new int[]{color2, color};
            } else {
                this.A = new int[]{color2};
            }
        } else if (color != 0) {
            this.A = new int[]{0, color};
        }
        if (z && !this.V && !this.C) {
            this.C = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void A(boolean z) {
        this.V = true;
        this.C = z;
    }

    public final void B(boolean z) {
        RefreshState refreshState = this.z0;
        if (refreshState == RefreshState.Refreshing && z) {
            t(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.B0))), 300) << 16, true, Boolean.TRUE);
            return;
        }
        if (refreshState == RefreshState.Loading && z) {
            q(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.B0))), 300) << 16, true, true);
            return;
        }
        if (this.T != z) {
            this.T = z;
            yq8 yq8Var = this.u0;
            if (yq8Var != null) {
                if (!((SimpleComponent) yq8Var).i(z)) {
                    this.U = false;
                    new RuntimeException("Footer:" + this.u0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                    return;
                }
                this.U = true;
                if (this.T && this.H && this.b > 0 && this.u0.getSpinnerStyle() == or9.c && v(this.C) && w(this.B, this.t0)) {
                    this.u0.getView().setTranslationY(this.b);
                }
            }
        }
    }

    public final void C(ne7 ne7Var) {
        this.a0 = ne7Var;
        this.C = this.C || !this.V;
    }

    public final void D(ar8 ar8Var) {
        ar8 ar8Var2;
        ar8 ar8Var3 = this.u0;
        if (ar8Var3 != null) {
            super.removeView(ar8Var3.getView());
        }
        this.u0 = ar8Var;
        this.E0 = false;
        this.D0 = 0;
        this.U = false;
        this.l0 = vn2.c;
        this.C = !this.V || this.C;
        LayoutParams layoutParams = new LayoutParams(-2);
        ViewGroup.LayoutParams layoutParams2 = ar8Var.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        boolean z = this.u0.getSpinnerStyle().a;
        ar8 ar8Var4 = this.u0;
        if (z) {
            super.addView(ar8Var4.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(ar8Var4.getView(), 0, layoutParams);
        }
        int[] iArr = this.A;
        if (iArr == null || (ar8Var2 = this.u0) == null) {
            return;
        }
        ar8Var2.setPrimaryColors(iArr);
    }

    public final void E(br8 br8Var) {
        br8 br8Var2;
        br8 br8Var3 = this.t0;
        if (br8Var3 != null) {
            super.removeView(br8Var3.getView());
        }
        this.t0 = br8Var;
        this.C0 = 0;
        this.j0 = vn2.c;
        LayoutParams layoutParams = new LayoutParams(-2);
        ViewGroup.LayoutParams layoutParams2 = br8Var.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        boolean z = this.t0.getSpinnerStyle().a;
        br8 br8Var4 = this.t0;
        if (z) {
            super.addView(br8Var4.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(br8Var4.getView(), 0, layoutParams);
        }
        int[] iArr = this.A;
        if (iArr == null || (br8Var2 = this.t0) == null) {
            return;
        }
        br8Var2.setPrimaryColors(iArr);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    public final boolean F(float f) {
        RefreshState refreshState;
        if (f == 0.0f) {
            f = this.w;
        }
        if (Build.VERSION.SDK_INT > 27 && this.v0 != null) {
            getScaleY();
            View view = this.v0.a;
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f = -f;
            }
        }
        int i2 = 0;
        if (Math.abs(f) > this.u) {
            int i3 = this.b;
            if (i3 * f < 0.0f) {
                RefreshState refreshState2 = this.z0;
                RefreshState refreshState3 = RefreshState.Refreshing;
                if (refreshState2 == refreshState3 || refreshState2 == RefreshState.Loading || (i3 < 0 && this.T)) {
                    jo9 jo9Var = new jo9(this, f);
                    RefreshState refreshState4 = this.z0;
                    if (refreshState4.isFinishing) {
                        jo9Var = null;
                    } else {
                        if (this.b != 0) {
                            boolean z = refreshState4.isOpening;
                            boolean z2 = this.H;
                            if ((!z && (!this.T || !z2 || !this.U || !v(this.C))) || (((this.z0 == RefreshState.Loading || (this.T && z2 && this.U && v(this.C))) && this.b < (-this.k0)) || (this.z0 == refreshState3 && this.b > this.i0))) {
                                int i4 = this.b;
                                float fPow = jo9Var.b;
                                int i5 = i4;
                                while (true) {
                                    if (i4 * i5 > 0) {
                                        i2++;
                                        fPow = (float) (Math.pow(0.9800000190734863d, (i2 * 10) / 10.0f) * ((double) fPow));
                                        float f2 = 0.01f * fPow;
                                        if (Math.abs(f2) < 1.0f) {
                                            RefreshState refreshState5 = this.z0;
                                            if (!refreshState5.isOpening || ((refreshState5 == (refreshState = RefreshState.Refreshing) && i5 > this.i0) || (refreshState5 != refreshState && i5 < (-this.k0)))) {
                                                jo9Var = null;
                                            }
                                        } else {
                                            i5 = (int) (i5 + f2);
                                        }
                                    }
                                }
                            }
                        }
                        jo9Var.c = AnimationUtils.currentAnimationTimeMillis();
                        this.x0.postDelayed(jo9Var, 10L);
                    }
                    this.H0 = jo9Var;
                    return true;
                }
                if (refreshState2.isReleaseToOpening) {
                    return true;
                }
            }
            boolean z3 = this.J;
            if ((f < 0.0f && ((z3 && (this.C || this.K)) || ((this.z0 == RefreshState.Loading && i3 >= 0) || (this.L && v(this.C))))) || (f > 0.0f && ((z3 && this.B) || this.K || (this.z0 == RefreshState.Refreshing && this.b <= 0)))) {
                this.F0 = false;
                Scroller scroller = this.x;
                scroller.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, Integer.MAX_VALUE);
                scroller.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void computeScroll() {
        RefreshState refreshState;
        Scroller scroller = this.x;
        scroller.getCurrY();
        if (scroller.computeScrollOffset()) {
            int finalY = scroller.getFinalY();
            if ((finalY >= 0 || !((this.B || this.K) && this.v0.b())) && (finalY <= 0 || !((this.C || this.K) && this.v0.a()))) {
                this.F0 = true;
                invalidate();
                return;
            }
            if (this.F0) {
                float currVelocity = finalY > 0 ? -scroller.getCurrVelocity() : scroller.getCurrVelocity();
                if (this.I0 == null) {
                    if (currVelocity > 0.0f && ((refreshState = this.z0) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
                        this.H0 = new io9(this, currVelocity, this.i0);
                    } else if (currVelocity < 0.0f && (this.z0 == RefreshState.Loading || ((this.H && this.T && this.U && v(this.C)) || (this.L && !this.T && v(this.C) && this.z0 != RefreshState.Refreshing)))) {
                        this.H0 = new io9(this, currVelocity, -this.k0);
                    } else if (this.b == 0 && this.J) {
                        this.H0 = new io9(this, currVelocity, 0);
                    }
                }
            }
            scroller.forceFinished(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0143  */
    /* JADX WARN: Code duplicated, block: B:115:0x0165  */
    /* JADX WARN: Code duplicated, block: B:117:0x0169  */
    /* JADX WARN: Code duplicated, block: B:132:0x018f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0197  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b8  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        RefreshState refreshState;
        char c;
        int i2;
        RefreshState refreshState2;
        ViewParent parent;
        yq8 yq8Var;
        yq8 yq8Var2;
        int actionMasked = motionEvent.getActionMasked();
        int i3 = 0;
        boolean z = actionMasked == 6;
        int actionIndex = z ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float x = 0.0f;
        float y = 0.0f;
        for (int i4 = 0; i4 < pointerCount; i4++) {
            if (actionIndex != i4) {
                x += motionEvent.getX(i4);
                y += motionEvent.getY(i4);
            }
        }
        if (z) {
            pointerCount--;
        }
        float f = pointerCount;
        float f2 = x / f;
        float f3 = y / f;
        if ((actionMasked == 6 || actionMasked == 5) && this.n) {
            this.f2450i = (f3 - this.k) + this.f2450i;
        }
        this.j = f2;
        this.k = f3;
        if (this.e0) {
            int i5 = this.d0;
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked == 2 && i5 == this.d0) {
                int i6 = (int) this.j;
                int width = getWidth();
                float f4 = this.j / (width != 0 ? width : 1);
                if (v(this.B) && this.b > 0 && (yq8Var2 = this.t0) != null && ((SimpleComponent) yq8Var2).a()) {
                    ((SimpleComponent) this.t0).c(f4, i6, width);
                    return zDispatchTouchEvent;
                }
                if (v(this.C) && this.b < 0 && (yq8Var = this.u0) != null && ((SimpleComponent) yq8Var).a()) {
                    ((SimpleComponent) this.u0).c(f4, i6, width);
                }
            }
            return zDispatchTouchEvent;
        }
        if (!isEnabled() || (!this.B && !this.C && !this.K)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!u(actionMasked)) {
            RefreshState refreshState3 = this.z0;
            if (!refreshState3.isFinishing && ((refreshState3 != (refreshState = RefreshState.Loading) || !this.S) && (refreshState3 != RefreshState.Refreshing || !this.R))) {
                VelocityTracker velocityTracker = this.y;
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            float f5 = f2 - this.f2449h;
                            float f6 = f3 - this.f2450i;
                            velocityTracker.addMovement(motionEvent);
                            boolean z2 = this.n;
                            si5 si5Var = this.y0;
                            int i7 = this.a;
                            if (!z2 && !this.p && (c = this.m) != 'h' && this.v0 != null) {
                                if (c != 'v') {
                                    float f7 = i7;
                                    if (Math.abs(f6) >= f7 && Math.abs(f5) < Math.abs(f6)) {
                                        this.m = 'v';
                                        if (f6 <= 0.0f && (this.b < 0 || ((this.K || this.B) && this.v0.b()))) {
                                            this.n = true;
                                            this.f2450i = f3 - i7;
                                        } else if (f6 < 0.0f && (this.b > 0 || ((this.K || this.C) && ((this.z0 == refreshState && this.E0) || this.v0.a())))) {
                                            this.n = true;
                                            this.f2450i = i7 + f3;
                                        }
                                        if (this.n) {
                                            f6 = f3 - this.f2450i;
                                            if (this.o) {
                                                motionEvent.setAction(3);
                                                super.dispatchTouchEvent(motionEvent);
                                            }
                                            i2 = this.b;
                                            if (i2 <= 0 || (i2 == 0 && f6 > 0.0f)) {
                                                refreshState2 = RefreshState.PullDownToRefresh;
                                            } else {
                                                refreshState2 = RefreshState.PullUpToLoad;
                                            }
                                            si5Var.F(refreshState2);
                                            parent = getParent();
                                            if (parent instanceof ViewGroup) {
                                                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                            }
                                        }
                                    } else if (Math.abs(f5) >= f7 && Math.abs(f5) > Math.abs(f6) && this.m != 'v') {
                                        this.m = 'h';
                                    }
                                } else {
                                    this.m = 'v';
                                    if (f6 <= 0.0f) {
                                        if (f6 < 0.0f) {
                                            this.n = true;
                                            this.f2450i = i7 + f3;
                                        }
                                    } else if (f6 < 0.0f) {
                                        this.n = true;
                                        this.f2450i = i7 + f3;
                                    }
                                    if (this.n) {
                                        f6 = f3 - this.f2450i;
                                        if (this.o) {
                                            motionEvent.setAction(3);
                                            super.dispatchTouchEvent(motionEvent);
                                        }
                                        i2 = this.b;
                                        if (i2 <= 0) {
                                            refreshState2 = RefreshState.PullDownToRefresh;
                                        } else {
                                            refreshState2 = RefreshState.PullDownToRefresh;
                                        }
                                        si5Var.F(refreshState2);
                                        parent = getParent();
                                        if (parent instanceof ViewGroup) {
                                            ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                        }
                                    }
                                }
                            }
                            if (this.n) {
                                int i8 = ((int) f6) + this.d;
                                RefreshState refreshState4 = this.A0;
                                if ((refreshState4.isHeader && (i8 < 0 || this.c < 0)) || (refreshState4.isFooter && (i8 > 0 || this.c > 0))) {
                                    this.c = i8;
                                    long eventTime = motionEvent.getEventTime();
                                    if (this.G0 == null) {
                                        MotionEvent motionEventObtain = MotionEvent.obtain(eventTime, eventTime, 0, this.f2449h + f5, this.f2450i, 0);
                                        this.G0 = motionEventObtain;
                                        super.dispatchTouchEvent(motionEventObtain);
                                    }
                                    MotionEvent motionEventObtain2 = MotionEvent.obtain(eventTime, eventTime, 2, this.f2449h + f5, this.f2450i + i8, 0);
                                    super.dispatchTouchEvent(motionEventObtain2);
                                    if (this.E0 && f6 > i7 && this.b < 0) {
                                        this.E0 = false;
                                    }
                                    if (i8 > 0 && ((this.K || this.B) && this.v0.b())) {
                                        this.k = f3;
                                        this.f2450i = f3;
                                        this.d = 0;
                                        si5Var.F(RefreshState.PullDownToRefresh);
                                    } else if (i8 >= 0 || !((this.K || this.C) && this.v0.a())) {
                                        i3 = i8;
                                    } else {
                                        this.k = f3;
                                        this.f2450i = f3;
                                        this.d = 0;
                                        si5Var.F(RefreshState.PullUpToLoad);
                                    }
                                    RefreshState refreshState5 = this.A0;
                                    if ((!refreshState5.isHeader || i3 >= 0) && (!refreshState5.isFooter || i3 <= 0)) {
                                        if (this.G0 != null) {
                                            this.G0 = null;
                                            motionEventObtain2.setAction(3);
                                            super.dispatchTouchEvent(motionEventObtain2);
                                        }
                                        motionEventObtain2.recycle();
                                        i8 = i3;
                                    } else if (this.b != 0) {
                                        x(0.0f);
                                        return true;
                                    }
                                }
                                x(i8);
                                return true;
                            }
                            if (this.E0 && f6 > i7 && this.b < 0) {
                                this.E0 = false;
                            }
                        } else if (actionMasked == 3) {
                        }
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    velocityTracker.addMovement(motionEvent);
                    velocityTracker.computeCurrentVelocity(1000, this.v);
                    this.w = (int) velocityTracker.getYVelocity();
                    F(0.0f);
                    velocityTracker.clear();
                    this.m = 'n';
                    MotionEvent motionEvent2 = this.G0;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                        this.G0 = null;
                        long eventTime2 = motionEvent.getEventTime();
                        MotionEvent motionEventObtain3 = MotionEvent.obtain(eventTime2, eventTime2, actionMasked, this.f2449h, f3, 0);
                        super.dispatchTouchEvent(motionEventObtain3);
                        motionEventObtain3.recycle();
                    }
                    z();
                    if (this.n) {
                        this.n = false;
                        return true;
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                this.w = 0;
                velocityTracker.addMovement(motionEvent);
                this.x.forceFinished(true);
                this.f2449h = f2;
                this.f2450i = f3;
                this.c = 0;
                this.d = this.b;
                this.n = false;
                this.p = false;
                this.o = super.dispatchTouchEvent(motionEvent);
                if (this.z0 == RefreshState.TwoLevel) {
                    if (this.f2450i < (1.0f - this.s0) * getMeasuredHeight()) {
                        this.m = 'h';
                        return this.o;
                    }
                }
                zq8 zq8Var = this.v0;
                if (zq8Var != null) {
                    PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
                    pointF.offset(-zq8Var.a.getLeft(), -zq8Var.a.getTop());
                    View view = zq8Var.c;
                    View view2 = zq8Var.a;
                    if (view != view2) {
                        zq8Var.c = zq8.c(view2, pointF, view);
                    }
                    View view3 = zq8Var.c;
                    View view4 = zq8Var.a;
                    il9 il9Var = zq8Var.f4759i;
                    if (view3 == view4) {
                        il9Var.a = null;
                        return true;
                    }
                    il9Var.a = pointF;
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        zq8 zq8Var = this.v0;
        View view2 = zq8Var != null ? zq8Var.a : null;
        br8 br8Var = this.t0;
        or9 or9Var = or9.d;
        or9 or9Var2 = or9.c;
        boolean z = this.I;
        if (br8Var != null && br8Var.getView() == view) {
            if (!v(this.B)) {
                return true;
            }
            if (!z && isInEditMode()) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getPaddingTop() + view2.getTop() + this.b, view.getTop());
                int i2 = this.C0;
                if (i2 != 0 && (paint2 = this.w0) != null) {
                    paint2.setColor(i2);
                    if (this.t0.getSpinnerStyle().b) {
                        iMax = view.getBottom();
                    } else if (this.t0.getSpinnerStyle() == or9Var2) {
                        iMax = view.getBottom() + this.b;
                    }
                    int i3 = iMax;
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), i3, this.w0);
                    iMax = i3;
                }
                if ((this.D && this.t0.getSpinnerStyle() == or9Var) || this.t0.getSpinnerStyle().b) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        ar8 ar8Var = this.u0;
        if (ar8Var != null && ar8Var.getView() == view) {
            if (!v(this.C)) {
                return true;
            }
            if (!z && isInEditMode()) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.b, view.getBottom());
                int i4 = this.D0;
                if (i4 != 0 && (paint = this.w0) != null) {
                    paint.setColor(i4);
                    if (this.u0.getSpinnerStyle().b) {
                        iMin = view.getTop();
                    } else if (this.u0.getSpinnerStyle() == or9Var2) {
                        iMin = view.getTop() + this.b;
                    }
                    int i5 = iMin;
                    canvas.drawRect(0.0f, i5, getWidth(), view.getBottom(), this.w0);
                    iMin = i5;
                }
                if ((this.E && this.u0.getSpinnerStyle() == or9Var) || this.u0.getSpinnerStyle().b) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.h0.c();
    }

    @Nullable
    public ar8 getRefreshFooter() {
        ar8 ar8Var = this.u0;
        if (ar8Var != null) {
            return ar8Var;
        }
        return null;
    }

    @Nullable
    public br8 getRefreshHeader() {
        br8 br8Var = this.t0;
        if (br8Var != null) {
            return br8Var;
        }
        return null;
    }

    @NonNull
    public RefreshState getState() {
        return this.z0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        if (this.Q) {
            return this.K || this.B || this.C;
        }
        return false;
    }

    public final ValueAnimator m(int i2, int i3, ko9 ko9Var, int i4) {
        if (this.b == i2) {
            return null;
        }
        ValueAnimator valueAnimator = this.I0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.I0.cancel();
            this.I0 = null;
        }
        this.H0 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.b, i2);
        this.I0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i4);
        this.I0.setInterpolator(ko9Var);
        this.I0.addListener(new i5(this, 16));
        this.I0.addUpdateListener(new cr0(this, 5));
        this.I0.setStartDelay(i3);
        this.I0.start();
        return this.I0;
    }

    public final void n() {
        if (this.z0 == RefreshState.None && v(this.B)) {
            fo9 fo9Var = new fo9(this, 1);
            setViceState(RefreshState.Refreshing);
            fo9Var.run();
        }
    }

    public final void o() {
        RefreshState refreshState;
        RefreshState refreshState2 = this.z0;
        RefreshState refreshState3 = RefreshState.None;
        if (refreshState2 == refreshState3 && ((refreshState = this.A0) == RefreshState.Refreshing || refreshState == RefreshState.Loading)) {
            this.A0 = refreshState3;
        }
        if (refreshState2 == RefreshState.Refreshing) {
            s();
            return;
        }
        if (refreshState2 == RefreshState.Loading) {
            r(true);
            return;
        }
        if (this.y0.t(0) == null) {
            y(refreshState3);
        } else if (this.z0.isHeader) {
            y(RefreshState.PullDownCanceled);
        } else {
            y(RefreshState.PullUpCanceled);
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x020a  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        si5 si5Var;
        ar8 ar8Var;
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            if (this.u0 != null) {
                this.C = this.C || !this.V;
            }
            if (this.v0 == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    br8 br8Var = this.t0;
                    if ((br8Var == null || childAt != br8Var.getView()) && ((ar8Var = this.u0) == null || childAt != ar8Var.getView())) {
                        this.v0 = new zq8(childAt);
                    }
                }
            }
            if (this.v0 == null) {
                int i3 = (int) ((ko9.a * 20.0f) + 0.5f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R.string.srl_content_empty);
                super.addView(textView, 0, new LayoutParams(-1));
                this.v0 = new zq8(textView);
                textView.setPadding(i3, i3, i3, i3);
            }
            View viewFindViewById = findViewById(this.q);
            View viewFindViewById2 = findViewById(this.r);
            zq8 zq8Var = this.v0;
            f79 f79Var = this.c0;
            if (f79Var instanceof il9) {
                zq8Var.f4759i = (il9) f79Var;
            } else {
                zq8Var.f4759i.b = f79Var;
            }
            zq8Var.f4759i.c = this.P;
            View view = zq8Var.a;
            boolean zIsInEditMode = view.isInEditMode();
            View view2 = null;
            while (true) {
                si5Var = this.y0;
                if (view2 != null && (!(view2 instanceof bz6) || (view2 instanceof xy6))) {
                    break;
                }
                boolean z = view2 == null;
                LinkedList linkedList = new LinkedList();
                linkedList.add(view);
                View view3 = null;
                while (linkedList.size() > 0 && view3 == null) {
                    View view4 = (View) linkedList.poll();
                    if (view4 != null) {
                        if ((z || view4 != view) && ko9.c(view4)) {
                            view3 = view4;
                        } else if (view4 instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view4;
                            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                                linkedList.add(viewGroup.getChildAt(i4));
                            }
                        }
                    }
                }
                if (view3 == null) {
                    view3 = view;
                }
                if (view3 == view2) {
                    break;
                }
                if (!zIsInEditMode) {
                    try {
                        if (view3 instanceof CoordinatorLayout) {
                            ((SmartRefreshLayout) si5Var.b).setNestedScrollingEnabled(false);
                            ViewGroup viewGroup2 = (ViewGroup) view3;
                            for (int childCount2 = viewGroup2.getChildCount() - 1; childCount2 >= 0; childCount2--) {
                                try {
                                    View childAt2 = viewGroup2.getChildAt(childCount2);
                                    if (childAt2 instanceof AppBarLayout) {
                                        ((AppBarLayout) childAt2).a(new yg2(zq8Var));
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    th.printStackTrace();
                                    view = view3;
                                    view2 = view;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                view = view3;
                view2 = view;
            }
            if (view2 != null) {
                zq8Var.c = view2;
            }
            if (viewFindViewById != null || viewFindViewById2 != null) {
                zq8Var.d = viewFindViewById;
                zq8Var.e = viewFindViewById2;
                FrameLayout frameLayout = new FrameLayout(zq8Var.a.getContext());
                int iIndexOfChild = ((SmartRefreshLayout) si5Var.b).getLayout().indexOfChild(zq8Var.a);
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) si5Var.b;
                smartRefreshLayout.getLayout().removeView(zq8Var.a);
                frameLayout.addView(zq8Var.a, 0, new ViewGroup.LayoutParams(-1, -1));
                smartRefreshLayout.getLayout().addView(frameLayout, iIndexOfChild, zq8Var.a.getLayoutParams());
                zq8Var.a = frameLayout;
                if (viewFindViewById != null) {
                    viewFindViewById.setTag(R.id.srl_tag, "fixed-top");
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    ViewGroup viewGroup3 = (ViewGroup) viewFindViewById.getParent();
                    int iIndexOfChild2 = viewGroup3.indexOfChild(viewFindViewById);
                    viewGroup3.removeView(viewFindViewById);
                    layoutParams.height = ko9.e(viewFindViewById);
                    viewGroup3.addView(new Space(zq8Var.a.getContext()), iIndexOfChild2, layoutParams);
                    frameLayout.addView(viewFindViewById, 1, layoutParams);
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setTag(R.id.srl_tag, "fixed-bottom");
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
                    ViewGroup viewGroup4 = (ViewGroup) viewFindViewById2.getParent();
                    int iIndexOfChild3 = viewGroup4.indexOfChild(viewFindViewById2);
                    viewGroup4.removeView(viewFindViewById2);
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
                    layoutParams2.height = ko9.e(viewFindViewById2);
                    viewGroup4.addView(new Space(zq8Var.a.getContext()), iIndexOfChild3, layoutParams2);
                    layoutParams3.gravity = 80;
                    frameLayout.addView(viewFindViewById2, 1, layoutParams3);
                }
            }
            if (this.b != 0) {
                y(RefreshState.None);
                zq8 zq8Var2 = this.v0;
                this.b = 0;
                zq8Var2.d(0, this.s, this.t);
            }
        }
        int[] iArr = this.A;
        if (iArr != null) {
            br8 br8Var2 = this.t0;
            if (br8Var2 != null) {
                br8Var2.setPrimaryColors(iArr);
            }
            ar8 ar8Var2 = this.u0;
            if (ar8Var2 != null) {
                ar8Var2.setPrimaryColors(iArr);
            }
        }
        zq8 zq8Var3 = this.v0;
        if (zq8Var3 != null) {
            super.bringChildToFront(zq8Var3.a);
        }
        br8 br8Var3 = this.t0;
        if (br8Var3 != null && br8Var3.getSpinnerStyle().a) {
            super.bringChildToFront(this.t0.getView());
        }
        ar8 ar8Var3 = this.u0;
        if (ar8Var3 == null || !ar8Var3.getSpinnerStyle().a) {
            return;
        }
        super.bringChildToFront(this.u0.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V = true;
        this.H0 = null;
        ValueAnimator valueAnimator = this.I0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.I0.removeAllUpdateListeners();
            this.I0.setDuration(0L);
            this.I0.cancel();
            this.I0 = null;
        }
        br8 br8Var = this.t0;
        if (br8Var != null && this.z0 == RefreshState.Refreshing) {
            br8Var.h(this, false);
        }
        ar8 ar8Var = this.u0;
        if (ar8Var != null && this.z0 == RefreshState.Loading) {
            ar8Var.h(this, false);
        }
        if (this.b != 0) {
            this.y0.v(0, true);
        }
        RefreshState refreshState = this.z0;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2) {
            y(refreshState2);
        }
        Handler handler = this.x0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.E0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onFinishInflate() {
        int i2;
        int i3;
        super.onFinishInflate();
        int childCount = super.getChildCount();
        if (childCount > 3) {
            my5.h("最多只支持3个子View，Most only support three sub view");
            return;
        }
        int i4 = -1;
        int i5 = 0;
        char c = 0;
        while (true) {
            if (i5 >= childCount) {
                break;
            }
            View childAt = super.getChildAt(i5);
            if (ko9.c(childAt) && (c < 2 || i5 == 1)) {
                i4 = i5;
                c = 2;
            } else if (!(childAt instanceof yq8) && c < 1) {
                c = i5 > 0 ? (char) 1 : (char) 0;
                i4 = i5;
            }
            i5++;
        }
        if (i4 >= 0) {
            this.v0 = new zq8(super.getChildAt(i4));
            if (i4 == 1) {
                i3 = childCount != 3 ? -1 : 2;
                i2 = 0;
            } else if (childCount == 2) {
                i2 = -1;
                i3 = 1;
            } else {
                i2 = -1;
                i3 = -1;
            }
        } else {
            i2 = -1;
            i3 = -1;
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt2 = super.getChildAt(i6);
            if (i6 == i2 || (i6 != i3 && i2 == -1 && this.t0 == null && (childAt2 instanceof br8))) {
                this.t0 = childAt2 instanceof br8 ? (br8) childAt2 : new RefreshHeaderWrapper(childAt2);
            } else if (i6 == i3 || (i3 == -1 && (childAt2 instanceof ar8))) {
                this.C = this.C || !this.V;
                this.u0 = childAt2 instanceof ar8 ? (ar8) childAt2 : new RefreshFooterWrapper(childAt2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int iMax;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = super.getChildAt(i6);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R.id.srl_tag))) {
                zq8 zq8Var = this.v0;
                ViewGroup.MarginLayoutParams marginLayoutParams = J0;
                boolean z2 = this.I;
                if (zq8Var != null && zq8Var.a == childAt) {
                    boolean z3 = isInEditMode() && z2 && v(this.B) && this.t0 != null;
                    View view = this.v0.a;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : marginLayoutParams;
                    int i7 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams2.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i7;
                    int measuredHeight = view.getMeasuredHeight() + i8;
                    if (z3 && w(this.F, this.t0)) {
                        int i9 = this.i0;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    view.layout(i7, i8, measuredWidth, measuredHeight);
                }
                br8 br8Var = this.t0;
                or9 or9Var = or9.c;
                if (br8Var != null && br8Var.getView() == childAt) {
                    boolean z4 = isInEditMode() && z2 && v(this.B);
                    View view2 = this.t0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : marginLayoutParams;
                    int i10 = marginLayoutParams3.leftMargin;
                    int i11 = marginLayoutParams3.topMargin + this.m0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i10;
                    int measuredHeight2 = view2.getMeasuredHeight() + i11;
                    if (!z4 && this.t0.getSpinnerStyle() == or9Var) {
                        int i12 = this.i0;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view2.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                ar8 ar8Var = this.u0;
                if (ar8Var != null && ar8Var.getView() == childAt) {
                    boolean z5 = isInEditMode() && z2 && v(this.C);
                    View view3 = this.u0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    }
                    or9 spinnerStyle = this.u0.getSpinnerStyle();
                    int i13 = marginLayoutParams.leftMargin;
                    int measuredHeight3 = (getMeasuredHeight() + marginLayoutParams.topMargin) - this.n0;
                    if (this.T && this.U && this.H && this.v0 != null && this.u0.getSpinnerStyle() == or9Var && v(this.C)) {
                        View view4 = this.v0.a;
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0) + view4.getMeasuredHeight();
                    }
                    if (spinnerStyle == or9.f) {
                        measuredHeight3 = marginLayoutParams.topMargin - this.n0;
                    } else {
                        if (z5 || spinnerStyle == or9.e || spinnerStyle == or9.d) {
                            iMax = this.k0;
                        } else if (spinnerStyle.b && this.b < 0) {
                            iMax = Math.max(v(this.C) ? -this.b : 0, 0);
                        }
                        measuredHeight3 -= iMax;
                    }
                    view3.layout(i13, measuredHeight3, view3.getMeasuredWidth() + i13, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0206  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        vn2[] vn2VarArr;
        boolean z;
        int i4;
        int i5;
        int i6;
        View view;
        int iMax;
        int i7;
        int iMax2;
        int i8;
        int i9;
        vn2[] vn2VarArr2 = vn2.f4396h;
        vn2 vn2Var = vn2.d;
        vn2 vn2Var2 = vn2.e;
        boolean z2 = isInEditMode() && this.I;
        int childCount = super.getChildCount();
        int i10 = 0;
        int measuredHeight = 0;
        while (i10 < childCount) {
            View childAt = super.getChildAt(i10);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(R.id.srl_tag))) {
                vn2VarArr = vn2VarArr2;
                z = z2;
                i4 = childCount;
                i5 = i10;
            } else {
                br8 br8Var = this.t0;
                si5 si5Var = this.y0;
                ViewGroup.MarginLayoutParams marginLayoutParams = J0;
                or9 or9Var = or9.f;
                if (br8Var == null || br8Var.getView() != childAt) {
                    vn2VarArr = vn2VarArr2;
                    z = z2;
                    i4 = childCount;
                    i5 = i10;
                } else {
                    View view2 = this.t0.getView();
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : marginLayoutParams;
                    vn2VarArr = vn2VarArr2;
                    z = z2;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams.width);
                    int i11 = this.i0;
                    vn2 vn2Var3 = this.j0;
                    i4 = childCount;
                    i5 = i10;
                    if (vn2Var3.b >= 6) {
                        iMax2 = i11;
                    } else {
                        int i12 = layoutParams.height;
                        if (i12 > 0) {
                            iMax2 = i12 + marginLayoutParams2.bottomMargin + marginLayoutParams2.topMargin;
                            if (vn2Var3.a(vn2Var2)) {
                                this.i0 = layoutParams.height + marginLayoutParams2.bottomMargin + marginLayoutParams2.topMargin;
                                this.j0 = vn2Var2;
                            }
                        } else if (i12 != -2 || (this.t0.getSpinnerStyle() == or9Var && this.j0.a)) {
                            iMax2 = i11;
                        } else {
                            int iMax3 = Math.max((View.MeasureSpec.getSize(i3) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(iMax3, Integer.MIN_VALUE));
                            int measuredHeight2 = view2.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != iMax3 && this.j0.a(vn2Var)) {
                                    this.i0 = measuredHeight2 + marginLayoutParams2.bottomMargin + marginLayoutParams2.topMargin;
                                    this.j0 = vn2Var;
                                }
                                iMax2 = -1;
                            } else {
                                iMax2 = i11;
                            }
                        }
                    }
                    if (this.t0.getSpinnerStyle() == or9Var) {
                        iMax2 = View.MeasureSpec.getSize(i3);
                        i9 = -1;
                        i8 = 0;
                    } else {
                        if (!this.t0.getSpinnerStyle().b || z) {
                            i8 = 0;
                        } else {
                            i8 = 0;
                            iMax2 = Math.max(0, v(this.B) ? this.b : 0);
                        }
                        i9 = -1;
                    }
                    if (iMax2 != i9) {
                        view2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((iMax2 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i8), 1073741824));
                    }
                    vn2 vn2Var4 = this.j0;
                    boolean z3 = vn2Var4.a;
                    if (!z3) {
                        if (!z3) {
                            vn2Var4 = vn2VarArr[vn2Var4.b + 1];
                        }
                        this.j0 = vn2Var4;
                        br8 br8Var2 = this.t0;
                        int i13 = this.i0;
                        br8Var2.e(si5Var, i13, (int) (this.o0 * i13));
                    }
                    if (z && v(this.B)) {
                        measuredHeight += view2.getMeasuredHeight();
                    }
                }
                ar8 ar8Var = this.u0;
                if (ar8Var == null || ar8Var.getView() != childAt) {
                    i6 = 0;
                } else {
                    View view3 = this.u0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : marginLayoutParams;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams2.width);
                    int i14 = this.k0;
                    vn2 vn2Var5 = this.l0;
                    if (vn2Var5.b >= 6) {
                        iMax = i14;
                    } else {
                        int i15 = layoutParams2.height;
                        if (i15 > 0) {
                            int i16 = i15 + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                            if (vn2Var5.a(vn2Var2)) {
                                this.k0 = layoutParams2.height + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                                this.l0 = vn2Var2;
                            }
                            iMax = i16;
                        } else if (i15 != -2 || (this.u0.getSpinnerStyle() == or9Var && this.l0.a)) {
                            iMax = i14;
                        } else {
                            int iMax4 = Math.max((View.MeasureSpec.getSize(i3) - marginLayoutParams3.bottomMargin) - marginLayoutParams3.topMargin, 0);
                            view3.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(iMax4, Integer.MIN_VALUE));
                            int measuredHeight3 = view3.getMeasuredHeight();
                            if (measuredHeight3 > 0) {
                                if (measuredHeight3 != iMax4 && this.l0.a(vn2Var)) {
                                    this.k0 = measuredHeight3 + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                                    this.l0 = vn2Var;
                                }
                                iMax = -1;
                            } else {
                                iMax = i14;
                            }
                        }
                    }
                    if (this.u0.getSpinnerStyle() == or9Var) {
                        iMax = View.MeasureSpec.getSize(i3);
                        i7 = -1;
                        i6 = 0;
                    } else {
                        if (!this.u0.getSpinnerStyle().b || z) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            iMax = Math.max(0, v(this.C) ? -this.b : 0);
                        }
                        i7 = -1;
                    }
                    if (iMax != i7) {
                        view3.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((iMax - marginLayoutParams3.bottomMargin) - marginLayoutParams3.topMargin, i6), 1073741824));
                    }
                    vn2 vn2Var6 = this.l0;
                    boolean z4 = vn2Var6.a;
                    if (!z4) {
                        if (!z4) {
                            vn2Var6 = vn2VarArr[vn2Var6.b + 1];
                        }
                        this.l0 = vn2Var6;
                        ar8 ar8Var2 = this.u0;
                        int i17 = this.k0;
                        ar8Var2.e(si5Var, i17, (int) (this.p0 * i17));
                    }
                    if (z && v(this.C)) {
                        measuredHeight = view3.getMeasuredHeight() + measuredHeight;
                    }
                }
                zq8 zq8Var = this.v0;
                if (zq8Var != null && (view = zq8Var.a) == childAt) {
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = marginLayoutParams;
                    view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams4.topMargin + marginLayoutParams4.bottomMargin + ((!z || ((this.t0 == null || !v(this.B) || !w(this.F, this.t0)) ? i6 : 1) == 0) ? i6 : this.i0) + ((!z || ((this.u0 == null || !v(this.C) || !w(this.G, this.u0)) ? i6 : 1) == 0) ? i6 : this.k0), layoutParams3.height));
                    measuredHeight += view.getMeasuredHeight();
                }
            }
            i10 = i5 + 1;
            vn2VarArr2 = vn2VarArr;
            z2 = z;
            childCount = i4;
        }
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i2), View.resolveSize(measuredHeight, i3));
        this.j = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.g0.a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return (this.E0 && f2 > 0.0f) || F(-f2) || this.g0.b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        int i4 = this.d0;
        int i5 = 0;
        if (i3 * i4 > 0) {
            int iAbs = Math.abs(i3);
            int iAbs2 = Math.abs(this.d0);
            int i6 = this.d0;
            if (iAbs > iAbs2) {
                this.d0 = 0;
                i5 = i6;
            } else {
                this.d0 = i6 - i3;
                i5 = i3;
            }
            x(this.d0);
        } else if (i3 > 0 && this.E0) {
            int i7 = i4 - i3;
            this.d0 = i7;
            x(i7);
            i5 = i3;
        }
        this.g0.c(i2, i3 - i5, iArr, null, 0);
        iArr[1] = iArr[1] + i5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        f79 f79Var;
        ViewParent parent;
        f79 f79Var2;
        boolean zD = this.g0.d(i2, i3, i4, i5, this.f0, 0, null);
        int i6 = i5 + this.f0[1];
        if ((i6 < 0 && ((this.B || this.K) && (this.d0 != 0 || (f79Var2 = this.c0) == null || f79Var2.D(this.v0.a)))) || (i6 > 0 && ((this.C || this.K) && (this.d0 != 0 || (f79Var = this.c0) == null || f79Var.p(this.v0.a))))) {
            RefreshState refreshState = this.A0;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.y0.F(i6 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!zD && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i7 = this.d0 - i6;
            this.d0 = i7;
            x(i7);
        }
        if (!this.E0 || i3 >= 0) {
            return;
        }
        this.E0 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        this.h0.b = i2;
        this.g0.h(i2 & 2, 0);
        this.d0 = this.b;
        this.e0 = true;
        u(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        if (isEnabled() && isNestedScrollingEnabled() && (i2 & 2) != 0) {
            return this.K || this.B || this.C;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.h0.b = 0;
        this.e0 = false;
        this.d0 = 0;
        z();
        this.g0.i(0);
    }

    public final SmartRefreshLayout p(int i2) {
        q(i2, true, false);
        return this;
    }

    public final void q(int i2, boolean z, boolean z2) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        ho9 ho9Var = new ho9(this, i3, z2, z);
        if (i4 > 0) {
            this.x0.postDelayed(ho9Var, i4);
        } else {
            ho9Var.run();
        }
    }

    public final void r(boolean z) {
        q(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.B0))), 300) << 16 : 0, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        View view = this.v0.c;
        WeakHashMap weakHashMap = d7b.a;
        if (r6b.p(view)) {
            this.p = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    public final SmartRefreshLayout s() {
        t(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.B0))), 300) << 16, true, Boolean.FALSE);
        return this;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.Q = z;
        this.g0.g(z);
    }

    public void setStateDirectLoading(boolean z) {
        RefreshState refreshState = this.z0;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.B0 = System.currentTimeMillis();
            this.E0 = true;
            y(refreshState2);
            ne7 ne7Var = this.a0;
            if (ne7Var != null) {
                if (z) {
                    ne7Var.o(this);
                }
            } else if (this.b0 == null) {
                p(2000);
            }
            ar8 ar8Var = this.u0;
            if (ar8Var != null) {
                int i2 = this.k0;
                ar8Var.g(this, i2, (int) (this.p0 * i2));
            }
            v57 v57Var = this.b0;
            if (v57Var == null || this.u0 == null) {
                return;
            }
            if (z) {
                v57Var.getClass();
            }
            this.b0.getClass();
        }
    }

    public void setStateLoading(boolean z) {
        eo9 eo9Var = new eo9(this, z, 0);
        y(RefreshState.LoadReleased);
        ValueAnimator valueAnimatorT = this.y0.t(-this.k0);
        if (valueAnimatorT != null) {
            valueAnimatorT.addListener(eo9Var);
        }
        yq8 yq8Var = this.u0;
        if (yq8Var != null) {
            int i2 = this.k0;
            ((SimpleComponent) yq8Var).f(this, i2, (int) (this.p0 * i2));
        }
        v57 v57Var = this.b0;
        if (v57Var != null && this.u0 != null) {
            v57Var.getClass();
        }
        if (valueAnimatorT == null) {
            eo9Var.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        eo9 eo9Var = new eo9(this, z, 1);
        y(RefreshState.RefreshReleased);
        ValueAnimator valueAnimatorT = this.y0.t(this.i0);
        if (valueAnimatorT != null) {
            valueAnimatorT.addListener(eo9Var);
        }
        yq8 yq8Var = this.t0;
        if (yq8Var != null) {
            int i2 = this.i0;
            ((SimpleComponent) yq8Var).f(this, i2, (int) (this.o0 * i2));
        }
        v57 v57Var = this.b0;
        if (v57Var != null && this.t0 != null) {
            v57Var.getClass();
        }
        if (valueAnimatorT == null) {
            eo9Var.onAnimationEnd(null);
        }
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.z0;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            y(RefreshState.None);
        }
        if (this.A0 != refreshState) {
            this.A0 = refreshState;
        }
    }

    public final void t(int i2, boolean z, Boolean bool) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        go9 go9Var = new go9(this, i3, bool, z);
        if (i4 > 0) {
            this.x0.postDelayed(go9Var, i4);
        } else {
            go9Var.run();
        }
    }

    public final boolean u(int i2) {
        if (i2 == 0) {
            if (this.I0 != null) {
                RefreshState refreshState = this.z0;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                RefreshState refreshState2 = RefreshState.PullDownCanceled;
                si5 si5Var = this.y0;
                if (refreshState == refreshState2) {
                    si5Var.F(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    si5Var.F(RefreshState.PullUpToLoad);
                }
                this.I0.setDuration(0L);
                this.I0.cancel();
                this.I0 = null;
            }
            this.H0 = null;
        }
        return this.I0 != null;
    }

    public final boolean v(boolean z) {
        return z && !this.M;
    }

    public final boolean w(boolean z, yq8 yq8Var) {
        return z || this.M || yq8Var == null || yq8Var.getSpinnerStyle() == or9.d;
    }

    public final void x(float f) {
        RefreshState refreshState;
        float f2 = (!this.e0 || this.P || f >= 0.0f || this.v0.a()) ? f : 0.0f;
        int i2 = this.g;
        if (f2 > i2 * 5 && getTag() == null && getTag(R.id.srl_tag) == null) {
            float f3 = i2;
            if (this.k < f3 / 6.0f && this.j < f3 / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag(R.id.srl_tag, "你这么死拉，臣妾做不到啊！");
            }
        }
        RefreshState refreshState2 = this.z0;
        RefreshState refreshState3 = RefreshState.TwoLevel;
        si5 si5Var = this.y0;
        if (refreshState2 != refreshState3 || f2 <= 0.0f) {
            RefreshState refreshState4 = RefreshState.Refreshing;
            float f4 = this.o0;
            if (refreshState2 != refreshState4 || f2 < 0.0f) {
                float f5 = this.p0;
                if (f2 < 0.0f && (refreshState2 == RefreshState.Loading || ((this.H && this.T && this.U && v(this.C)) || (this.L && !this.T && v(this.C))))) {
                    int i3 = this.k0;
                    if (f2 > (-i3)) {
                        si5Var.v((int) f2, true);
                    } else {
                        double d = (f5 - 1.0f) * i3;
                        int iMax = Math.max((i2 * 4) / 3, getHeight());
                        int i4 = this.k0;
                        double d2 = iMax - i4;
                        double d3 = -Math.min(0.0f, (i4 + f2) * this.l);
                        double d4 = -d3;
                        if (d2 == 0.0d) {
                            d2 = 1.0d;
                        }
                        si5Var.v(((int) (-Math.min((1.0d - Math.pow(100.0d, d4 / d2)) * d, d3))) - this.k0, true);
                    }
                } else if (f2 >= 0.0f) {
                    double d5 = f4 * this.i0;
                    double dMax = Math.max(i2 / 2, getHeight());
                    double dMax2 = Math.max(0.0f, this.l * f2);
                    double d6 = -dMax2;
                    if (dMax == 0.0d) {
                        dMax = 1.0d;
                    }
                    si5Var.v((int) Math.min((1.0d - Math.pow(100.0d, d6 / dMax)) * d5, dMax2), true);
                } else {
                    double d7 = f5 * this.k0;
                    double dMax3 = Math.max(i2 / 2, getHeight());
                    double d8 = -Math.min(0.0f, this.l * f2);
                    double d9 = -d8;
                    if (dMax3 == 0.0d) {
                        dMax3 = 1.0d;
                    }
                    si5Var.v((int) (-Math.min((1.0d - Math.pow(100.0d, d9 / dMax3)) * d7, d8)), true);
                }
            } else {
                float f6 = this.i0;
                if (f2 < f6) {
                    si5Var.v((int) f2, true);
                } else {
                    double d10 = (f4 - 1.0f) * f6;
                    int iMax2 = Math.max((i2 * 4) / 3, getHeight());
                    int i5 = this.i0;
                    double d11 = iMax2 - i5;
                    double dMax4 = Math.max(0.0f, (f2 - i5) * this.l);
                    double d12 = -dMax4;
                    if (d11 == 0.0d) {
                        d11 = 1.0d;
                    }
                    si5Var.v(((int) Math.min((1.0d - Math.pow(100.0d, d12 / d11)) * d10, dMax4)) + this.i0, true);
                }
            }
        } else {
            si5Var.v(Math.min((int) f2, getMeasuredHeight()), true);
        }
        if (!this.L || this.T || !v(this.C) || f2 >= 0.0f || (refreshState = this.z0) == RefreshState.Refreshing || refreshState == RefreshState.Loading || refreshState == RefreshState.LoadFinish) {
            return;
        }
        if (this.S) {
            this.H0 = null;
            si5Var.t(-this.k0);
        }
        setStateDirectLoading(false);
        this.x0.postDelayed(new fo9(this, 0), this.f);
    }

    public final void y(RefreshState refreshState) {
        RefreshState refreshState2 = this.z0;
        if (refreshState2 == refreshState) {
            if (this.A0 != refreshState2) {
                this.A0 = refreshState2;
                return;
            }
            return;
        }
        this.z0 = refreshState;
        this.A0 = refreshState;
        br8 br8Var = this.t0;
        ar8 ar8Var = this.u0;
        v57 v57Var = this.b0;
        if (br8Var != null) {
            br8Var.b(this, refreshState2, refreshState);
        }
        if (ar8Var != null) {
            ar8Var.b(this, refreshState2, refreshState);
        }
        if (v57Var != null) {
            v57Var.b(this, refreshState2, refreshState);
        }
        if (refreshState == RefreshState.LoadFinish) {
            this.E0 = false;
        }
    }

    public final void z() {
        RefreshState refreshState = this.z0;
        RefreshState refreshState2 = RefreshState.TwoLevel;
        si5 si5Var = this.y0;
        if (refreshState == refreshState2) {
            if (this.w > -1000 && this.b > getHeight() / 2) {
                ValueAnimator valueAnimatorT = si5Var.t(getHeight());
                if (valueAnimatorT != null) {
                    valueAnimatorT.setDuration(this.e);
                    return;
                }
                return;
            }
            if (this.n) {
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) si5Var.b;
                if (smartRefreshLayout.z0 == refreshState2) {
                    smartRefreshLayout.y0.F(RefreshState.TwoLevelFinish);
                    if (smartRefreshLayout.b != 0) {
                        si5Var.t(0).setDuration(smartRefreshLayout.e);
                        return;
                    } else {
                        si5Var.v(0, false);
                        smartRefreshLayout.y(RefreshState.None);
                        return;
                    }
                }
                return;
            }
            return;
        }
        RefreshState refreshState3 = RefreshState.Loading;
        if (refreshState == refreshState3 || (this.H && this.T && this.U && this.b < 0 && v(this.C))) {
            int i2 = this.b;
            int i3 = -this.k0;
            if (i2 < i3) {
                si5Var.t(i3);
                return;
            } else {
                if (i2 > 0) {
                    si5Var.t(0);
                    return;
                }
                return;
            }
        }
        RefreshState refreshState4 = this.z0;
        RefreshState refreshState5 = RefreshState.Refreshing;
        if (refreshState4 == refreshState5) {
            int i4 = this.b;
            int i5 = this.i0;
            if (i4 > i5) {
                si5Var.t(i5);
                return;
            } else {
                if (i4 < 0) {
                    si5Var.t(0);
                    return;
                }
                return;
            }
        }
        if (refreshState4 == RefreshState.PullDownToRefresh) {
            si5Var.F(RefreshState.PullDownCanceled);
            return;
        }
        if (refreshState4 == RefreshState.PullUpToLoad) {
            si5Var.F(RefreshState.PullUpCanceled);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToRefresh) {
            si5Var.F(refreshState5);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToLoad) {
            si5Var.F(refreshState3);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToTwoLevel) {
            si5Var.F(RefreshState.TwoLevelReleased);
            return;
        }
        if (refreshState4 == RefreshState.RefreshReleased) {
            if (this.I0 == null) {
                si5Var.t(this.i0);
            }
        } else if (refreshState4 == RefreshState.LoadReleased) {
            if (this.I0 == null) {
                si5Var.t(-this.k0);
            }
        } else {
            if (refreshState4 == RefreshState.LoadFinish || this.b == 0) {
                return;
            }
            si5Var.t(0);
        }
    }

    @Override // defpackage.fr8
    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    public static void setDefaultRefreshFooterCreator(@NonNull ja2 ja2Var) {
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull ka2 ka2Var) {
    }

    public static void setDefaultRefreshInitializer(@NonNull la2 la2Var) {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public final int a;
        public final or9 b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ue8.b);
            this.a = typedArrayObtainStyledAttributes.getColor(0, 0);
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.b = or9.g[typedArrayObtainStyledAttributes.getInt(1, 0)];
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i2) {
            super(-1, i2);
            this.a = 0;
            this.b = null;
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }
}
