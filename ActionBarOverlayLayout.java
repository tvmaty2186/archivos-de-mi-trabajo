package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.atb;
import defpackage.az6;
import defpackage.bi6;
import defpackage.btb;
import defpackage.bz6;
import defpackage.ctb;
import defpackage.d7b;
import defpackage.hh6;
import defpackage.i5;
import defpackage.idb;
import defpackage.itb;
import defpackage.j2b;
import defpackage.j5;
import defpackage.jx6;
import defpackage.k5;
import defpackage.ksb;
import defpackage.ktb;
import defpackage.l5;
import defpackage.p42;
import defpackage.p6b;
import defpackage.q42;
import defpackage.q5;
import defpackage.r6b;
import defpackage.vz;
import defpackage.wy4;
import defpackage.zsb;
import defpackage.zy6;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements p42, bz6, zy6, az6 {
    public static final int[] C = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final ktb D;
    public static final Rect E;
    public final vz A;
    public final l5 B;
    public int a;
    public int b;
    public ContentFrameLayout c;
    public ActionBarContainer d;
    public q42 e;
    public Drawable f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f89h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f90i;
    public boolean j;
    public int k;
    public int l;
    public final Rect m;
    public final Rect n;
    public final Rect o;
    public final Rect p;
    public ktb q;
    public ktb r;
    public ktb s;
    public ktb t;
    public k5 u;
    public OverScroller v;
    public ViewPropertyAnimator w;
    public final i5 x;
    public final j5 y;
    public final j5 z;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    static {
        ctb atbVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            atbVar = new btb();
        } else {
            atbVar = i2 >= 29 ? new atb() : new zsb();
        }
        atbVar.g(wy4.b(0, 1, 0, 1));
        D = atbVar.b();
        E = new Rect();
    }

    public ActionBarOverlayLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.m = new Rect();
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        ktb ktbVar = ktb.b;
        this.q = ktbVar;
        this.r = ktbVar;
        this.s = ktbVar;
        this.t = ktbVar;
        this.x = new i5(this, 0);
        this.y = new j5(this, 0);
        this.z = new j5(this, 1);
        l(context);
        this.A = new vz(8);
        l5 l5Var = new l5(context);
        l5Var.setWillNotDraw(true);
        this.B = l5Var;
        addView(l5Var);
    }

    public static boolean c(View view, Rect rect, boolean z) {
        boolean z2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i2 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        int i3 = rect.left;
        if (i2 != i3) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i3;
            z2 = true;
        } else {
            z2 = false;
        }
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        int i5 = rect.top;
        if (i4 != i5) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i5;
            z2 = true;
        }
        int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int i7 = rect.right;
        if (i6 != i7) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i7;
            z2 = true;
        }
        if (z) {
            int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            int i9 = rect.bottom;
            if (i8 != i9) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i9;
                return true;
            }
        }
        return z2;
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

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final boolean d() {
        ActionMenuView actionMenuView;
        p();
        Toolbar toolbar = ((l) this.e).a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.s;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f != null) {
            if (this.d.getVisibility() == 0) {
                translationY = (int) (this.d.getTranslationY() + this.d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f.setBounds(0, translationY, getWidth(), this.f.getIntrinsicHeight() + translationY);
            this.f.draw(canvas);
        }
    }

    @Override // defpackage.zy6
    public final void e(View view, int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            onNestedScroll(view, i2, i3, i4, i5);
        }
    }

    public final void f() {
        b bVar;
        p();
        ActionMenuView actionMenuView = ((l) this.e).a.a;
        if (actionMenuView == null || (bVar = actionMenuView.t) == null) {
            return;
        }
        bVar.h();
        q5 q5Var = bVar.u;
        if (q5Var == null || !q5Var.b()) {
            return;
        }
        q5Var.f4633i.dismiss();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public final void g() {
        removeCallbacks(this.y);
        removeCallbacks(this.z);
        ViewPropertyAnimator viewPropertyAnimator = this.w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.A.c();
    }

    public CharSequence getTitle() {
        p();
        return ((l) this.e).a.getTitle();
    }

    @Override // defpackage.az6
    public final void i(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        e(view, i2, i3, i4, i5, i6);
    }

    @Override // defpackage.zy6
    public final boolean j(View view, View view2, int i2, int i3) {
        return i3 == 0 && onStartNestedScroll(view, view2, i2);
    }

    public final boolean k() {
        b bVar;
        p();
        ActionMenuView actionMenuView = ((l) this.e).a.a;
        return (actionMenuView == null || (bVar = actionMenuView.t) == null || !bVar.h()) ? false : true;
    }

    public final void l(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(C);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.v = new OverScroller(context);
    }

    public final void m(int i2) {
        p();
        if (i2 == 2) {
            ((l) this.e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i2 == 5) {
            ((l) this.e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i2 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final boolean n() {
        b bVar;
        p();
        ActionMenuView actionMenuView = ((l) this.e).a.a;
        if (actionMenuView == null || (bVar = actionMenuView.t) == null) {
            return false;
        }
        return bVar.v != null || bVar.m();
    }

    public final boolean o() {
        p();
        return ((l) this.e).a.p();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        p();
        ktb ktbVarH = ktb.h(windowInsets, this);
        boolean zC = c(this.d, new Rect(ktbVarH.b(), ktbVarH.d(), ktbVarH.c(), ktbVarH.a()), false);
        WeakHashMap weakHashMap = d7b.a;
        Rect rect = this.m;
        r6b.b(this, ktbVarH, rect);
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        itb itbVar = ktbVarH.a;
        ktb ktbVarM = itbVar.m(i2, i3, i4, i5);
        this.q = ktbVarM;
        boolean z = true;
        if (!this.r.equals(ktbVarM)) {
            this.r = this.q;
            zC = true;
        }
        Rect rect2 = this.n;
        if (rect2.equals(rect)) {
            z = zC;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return itbVar.a().a.c().a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l(getContext());
        WeakHashMap weakHashMap = d7b.a;
        p6b.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                childAt.layout(i7, i8, measuredWidth + i7, measuredHeight + i8);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00df  */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int measuredHeight;
        ktb ktbVar;
        int i4;
        ctb zsbVar;
        p();
        measureChildWithMargins(this.d, i2, 0, i3, 0);
        LayoutParams layoutParams = (LayoutParams) this.d.getLayoutParams();
        int iMax = Math.max(0, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int iMax2 = Math.max(0, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        WeakHashMap weakHashMap = d7b.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.a;
            if (this.f89h && this.d.getTabContainer() != null) {
                measuredHeight += this.a;
            }
        } else {
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        Rect rect = this.m;
        Rect rect2 = this.o;
        rect2.set(rect);
        this.s = this.q;
        if (this.g || z) {
            wy4 wy4VarB = wy4.b(this.s.b(), this.s.d() + measuredHeight, this.s.c(), this.s.a());
            ktbVar = this.s;
            i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                zsbVar = new btb(ktbVar);
            } else if (i4 >= 29) {
                zsbVar = new atb(ktbVar);
            } else {
                zsbVar = new zsb(ktbVar);
            }
            zsbVar.g(wy4VarB);
            this.s = zsbVar.b();
        } else {
            l5 l5Var = this.B;
            ktb ktbVar2 = D;
            Rect rect3 = this.p;
            r6b.b(l5Var, ktbVar2, rect3);
            if (rect3.equals(E)) {
                wy4 wy4VarB2 = wy4.b(this.s.b(), this.s.d() + measuredHeight, this.s.c(), this.s.a());
                ktbVar = this.s;
                i4 = Build.VERSION.SDK_INT;
                if (i4 >= 30) {
                    zsbVar = new btb(ktbVar);
                } else if (i4 >= 29) {
                    zsbVar = new atb(ktbVar);
                } else {
                    zsbVar = new zsb(ktbVar);
                }
                zsbVar.g(wy4VarB2);
                this.s = zsbVar.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.s = this.s.a.m(0, measuredHeight, 0, 0);
            }
        }
        c(this.c, rect2, true);
        if (!this.t.equals(this.s)) {
            ktb ktbVar3 = this.s;
            this.t = ktbVar3;
            d7b.b(this.c, ktbVar3);
        }
        measureChildWithMargins(this.c, i2, 0, i3, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int iMax4 = Math.max(iMax2, this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i2, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i3, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f90i || !z) {
            return false;
        }
        this.v.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.v.getFinalY() > this.d.getHeight()) {
            g();
            this.z.run();
        } else {
            g();
            this.y.run();
        }
        this.j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        int i6 = this.k + i3;
        this.k = i6;
        setActionBarHideOffset(i6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        ksb ksbVar;
        idb idbVar;
        this.A.b = i2;
        this.k = getActionBarHideOffset();
        g();
        k5 k5Var = this.u;
        if (k5Var == null || (idbVar = (ksbVar = (ksb) k5Var).t) == null) {
            return;
        }
        idbVar.a();
        ksbVar.t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        if ((i2 & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.f90i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f90i || this.j) {
            return;
        }
        if (this.k <= this.d.getHeight()) {
            g();
            postDelayed(this.y, 600L);
        } else {
            g();
            postDelayed(this.z, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i2) {
        super.onWindowSystemUiVisibilityChanged(i2);
        p();
        int i3 = this.l ^ i2;
        this.l = i2;
        boolean z = (i2 & 4) == 0;
        boolean z2 = (i2 & 256) != 0;
        k5 k5Var = this.u;
        if (k5Var != null) {
            ksb ksbVar = (ksb) k5Var;
            ksbVar.p = !z2;
            if (z || !z2) {
                if (ksbVar.q) {
                    ksbVar.q = false;
                    ksbVar.s(true);
                }
            } else if (!ksbVar.q) {
                ksbVar.q = true;
                ksbVar.s(true);
            }
        }
        if ((i3 & 256) == 0 || this.u == null) {
            return;
        }
        WeakHashMap weakHashMap = d7b.a;
        p6b.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        this.b = i2;
        k5 k5Var = this.u;
        if (k5Var != null) {
            ((ksb) k5Var).o = i2;
        }
    }

    public final void p() {
        q42 wrapper;
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof q42) {
                wrapper = (q42) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    j2b.h("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.e = wrapper;
        }
    }

    public final void q(Menu menu, bi6 bi6Var) {
        p();
        l lVar = (l) this.e;
        Toolbar toolbar = lVar.a;
        if (lVar.m == null) {
            b bVar = new b(toolbar.getContext());
            lVar.m = bVar;
            bVar.f434i = R.id.action_menu_presenter;
        }
        b bVar2 = lVar.m;
        bVar2.e = bi6Var;
        hh6 hh6Var = (hh6) menu;
        if (hh6Var == null && toolbar.a == null) {
            return;
        }
        toolbar.f();
        hh6 hh6Var2 = toolbar.a.p;
        if (hh6Var2 == hh6Var) {
            return;
        }
        if (hh6Var2 != null) {
            hh6Var2.s(toolbar.L);
            hh6Var2.s(toolbar.M);
        }
        if (toolbar.M == null) {
            toolbar.M = new j(toolbar);
        }
        bVar2.r = true;
        Context context = toolbar.j;
        if (hh6Var != null) {
            hh6Var.c(bVar2, context);
            hh6Var.c(toolbar.M, toolbar.j);
        } else {
            bVar2.l(context, null);
            toolbar.M.l(toolbar.j, null);
            bVar2.e(true);
            toolbar.M.e(true);
        }
        toolbar.a.setPopupTheme(toolbar.k);
        toolbar.a.setPresenter(bVar2);
        toolbar.L = bVar2;
        toolbar.w();
    }

    public final void r() {
        p();
        ((l) this.e).l = true;
    }

    public final boolean s() {
        p();
        return ((l) this.e).a.v();
    }

    public void setActionBarHideOffset(int i2) {
        g();
        this.d.setTranslationY(-Math.max(0, Math.min(i2, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(k5 k5Var) {
        this.u = k5Var;
        if (getWindowToken() != null) {
            ((ksb) this.u).o = this.b;
            int i2 = this.l;
            if (i2 != 0) {
                onWindowSystemUiVisibilityChanged(i2);
                WeakHashMap weakHashMap = d7b.a;
                p6b.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f89h = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f90i) {
            this.f90i = z;
            if (z) {
                return;
            }
            g();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i2) {
        p();
        l lVar = (l) this.e;
        lVar.d = i2 != 0 ? jx6.p(lVar.a.getContext(), i2) : null;
        lVar.c();
    }

    public void setLogo(int i2) {
        p();
        l lVar = (l) this.e;
        lVar.e = i2 != 0 ? jx6.p(lVar.a.getContext(), i2) : null;
        lVar.c();
    }

    public void setOverlayMode(boolean z) {
        this.g = z;
    }

    @Override // defpackage.p42
    public void setWindowCallback(Window.Callback callback) {
        p();
        ((l) this.e).k = callback;
    }

    @Override // defpackage.p42
    public void setWindowTitle(CharSequence charSequence) {
        p();
        l lVar = (l) this.e;
        if (lVar.g) {
            return;
        }
        Toolbar toolbar = lVar.a;
        lVar.f105h = charSequence;
        if ((lVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (lVar.g) {
                d7b.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i2) {
    }

    public void setIcon(Drawable drawable) {
        p();
        l lVar = (l) this.e;
        lVar.d = drawable;
        lVar.c();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
    }

    @Override // defpackage.zy6
    public final void h(View view, int i2, int i3, int[] iArr, int i4) {
    }
}
