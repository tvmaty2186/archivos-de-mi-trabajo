package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import androidx.coordinatorlayout.widget.c;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class mh0 {
    public final int a;
    public final int b;
    public final int c;
    public final TimeInterpolator d;
    public final TimeInterpolator e;
    public final TimeInterpolator f;
    public final ViewGroup g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f3635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BaseTransientBottomBar$SnackbarBaseLayout f3636i;
    public final SnackbarContentLayout j;
    public int k;
    public boolean l;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public ArrayList t;
    public final AccessibilityManager u;
    public static final gk3 w = ho.b;
    public static final LinearInterpolator x = ho.a;
    public static final gk3 y = ho.d;
    public static final int[] A = {R.attr.snackbarStyle};
    public static final Handler z = new Handler(Looper.getMainLooper(), new ih0(0));
    public final jh0 m = new jh0(this, 0);
    public final kh0 v = new kh0(this);

    public mh0(Context context, ViewGroup viewGroup, View view, SnackbarContentLayout snackbarContentLayout) {
        if (view == null) {
            zg0.p("Transient bottom bar must have non-null content");
            throw null;
        }
        if (snackbarContentLayout == null) {
            zg0.p("Transient bottom bar must have non-null callback");
            throw null;
        }
        this.g = viewGroup;
        this.j = snackbarContentLayout;
        this.f3635h = context;
        jna.l(context, jna.f, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(A);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout = (BaseTransientBottomBar$SnackbarBaseLayout) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.f3636i = baseTransientBottomBar$SnackbarBaseLayout;
        baseTransientBottomBar$SnackbarBaseLayout.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout2 = (SnackbarContentLayout) view;
            float actionTextColorAlpha = baseTransientBottomBar$SnackbarBaseLayout.getActionTextColorAlpha();
            if (actionTextColorAlpha != 1.0f) {
                snackbarContentLayout2.b.setTextColor(lb0.K(actionTextColorAlpha, lb0.y(R.attr.colorSurface, snackbarContentLayout2), snackbarContentLayout2.b.getCurrentTextColor()));
            }
            snackbarContentLayout2.setMaxInlineActionWidth(baseTransientBottomBar$SnackbarBaseLayout.getMaxInlineActionWidth());
        }
        baseTransientBottomBar$SnackbarBaseLayout.addView(view);
        WeakHashMap weakHashMap = d7b.a;
        baseTransientBottomBar$SnackbarBaseLayout.setAccessibilityLiveRegion(1);
        baseTransientBottomBar$SnackbarBaseLayout.setImportantForAccessibility(1);
        baseTransientBottomBar$SnackbarBaseLayout.setFitsSystemWindows(true);
        r6b.u(baseTransientBottomBar$SnackbarBaseLayout, new opb(this, 9));
        d7b.o(baseTransientBottomBar$SnackbarBaseLayout, new jk8(this, 2));
        this.u = (AccessibilityManager) context.getSystemService("accessibility");
        this.c = lb0.T(context, R.attr.motionDurationLong2, 250);
        this.a = lb0.T(context, R.attr.motionDurationLong2, 150);
        this.b = lb0.T(context, R.attr.motionDurationMedium1, 75);
        this.d = lb0.U(context, R.attr.motionEasingEmphasizedInterpolator, x);
        this.f = lb0.U(context, R.attr.motionEasingEmphasizedInterpolator, y);
        this.e = lb0.U(context, R.attr.motionEasingEmphasizedInterpolator, w);
    }

    public final void a(int i2) {
        ve9 ve9VarH = ve9.H();
        kh0 kh0Var = this.v;
        synchronized (ve9VarH.b) {
            try {
                if (ve9VarH.N(kh0Var)) {
                    ve9VarH.w((so9) ve9VarH.d, i2);
                } else {
                    so9 so9Var = (so9) ve9VarH.e;
                    if (so9Var != null && so9Var.a.get() == kh0Var) {
                        ve9VarH.w((so9) ve9VarH.e, i2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f3636i.getRootWindowInsets()) == null) {
            return;
        }
        this.q = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        f();
    }

    public final void c() {
        ve9 ve9VarH = ve9.H();
        kh0 kh0Var = this.v;
        synchronized (ve9VarH.b) {
            try {
                if (ve9VarH.N(kh0Var)) {
                    ve9VarH.d = null;
                    if (((so9) ve9VarH.e) != null) {
                        ve9VarH.e0();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList = this.t;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((pea) this.t.get(size)).getClass();
                if (rea.b.get() == ((po9) this)) {
                    rea.b.clear();
                }
            }
        }
        ViewParent parent = this.f3636i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f3636i);
        }
    }

    public final void d() {
        ve9 ve9VarH = ve9.H();
        kh0 kh0Var = this.v;
        synchronized (ve9VarH.b) {
            try {
                if (ve9VarH.N(kh0Var)) {
                    ve9VarH.Y((so9) ve9VarH.d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList = this.t;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((pea) this.t.get(size)).getClass();
            }
        }
    }

    public final void e() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z2 = true;
        AccessibilityManager accessibilityManager = this.u;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z2 = false;
        }
        BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout = this.f3636i;
        if (z2) {
            baseTransientBottomBar$SnackbarBaseLayout.post(new jh0(this, 2));
            return;
        }
        if (baseTransientBottomBar$SnackbarBaseLayout.getParent() != null) {
            baseTransientBottomBar$SnackbarBaseLayout.setVisibility(0);
        }
        d();
    }

    public final void f() {
        BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout = this.f3636i;
        ViewGroup.LayoutParams layoutParams = baseTransientBottomBar$SnackbarBaseLayout.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || baseTransientBottomBar$SnackbarBaseLayout.j == null || baseTransientBottomBar$SnackbarBaseLayout.getParent() == null) {
            return;
        }
        int i2 = this.n;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = baseTransientBottomBar$SnackbarBaseLayout.j;
        int i3 = rect.bottom + i2;
        int i4 = rect.left + this.o;
        int i5 = rect.right + this.p;
        int i6 = rect.top;
        boolean z2 = (marginLayoutParams.bottomMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5 && marginLayoutParams.topMargin == i6) ? false : true;
        if (z2) {
            marginLayoutParams.bottomMargin = i3;
            marginLayoutParams.leftMargin = i4;
            marginLayoutParams.rightMargin = i5;
            marginLayoutParams.topMargin = i6;
            baseTransientBottomBar$SnackbarBaseLayout.requestLayout();
        }
        if ((z2 || this.r != this.q) && Build.VERSION.SDK_INT >= 29 && this.q > 0 && !this.l) {
            ViewGroup.LayoutParams layoutParams2 = baseTransientBottomBar$SnackbarBaseLayout.getLayoutParams();
            if ((layoutParams2 instanceof c) && (((c) layoutParams2).a instanceof SwipeDismissBehavior)) {
                jh0 jh0Var = this.m;
                baseTransientBottomBar$SnackbarBaseLayout.removeCallbacks(jh0Var);
                baseTransientBottomBar$SnackbarBaseLayout.post(jh0Var);
            }
        }
    }
}
