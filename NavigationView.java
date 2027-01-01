package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import defpackage.ai9;
import defpackage.bh9;
import defpackage.bi9;
import defpackage.cy6;
import defpackage.d7b;
import defpackage.di9;
import defpackage.fb0;
import defpackage.fy6;
import defpackage.g96;
import defpackage.h0;
import defpackage.ho;
import defpackage.i93;
import defpackage.i96;
import defpackage.iy6;
import defpackage.j2b;
import defpackage.jna;
import defpackage.jr0;
import defpackage.jw;
import defpackage.jy6;
import defpackage.ktb;
import defpackage.l13;
import defpackage.lg;
import defpackage.lu0;
import defpackage.m13;
import defpackage.nk;
import defpackage.o86;
import defpackage.p86;
import defpackage.pe8;
import defpackage.pq1;
import defpackage.q2a;
import defpackage.qh6;
import defpackage.s60;
import defpackage.ux6;
import defpackage.v57;
import defpackage.w34;
import defpackage.xx6;
import defpackage.yk7;
import defpackage.z6;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class NavigationView extends ScrimInsetsFrameLayout implements o86 {
    public static final int[] w = {R.attr.state_checked};
    public static final int[] x = {-16842910};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ux6 f1044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final fy6 f1045i;
    public final int j;
    public final int[] k;
    public q2a l;
    public final z6 m;
    public boolean n;
    public boolean o;
    public int p;
    public final boolean q;
    public final int r;
    public final ai9 s;
    public final i96 t;
    public final i93 u;
    public final iy6 v;

    /* JADX WARN: Code duplicated, block: B:62:0x018f A[PHI: r10
      0x018f: PHI (r10v3 android.graphics.drawable.Drawable) = 
      (r10v2 android.graphics.drawable.Drawable)
      (r10v7 android.graphics.drawable.Drawable)
      (r10v2 android.graphics.drawable.Drawable)
     binds: [B:54:0x0151, B:60:0x0177, B:58:0x0161] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        ?? r3;
        super(yk7.k0(context, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_Design_NavigationView), attributeSet, i2);
        fy6 fy6Var = new fy6();
        this.f1045i = fy6Var;
        this.k = new int[2];
        this.n = true;
        this.o = true;
        this.p = 0;
        this.s = Build.VERSION.SDK_INT >= 33 ? new di9(this) : new bi9(this);
        this.t = new i96(this);
        this.u = new i93(this, this);
        this.v = new iy6(this);
        Context context2 = getContext();
        ux6 ux6Var = new ux6(context2);
        this.f1044h = ux6Var;
        jw jwVarM = jna.M(context2, attributeSet, pe8.Q, i2, com.newleaf.app.android.victor.R.style.Widget_Design_NavigationView, new int[0]);
        TypedArray typedArray = (TypedArray) jwVarM.b;
        if (typedArray.hasValue(1)) {
            Drawable drawableH = jwVarM.h(1);
            WeakHashMap weakHashMap = d7b.a;
            setBackground(drawableH);
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        this.p = dimensionPixelSize;
        this.q = dimensionPixelSize == 0;
        this.r = getResources().getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.m3_navigation_drawer_layout_corner_size);
        Drawable background = getBackground();
        ColorStateList colorStateListH = nk.h(background);
        if (background == null || colorStateListH != null) {
            g96 g96Var = new g96(bh9.d(context2, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_Design_NavigationView).b());
            if (colorStateListH != null) {
                g96Var.n(colorStateListH);
            }
            g96Var.k(context2);
            WeakHashMap weakHashMap2 = d7b.a;
            setBackground(g96Var);
        }
        if (typedArray.hasValue(8)) {
            setElevation(typedArray.getDimensionPixelSize(8, 0));
        }
        setFitsSystemWindows(typedArray.getBoolean(2, false));
        this.j = typedArray.getDimensionPixelSize(3, 0);
        ColorStateList colorStateListG = typedArray.hasValue(31) ? jwVarM.g(31) : null;
        int resourceId = typedArray.hasValue(34) ? typedArray.getResourceId(34, 0) : 0;
        if (resourceId == 0 && colorStateListG == null) {
            colorStateListG = f(R.attr.textColorSecondary);
        }
        ColorStateList colorStateListG2 = typedArray.hasValue(14) ? jwVarM.g(14) : f(R.attr.textColorSecondary);
        int resourceId2 = typedArray.hasValue(24) ? typedArray.getResourceId(24, 0) : 0;
        boolean z = typedArray.getBoolean(25, true);
        if (typedArray.hasValue(13)) {
            setItemIconSize(typedArray.getDimensionPixelSize(13, 0));
        }
        ColorStateList colorStateListG3 = typedArray.hasValue(26) ? jwVarM.g(26) : null;
        if (resourceId2 == 0 && colorStateListG3 == null) {
            colorStateListG3 = f(R.attr.textColorPrimary);
        }
        Drawable drawableH2 = jwVarM.h(10);
        if (drawableH2 == null && (typedArray.hasValue(17) || typedArray.hasValue(18))) {
            drawableH2 = g(jwVarM, jr0.m(getContext(), jwVarM, 19));
            ColorStateList colorStateListM = jr0.m(context2, jwVarM, 16);
            if (colorStateListM != null) {
                fy6Var.n = new RippleDrawable(w34.I(colorStateListM), null, g(jwVarM, null));
                r3 = 0;
                fy6Var.e(false);
            } else {
                r3 = 0;
            }
        } else {
            r3 = 0;
        }
        if (typedArray.hasValue(11)) {
            setItemHorizontalPadding(typedArray.getDimensionPixelSize(11, r3));
        }
        if (typedArray.hasValue(27)) {
            setItemVerticalPadding(typedArray.getDimensionPixelSize(27, r3));
        }
        setDividerInsetStart(typedArray.getDimensionPixelSize(6, r3));
        setDividerInsetEnd(typedArray.getDimensionPixelSize(5, r3));
        setSubheaderInsetStart(typedArray.getDimensionPixelSize(33, r3));
        setSubheaderInsetEnd(typedArray.getDimensionPixelSize(32, r3));
        setTopInsetScrimEnabled(typedArray.getBoolean(35, this.n));
        setBottomInsetScrimEnabled(typedArray.getBoolean(4, this.o));
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(12, r3);
        setItemMaxLines(typedArray.getInt(15, 1));
        ux6Var.e = new v57(this);
        fy6Var.d = 1;
        fy6Var.l(context2, ux6Var);
        if (resourceId != 0) {
            fy6Var.g = resourceId;
            fy6Var.e(r3);
        }
        fy6Var.f2809h = colorStateListG;
        fy6Var.e(r3);
        fy6Var.l = colorStateListG2;
        fy6Var.e(r3);
        int overScrollMode = getOverScrollMode();
        fy6Var.B = overScrollMode;
        NavigationMenuView navigationMenuView = fy6Var.a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (resourceId2 != 0) {
            fy6Var.f2810i = resourceId2;
            fy6Var.e(r3);
        }
        fy6Var.j = z;
        fy6Var.e(r3);
        fy6Var.k = colorStateListG3;
        fy6Var.e(r3);
        fy6Var.m = drawableH2;
        fy6Var.e(r3);
        fy6Var.q = dimensionPixelSize2;
        fy6Var.e(r3);
        ux6Var.b(fy6Var);
        if (fy6Var.a == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) fy6Var.f.inflate(com.newleaf.app.android.victor.R.layout.design_navigation_menu, this, (boolean) r3);
            fy6Var.a = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(new cy6(fy6Var, fy6Var.a));
            if (fy6Var.e == null) {
                xx6 xx6Var = new xx6(fy6Var);
                fy6Var.e = xx6Var;
                xx6Var.setHasStableIds(true);
            }
            int i3 = fy6Var.B;
            if (i3 != -1) {
                fy6Var.a.setOverScrollMode(i3);
            }
            LinearLayout linearLayout = (LinearLayout) fy6Var.f.inflate(com.newleaf.app.android.victor.R.layout.design_navigation_item_header, (ViewGroup) fy6Var.a, false);
            fy6Var.b = linearLayout;
            WeakHashMap weakHashMap3 = d7b.a;
            linearLayout.setImportantForAccessibility(2);
            fy6Var.a.setAdapter(fy6Var.e);
        }
        addView(fy6Var.a);
        if (typedArray.hasValue(28)) {
            int resourceId3 = typedArray.getResourceId(28, 0);
            xx6 xx6Var2 = fy6Var.e;
            if (xx6Var2 != null) {
                xx6Var2.k = true;
            }
            getMenuInflater().inflate(resourceId3, ux6Var);
            xx6 xx6Var3 = fy6Var.e;
            if (xx6Var3 != null) {
                xx6Var3.k = false;
            }
            fy6Var.e(false);
        }
        if (typedArray.hasValue(9)) {
            fy6Var.b.addView(fy6Var.f.inflate(typedArray.getResourceId(9, 0), (ViewGroup) fy6Var.b, false));
            NavigationMenuView navigationMenuView3 = fy6Var.a;
            navigationMenuView3.setPadding(0, 0, 0, navigationMenuView3.getPaddingBottom());
        }
        jwVarM.r();
        this.m = new z6(this, 8);
        getViewTreeObserver().addOnGlobalLayoutListener(this.m);
    }

    private MenuInflater getMenuInflater() {
        if (this.l == null) {
            this.l = new q2a(getContext());
        }
        return this.l;
    }

    @Override // defpackage.o86
    public final void a(fb0 fb0Var) {
        i();
        this.t.f = fb0Var;
    }

    @Override // defpackage.o86
    public final void b() {
        Pair pairI = i();
        DrawerLayout drawerLayout = (DrawerLayout) pairI.first;
        i96 i96Var = this.t;
        fb0 fb0Var = i96Var.f;
        i96Var.f = null;
        if (fb0Var == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.c(this, true);
            return;
        }
        int i2 = ((DrawerLayout.LayoutParams) pairI.second).a;
        int i3 = m13.a;
        i96Var.b(fb0Var, i2, new l13(0, drawerLayout, this), new lg(drawerLayout, 7));
    }

    @Override // defpackage.o86
    public final void c(fb0 fb0Var) {
        float f = fb0Var.c;
        int i2 = ((DrawerLayout.LayoutParams) i().second).a;
        i96 i96Var = this.t;
        fb0 fb0Var2 = i96Var.f;
        i96Var.f = fb0Var;
        if (fb0Var2 != null) {
            i96Var.c(i2, f, fb0Var.d == 0);
        }
        if (this.q) {
            this.p = ho.c(i96Var.a.getInterpolation(f), 0, this.r);
            h(getWidth(), getHeight());
        }
    }

    @Override // defpackage.o86
    public final void d() {
        i();
        this.t.a();
        if (!this.q || this.p == 0) {
            return;
        }
        this.p = 0;
        h(getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ai9 ai9Var = this.s;
        Path path = ai9Var.e;
        if (!ai9Var.b() || path.isEmpty()) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    public final void e(ktb ktbVar) {
        fy6 fy6Var = this.f1045i;
        fy6Var.getClass();
        int iD = ktbVar.d();
        if (fy6Var.z != iD) {
            fy6Var.z = iD;
            int i2 = (fy6Var.b.getChildCount() <= 0 && fy6Var.x) ? fy6Var.z : 0;
            NavigationMenuView navigationMenuView = fy6Var.a;
            navigationMenuView.setPadding(0, i2, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = fy6Var.a;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, ktbVar.a());
        d7b.b(fy6Var.b, ktbVar);
    }

    public final ColorStateList f(int i2) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i2, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = pq1.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.newleaf.app.android.victor.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i3 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = w;
        int[] iArr2 = FrameLayout.EMPTY_STATE_SET;
        int[] iArr3 = x;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateList.getColorForState(iArr3, defaultColor), i3, defaultColor});
    }

    public final InsetDrawable g(jw jwVar, ColorStateList colorStateList) {
        TypedArray typedArray = (TypedArray) jwVar.b;
        g96 g96Var = new g96(bh9.a(getContext(), typedArray.getResourceId(17, 0), typedArray.getResourceId(18, 0)).b());
        g96Var.n(colorStateList);
        return new InsetDrawable((Drawable) g96Var, typedArray.getDimensionPixelSize(22, 0), typedArray.getDimensionPixelSize(23, 0), typedArray.getDimensionPixelSize(21, 0), typedArray.getDimensionPixelSize(20, 0));
    }

    public i96 getBackHelper() {
        return this.t;
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.f1045i.e.j;
    }

    public int getDividerInsetEnd() {
        return this.f1045i.t;
    }

    public int getDividerInsetStart() {
        return this.f1045i.s;
    }

    public int getHeaderCount() {
        return this.f1045i.b.getChildCount();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f1045i.m;
    }

    public int getItemHorizontalPadding() {
        return this.f1045i.o;
    }

    public int getItemIconPadding() {
        return this.f1045i.q;
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f1045i.l;
    }

    public int getItemMaxLines() {
        return this.f1045i.y;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f1045i.k;
    }

    public int getItemVerticalPadding() {
        return this.f1045i.p;
    }

    @NonNull
    public Menu getMenu() {
        return this.f1044h;
    }

    public int getSubheaderInsetEnd() {
        return this.f1045i.v;
    }

    public int getSubheaderInsetStart() {
        return this.f1045i.u;
    }

    public final void h(int i2, int i3) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.LayoutParams)) {
            if ((this.p > 0 || this.q) && (getBackground() instanceof g96)) {
                int i4 = ((DrawerLayout.LayoutParams) getLayoutParams()).a;
                WeakHashMap weakHashMap = d7b.a;
                boolean z = Gravity.getAbsoluteGravity(i4, getLayoutDirection()) == 3;
                g96 g96Var = (g96) getBackground();
                s60 s60VarG = g96Var.a.a.g();
                s60VarG.c(this.p);
                if (z) {
                    s60VarG.e = new h0(0.0f);
                    s60VarG.f4094h = new h0(0.0f);
                } else {
                    s60VarG.f = new h0(0.0f);
                    s60VarG.g = new h0(0.0f);
                }
                bh9 bh9VarB = s60VarG.b();
                g96Var.setShapeAppearanceModel(bh9VarB);
                ai9 ai9Var = this.s;
                ai9Var.c = bh9VarB;
                ai9Var.c();
                ai9Var.a(this);
                ai9Var.d = new RectF(0.0f, 0.0f, i2, i3);
                ai9Var.c();
                ai9Var.a(this);
                ai9Var.b = true;
                ai9Var.a(this);
            }
        }
    }

    public final Pair i() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.LayoutParams)) {
            return new Pair((DrawerLayout) parent, (DrawerLayout.LayoutParams) layoutParams);
        }
        j2b.h("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
        return null;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ArrayList arrayList;
        super.onAttachedToWindow();
        lu0.x0(this);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            i93 i93Var = this.u;
            if (((p86) i93Var.b) != null) {
                DrawerLayout drawerLayout = (DrawerLayout) parent;
                iy6 iy6Var = this.v;
                if (iy6Var != null && (arrayList = drawerLayout.s) != null) {
                    arrayList.remove(iy6Var);
                }
                drawerLayout.a(iy6Var);
                if (DrawerLayout.k(this)) {
                    i93Var.S(true);
                }
            }
        }
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.m);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            iy6 iy6Var = this.v;
            if (iy6Var == null || (arrayList = drawerLayout.s) == null) {
                return;
            }
            arrayList.remove(iy6Var);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int i4 = this.j;
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), i4), 1073741824);
        } else if (mode == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f1044h.u(savedState.menuState);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.menuState = bundle;
        this.f1044h.w(bundle);
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        h(i2, i3);
    }

    public void setBottomInsetScrimEnabled(boolean z) {
        this.o = z;
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f1044h.findItem(menuItem.getItemId());
        if (menuItemFindItem == null) {
            zg0.p("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
        } else {
            this.f1045i.e.b((qh6) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i2) {
        fy6 fy6Var = this.f1045i;
        fy6Var.t = i2;
        fy6Var.e(false);
    }

    public void setDividerInsetStart(int i2) {
        fy6 fy6Var = this.f1045i;
        fy6Var.s = i2;
        fy6Var.e(false);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        lu0.t0(this, f);
    }

    public void setForceCompatClippingEnabled(boolean z) {
        ai9 ai9Var = this.s;
        if (z != ai9Var.a) {
            ai9Var.a = z;
            ai9Var.a(this);
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        fy6 fy6Var = this.f1045i;
        fy6Var.m = drawable;
        fy6Var.e(false);
    }

    public void setItemBackgroundResource(int i2) {
        setItemBackground(pq1.getDrawable(getContext(), i2));
    }

    public void setItemHorizontalPadding(int i2) {
        fy6 fy6Var = this.f1045i;
        fy6Var.o = i2;
        fy6Var.e(false);
    }

    public void setItemHorizontalPaddingResource(int i2) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i2);
        fy6 fy6Var = this.f1045i;
        fy6Var.o = dimensionPixelSize;
        fy6Var.e(false);
    }

    public void setItemIconPadding(int i2) {
        fy6 fy6Var = this.f1045i;
        fy6Var.q = i2;
        fy6Var.e(false);
    }

    public void setItemIconPaddingResource(int i2) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i2);
        fy6 fy6Var = this.f1045i;
        fy6Var.q = dimensionPixelSize;
        fy6Var.e(false);
    }

    public void setItemIconSize(int i2) {
        fy6 fy6Var = this.f1045i;
        if (fy6Var.r != i2) {
            fy6Var.r = i2;
            fy6Var.w = true;
            fy6Var.e(false);
        }
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        fy6 fy6Var = this.f1045i;
        fy6Var.l = colorStateList;
        fy6Var.e(false);
    }

    public void setItemMaxLines(int i2) {
        fy6 fy6Var = this.f1045i;
        fy6Var.y = i2;
        fy6Var.e(false);
    }

    public void setItemTextAppearance(int i2) {
        fy6 fy6Var = this.f1045i;
        fy6Var.f2810i = i2;
        fy6Var.e(false);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        fy6 fy6Var = this.f1045i;
        fy6Var.j = z;
        fy6Var.e(false);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        fy6 fy6Var = this.f1045i;
        fy6Var.k = colorStateList;
        fy6Var.e(false);
    }

    public void setItemVerticalPadding(int i2) {
        fy6 fy6Var = this.f1045i;
        fy6Var.p = i2;
        fy6Var.e(false);
    }

    public void setItemVerticalPaddingResource(int i2) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i2);
        fy6 fy6Var = this.f1045i;
        fy6Var.p = dimensionPixelSize;
        fy6Var.e(false);
    }

    @Override // android.view.View
    public void setOverScrollMode(int i2) {
        super.setOverScrollMode(i2);
        fy6 fy6Var = this.f1045i;
        if (fy6Var != null) {
            fy6Var.B = i2;
            NavigationMenuView navigationMenuView = fy6Var.a;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i2);
            }
        }
    }

    public void setSubheaderInsetEnd(int i2) {
        fy6 fy6Var = this.f1045i;
        fy6Var.v = i2;
        fy6Var.e(false);
    }

    public void setSubheaderInsetStart(int i2) {
        fy6 fy6Var = this.f1045i;
        fy6Var.u = i2;
        fy6Var.e(false);
    }

    public void setTopInsetScrimEnabled(boolean z) {
        this.n = z;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new d();

        @Nullable
        public Bundle menuState;

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.menuState = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeBundle(this.menuState);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public void setNavigationItemSelectedListener(@Nullable jy6 jy6Var) {
    }

    public void setCheckedItem(int i2) {
        MenuItem menuItemFindItem = this.f1044h.findItem(i2);
        if (menuItemFindItem != null) {
            this.f1045i.e.b((qh6) menuItemFindItem);
        }
    }

    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.newleaf.app.android.victor.R.attr.navigationViewStyle);
    }
}
