package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools$SimplePool;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import defpackage.cr0;
import defpackage.d7b;
import defpackage.dv9;
import defpackage.e94;
import defpackage.ef8;
import defpackage.f4;
import defpackage.f94;
import defpackage.g96;
import defpackage.gcb;
import defpackage.ho;
import defpackage.i6a;
import defpackage.j2b;
import defpackage.j4;
import defpackage.j6a;
import defpackage.jna;
import defpackage.jr0;
import defpackage.jx6;
import defpackage.k4;
import defpackage.k6a;
import defpackage.l46;
import defpackage.l6a;
import defpackage.lb0;
import defpackage.lu0;
import defpackage.m6a;
import defpackage.mx1;
import defpackage.n03;
import defpackage.n38;
import defpackage.nk;
import defpackage.o53;
import defpackage.pe8;
import defpackage.pq1;
import defpackage.r6b;
import defpackage.t6b;
import defpackage.tv;
import defpackage.w34;
import defpackage.xb0;
import defpackage.yk7;
import defpackage.z18;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@gcb
public class TabLayout extends HorizontalScrollView {
    public static final n38 W = new n38(16);
    public final int A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public boolean H;
    public a I;
    public final TimeInterpolator J;
    public j6a K;
    public final ArrayList L;
    public l46 M;
    public ValueAnimator N;
    public ViewPager O;
    public PagerAdapter P;
    public mx1 Q;
    public m6a R;
    public i6a S;
    public boolean T;
    public int U;
    public final Pools$SimplePool V;
    public int a;
    public final ArrayList b;
    public b c;
    public final l6a d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1066i;
    public final int j;
    public final int k;
    public ColorStateList l;
    public ColorStateList m;
    public ColorStateList n;
    public Drawable o;
    public int p;
    public final PorterDuff.Mode q;
    public final float r;
    public final float s;
    public final int t;
    public int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public int z;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class TabView extends LinearLayout {
        public static final /* synthetic */ int l = 0;
        public b a;
        public TextView b;
        public ImageView c;
        public View d;
        public xb0 e;
        public View f;
        public TextView g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ImageView f1067h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Drawable f1068i;
        public int j;

        public TabView(Context context) {
            super(context);
            this.j = 2;
            d(context);
            int i2 = TabLayout.this.e;
            int i3 = TabLayout.this.f;
            int i4 = TabLayout.this.g;
            int i5 = TabLayout.this.f1065h;
            WeakHashMap weakHashMap = d7b.a;
            setPaddingRelative(i2, i3, i4, i5);
            setGravity(17);
            setOrientation(!TabLayout.this.D ? 1 : 0);
            setClickable(true);
            t6b.d(this, z18.b(getContext(), 1002));
        }

        @Nullable
        private xb0 getBadge() {
            return this.e;
        }

        @NonNull
        private xb0 getOrCreateBadge() {
            if (this.e == null) {
                this.e = new xb0(getContext(), null);
            }
            b();
            xb0 xb0Var = this.e;
            if (xb0Var != null) {
                return xb0Var;
            }
            j2b.h("Unable to create badge");
            return null;
        }

        public final void a() {
            if (this.e != null) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.d;
                if (view != null) {
                    xb0 xb0Var = this.e;
                    if (xb0Var != null) {
                        if (xb0Var.d() != null) {
                            xb0Var.d().setForeground(null);
                        } else {
                            view.getOverlay().remove(xb0Var);
                        }
                    }
                    this.d = null;
                }
            }
        }

        public final void b() {
            b bVar;
            if (this.e != null) {
                if (this.f != null) {
                    a();
                    return;
                }
                ImageView imageView = this.c;
                if (imageView != null && (bVar = this.a) != null && bVar.b != null) {
                    if (this.d == imageView) {
                        c(imageView);
                        return;
                    }
                    a();
                    ImageView imageView2 = this.c;
                    if (this.e == null || imageView2 == null) {
                        return;
                    }
                    setClipChildren(false);
                    setClipToPadding(false);
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                        viewGroup.setClipToPadding(false);
                    }
                    xb0 xb0Var = this.e;
                    Rect rect = new Rect();
                    imageView2.getDrawingRect(rect);
                    xb0Var.setBounds(rect);
                    xb0Var.i(imageView2, null);
                    if (xb0Var.d() != null) {
                        xb0Var.d().setForeground(xb0Var);
                    } else {
                        imageView2.getOverlay().add(xb0Var);
                    }
                    this.d = imageView2;
                    return;
                }
                TextView textView = this.b;
                if (textView == null || this.a == null) {
                    a();
                    return;
                }
                if (this.d == textView) {
                    c(textView);
                    return;
                }
                a();
                TextView textView2 = this.b;
                if (this.e == null || textView2 == null) {
                    return;
                }
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup2 = (ViewGroup) getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                xb0 xb0Var2 = this.e;
                Rect rect2 = new Rect();
                textView2.getDrawingRect(rect2);
                xb0Var2.setBounds(rect2);
                xb0Var2.i(textView2, null);
                if (xb0Var2.d() != null) {
                    xb0Var2.d().setForeground(xb0Var2);
                } else {
                    textView2.getOverlay().add(xb0Var2);
                }
                this.d = textView2;
            }
        }

        public final void c(View view) {
            xb0 xb0Var = this.e;
            if (xb0Var == null || view != this.d) {
                return;
            }
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            xb0Var.setBounds(rect);
            xb0Var.i(view, null);
        }

        public final void d(Context context) {
            GradientDrawable gradientDrawable;
            TabLayout tabLayout = TabLayout.this;
            int i2 = tabLayout.t;
            if (i2 != 0) {
                Drawable drawableP = jx6.p(context, i2);
                this.f1068i = drawableP;
                if (drawableP != null && drawableP.isStateful()) {
                    this.f1068i.setState(getDrawableState());
                }
            } else {
                this.f1068i = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            Drawable rippleDrawable = gradientDrawable2;
            if (tabLayout.n != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList colorStateListP = w34.p(tabLayout.n);
                boolean z = tabLayout.H;
                if (z) {
                    gradientDrawable = gradientDrawable2;
                    gradientDrawable = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListP, gradientDrawable, z ? null : gradientDrawable3);
            }
            WeakHashMap weakHashMap = d7b.a;
            setBackground(rippleDrawable);
            tabLayout.invalidate();
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f1068i;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f1068i.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public final void e() {
            int i2;
            ViewParent parent;
            b bVar = this.a;
            View view = bVar != null ? bVar.f : null;
            if (view != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(view);
                    }
                    View view2 = this.f;
                    if (view2 != null && (parent = view2.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f);
                    }
                    addView(view);
                }
                this.f = view;
                TextView textView = this.b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(R.id.text1);
                this.g = textView2;
                if (textView2 != null) {
                    this.j = textView2.getMaxLines();
                }
                this.f1067h = (ImageView) view.findViewById(R.id.icon);
            } else {
                View view3 = this.f;
                if (view3 != null) {
                    removeView(view3);
                    this.f = null;
                }
                this.g = null;
                this.f1067h = null;
            }
            if (this.f == null) {
                if (this.c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.newleaf.app.android.victor.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.c = imageView2;
                    addView(imageView2, 0);
                }
                if (this.b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.newleaf.app.android.victor.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.b = textView3;
                    addView(textView3);
                    this.j = this.b.getMaxLines();
                }
                TextView textView4 = this.b;
                TabLayout tabLayout = TabLayout.this;
                textView4.setTextAppearance(tabLayout.f1066i);
                if (!isSelected() || (i2 = tabLayout.k) == -1) {
                    this.b.setTextAppearance(tabLayout.j);
                } else {
                    this.b.setTextAppearance(i2);
                }
                ColorStateList colorStateList = tabLayout.l;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
                f(this.b, this.c, true);
                b();
                ImageView imageView3 = this.c;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new c(this, imageView3));
                }
                TextView textView5 = this.b;
                if (textView5 != null) {
                    textView5.addOnLayoutChangeListener(new c(this, textView5));
                }
            } else {
                TextView textView6 = this.g;
                if (textView6 != null || this.f1067h != null) {
                    f(textView6, this.f1067h, false);
                }
            }
            if (bVar == null || TextUtils.isEmpty(bVar.d)) {
                return;
            }
            setContentDescription(bVar.d);
        }

        public final void f(TextView textView, ImageView imageView, boolean z) {
            boolean z2;
            Drawable drawable;
            b bVar = this.a;
            Drawable drawableMutate = (bVar == null || (drawable = bVar.b) == null) ? null : drawable.mutate();
            TabLayout tabLayout = TabLayout.this;
            if (drawableMutate != null) {
                n03.h(drawableMutate, tabLayout.m);
                PorterDuff.Mode mode = tabLayout.q;
                if (mode != null) {
                    n03.i(drawableMutate, mode);
                }
            }
            b bVar2 = this.a;
            CharSequence charSequence = bVar2 != null ? bVar2.c : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (zIsEmpty) {
                    z2 = false;
                } else {
                    this.a.getClass();
                    z2 = true;
                }
                textView.setText(!zIsEmpty ? charSequence : null);
                textView.setVisibility(z2 ? 0 : 8);
                if (!zIsEmpty) {
                    setVisibility(0);
                }
            } else {
                z2 = false;
            }
            if (z && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iP = (z2 && imageView.getVisibility() == 0) ? (int) f94.p(8, getContext()) : 0;
                if (tabLayout.D) {
                    if (iP != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(iP);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iP != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iP;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            b bVar3 = this.a;
            CharSequence charSequence2 = bVar3 != null ? bVar3.d : null;
            if (zIsEmpty) {
                charSequence = charSequence2;
            }
            e94.M(this, charSequence);
        }

        public int getContentHeight() {
            View[] viewArr = {this.b, this.c, this.f};
            int iMax = 0;
            int iMin = 0;
            boolean z = false;
            for (int i2 = 0; i2 < 3; i2++) {
                View view = viewArr[i2];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.b, this.c, this.f};
            int iMax = 0;
            int iMin = 0;
            boolean z = false;
            for (int i2 = 0; i2 < 3; i2++) {
                View view = viewArr[i2];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z ? Math.max(iMax, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return iMax - iMin;
        }

        @Nullable
        public b getTab() {
            return this.a;
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            xb0 xb0Var = this.e;
            if (xb0Var != null && xb0Var.isVisible()) {
                accessibilityNodeInfo.setContentDescription(this.e.c());
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) k4.a(0, 1, this.a.e, 1, false, isSelected()).a);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) f4.g.a);
            }
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.newleaf.app.android.victor.R.string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i2, int i3) {
            int size = View.MeasureSpec.getSize(i2);
            int mode = View.MeasureSpec.getMode(i2);
            TabLayout tabLayout = TabLayout.this;
            int tabMaxWidth = tabLayout.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i2 = View.MeasureSpec.makeMeasureSpec(tabLayout.u, Integer.MIN_VALUE);
            }
            super.onMeasure(i2, i3);
            if (this.b != null) {
                float f = tabLayout.r;
                int i4 = this.j;
                ImageView imageView = this.c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = tabLayout.s;
                    }
                } else {
                    i4 = 1;
                }
                float textSize = this.b.getTextSize();
                int lineCount = this.b.getLineCount();
                int maxLines = this.b.getMaxLines();
                if (f != textSize || (maxLines >= 0 && i4 != maxLines)) {
                    if (tabLayout.C == 1 && f > textSize && lineCount == 1) {
                        Layout layout = this.b.getLayout();
                        if (layout == null) {
                            return;
                        }
                        if ((f / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    }
                    this.b.setTextSize(0, f);
                    this.b.setMaxLines(i4);
                    super.onMeasure(i2, i3);
                }
            }
        }

        @Override // android.view.View
        public final boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.a.b();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            isSelected();
            super.setSelected(z);
            TextView textView = this.b;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f;
            if (view != null) {
                view.setSelected(z);
            }
        }

        public void setTab(@Nullable b bVar) {
            if (bVar != this.a) {
                this.a = bVar;
                e();
                b bVar2 = this.a;
                setSelected(bVar2 != null && bVar2.a());
            }
        }
    }

    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_Design_TabLayout), attributeSet, i2);
        this.a = -1;
        this.b = new ArrayList();
        this.k = -1;
        this.p = 0;
        this.u = Integer.MAX_VALUE;
        this.F = -1;
        this.L = new ArrayList();
        this.V = new Pools$SimplePool(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        l6a l6aVar = new l6a(this, context2);
        this.d = l6aVar;
        super.addView(l6aVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayL = jna.L(context2, attributeSet, pe8.e0, i2, com.newleaf.app.android.victor.R.style.Widget_Design_TabLayout, 24);
        ColorStateList colorStateListH = nk.h(getBackground());
        if (colorStateListH != null) {
            g96 g96Var = new g96();
            g96Var.n(colorStateListH);
            g96Var.k(context2);
            WeakHashMap weakHashMap = d7b.a;
            g96Var.m(r6b.i(this));
            setBackground(g96Var);
        }
        setSelectedTabIndicator(jr0.q(context2, typedArrayL, 5));
        setSelectedTabIndicatorColor(typedArrayL.getColor(8, 0));
        l6aVar.b(typedArrayL.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayL.getInt(10, 0));
        setTabIndicatorAnimationMode(typedArrayL.getInt(7, 0));
        setTabIndicatorFullWidth(typedArrayL.getBoolean(9, true));
        int dimensionPixelSize = typedArrayL.getDimensionPixelSize(16, 0);
        this.f1065h = dimensionPixelSize;
        this.g = dimensionPixelSize;
        this.f = dimensionPixelSize;
        this.e = dimensionPixelSize;
        this.e = typedArrayL.getDimensionPixelSize(19, dimensionPixelSize);
        this.f = typedArrayL.getDimensionPixelSize(20, dimensionPixelSize);
        this.g = typedArrayL.getDimensionPixelSize(18, dimensionPixelSize);
        this.f1065h = typedArrayL.getDimensionPixelSize(17, dimensionPixelSize);
        if (tv.a0(context2, com.newleaf.app.android.victor.R.attr.isMaterial3Theme, false)) {
            this.f1066i = com.newleaf.app.android.victor.R.attr.textAppearanceTitleSmall;
        } else {
            this.f1066i = com.newleaf.app.android.victor.R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayL.getResourceId(24, com.newleaf.app.android.victor.R.style.TextAppearance_Design_Tab);
        this.j = resourceId;
        int[] iArr = ef8.z;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.r = dimensionPixelSize2;
            this.l = jr0.n(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayL.hasValue(22)) {
                this.k = typedArrayL.getResourceId(22, resourceId);
            }
            int i3 = this.k;
            int[] iArr2 = HorizontalScrollView.EMPTY_STATE_SET;
            int[] iArr3 = HorizontalScrollView.SELECTED_STATE_SET;
            if (i3 != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i3, iArr);
                try {
                    typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList colorStateListN = jr0.n(context2, typedArrayObtainStyledAttributes2, 3);
                    if (colorStateListN != null) {
                        this.l = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{colorStateListN.getColorForState(new int[]{R.attr.state_selected}, colorStateListN.getDefaultColor()), this.l.getDefaultColor()});
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th;
                }
            }
            if (typedArrayL.hasValue(25)) {
                this.l = jr0.n(context2, typedArrayL, 25);
            }
            if (typedArrayL.hasValue(23)) {
                this.l = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{typedArrayL.getColor(23, 0), this.l.getDefaultColor()});
            }
            this.m = jr0.n(context2, typedArrayL, 3);
            this.q = f94.D(typedArrayL.getInt(4, -1), null);
            this.n = jr0.n(context2, typedArrayL, 21);
            this.A = typedArrayL.getInt(6, 300);
            this.J = lb0.U(context2, com.newleaf.app.android.victor.R.attr.motionEasingEmphasizedInterpolator, ho.b);
            this.v = typedArrayL.getDimensionPixelSize(14, -1);
            this.w = typedArrayL.getDimensionPixelSize(13, -1);
            this.t = typedArrayL.getResourceId(0, 0);
            this.y = typedArrayL.getDimensionPixelSize(1, 0);
            this.C = typedArrayL.getInt(15, 1);
            this.z = typedArrayL.getInt(2, 0);
            this.D = typedArrayL.getBoolean(12, false);
            this.H = typedArrayL.getBoolean(26, false);
            typedArrayL.recycle();
            Resources resources = getResources();
            this.s = resources.getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.design_tab_text_size_2line);
            this.x = resources.getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.design_tab_scrollable_min_width);
            e();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = (b) arrayList.get(i2);
            if (bVar != null && bVar.b != null && !TextUtils.isEmpty(bVar.c)) {
                return !this.D ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i2 = this.v;
        if (i2 != -1) {
            return i2;
        }
        int i3 = this.C;
        if (i3 == 0 || i3 == 2) {
            return this.x;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i2) {
        l6a l6aVar = this.d;
        int childCount = l6aVar.getChildCount();
        if (i2 < childCount) {
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = l6aVar.getChildAt(i3);
                if ((i3 != i2 || childAt.isSelected()) && (i3 == i2 || !childAt.isSelected())) {
                    childAt.setSelected(i3 == i2);
                    childAt.setActivated(i3 == i2);
                } else {
                    childAt.setSelected(i3 == i2);
                    childAt.setActivated(i3 == i2);
                    if (childAt instanceof TabView) {
                        ((TabView) childAt).e();
                    }
                }
                i3++;
            }
        }
    }

    public final void a(j6a j6aVar) {
        ArrayList arrayList = this.L;
        if (arrayList.contains(j6aVar)) {
            return;
        }
        arrayList.add(j6aVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        c(view);
    }

    public final void b(b bVar, boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        if (bVar.g != this) {
            zg0.p("Tab belongs to a different TabLayout.");
            return;
        }
        bVar.e = size;
        arrayList.add(size, bVar);
        int size2 = arrayList.size();
        int i2 = -1;
        for (int i3 = size + 1; i3 < size2; i3++) {
            if (((b) arrayList.get(i3)).e == this.a) {
                i2 = i3;
            }
            ((b) arrayList.get(i3)).e = i3;
        }
        this.a = i2;
        TabView tabView = bVar.f1069h;
        tabView.setSelected(false);
        tabView.setActivated(false);
        int i4 = bVar.e;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.C == 1 && this.z == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.d.addView(tabView, i4, layoutParams);
        if (z) {
            bVar.b();
        }
    }

    public final void c(View view) {
        if (!(view instanceof TabItem)) {
            zg0.p("Only TabItem instances can be added to TabLayout");
            return;
        }
        TabItem tabItem = (TabItem) view;
        b bVarI = i();
        CharSequence charSequence = tabItem.a;
        if (charSequence != null) {
            if (TextUtils.isEmpty(bVarI.d) && !TextUtils.isEmpty(charSequence)) {
                bVarI.f1069h.setContentDescription(charSequence);
            }
            bVarI.c = charSequence;
            bVarI.c();
        }
        Drawable drawable = tabItem.b;
        if (drawable != null) {
            bVarI.b = drawable;
            TabLayout tabLayout = bVarI.g;
            if (tabLayout.z == 1 || tabLayout.C == 2) {
                tabLayout.p(true);
            }
            bVarI.c();
        }
        int i2 = tabItem.c;
        if (i2 != 0) {
            bVarI.f = LayoutInflater.from(bVarI.f1069h.getContext()).inflate(i2, (ViewGroup) bVarI.f1069h, false);
            bVarI.c();
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            bVarI.d = tabItem.getContentDescription();
            bVarI.c();
        }
        b(bVarI, this.b.isEmpty());
    }

    public final void d(int i2) {
        if (i2 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = d7b.a;
            if (isLaidOut()) {
                l6a l6aVar = this.d;
                int childCount = l6aVar.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    if (l6aVar.getChildAt(i3).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iF = f(0.0f, i2);
                if (scrollX != iF) {
                    g();
                    this.N.setIntValues(scrollX, iF);
                    this.N.start();
                }
                ValueAnimator valueAnimator = l6aVar.a;
                if (valueAnimator != null && valueAnimator.isRunning() && l6aVar.b.a != i2) {
                    l6aVar.a.cancel();
                }
                l6aVar.d(i2, this.A, true);
                return;
            }
        }
        n(i2, 0.0f, true, true, true);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    public final void e() {
        int i2 = this.C;
        int iMax = (i2 == 0 || i2 == 2) ? Math.max(0, this.y - this.e) : 0;
        WeakHashMap weakHashMap = d7b.a;
        l6a l6aVar = this.d;
        l6aVar.setPaddingRelative(iMax, 0, 0, 0);
        int i3 = this.C;
        if (i3 == 0) {
            int i4 = this.z;
            if (i4 == 0) {
                l6aVar.setGravity(8388611);
            } else if (i4 == 1) {
                l6aVar.setGravity(1);
            } else if (i4 == 2) {
                l6aVar.setGravity(8388611);
            }
        } else if (i3 == 1 || i3 == 2) {
            l6aVar.setGravity(1);
        }
        p(true);
    }

    public final int f(float f, int i2) {
        l6a l6aVar;
        View childAt;
        int i3 = this.C;
        if ((i3 != 0 && i3 != 2) || (childAt = (l6aVar = this.d).getChildAt(i2)) == null) {
            return 0;
        }
        int i4 = i2 + 1;
        View childAt2 = i4 < l6aVar.getChildCount() ? l6aVar.getChildAt(i4) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i5 = (int) ((width + width2) * 0.5f * f);
        WeakHashMap weakHashMap = d7b.a;
        return getLayoutDirection() == 0 ? left + i5 : left - i5;
    }

    public final void g() {
        if (this.N == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.N = valueAnimator;
            valueAnimator.setInterpolator(this.J);
            this.N.setDuration(this.A);
            this.N.addUpdateListener(new cr0(this, 8));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        b bVar = this.c;
        if (bVar != null) {
            return bVar.e;
        }
        return -1;
    }

    public int getTabCount() {
        return this.b.size();
    }

    public int getTabGravity() {
        return this.z;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.G;
    }

    public int getTabIndicatorGravity() {
        return this.B;
    }

    public int getTabMaxWidth() {
        return this.u;
    }

    public int getTabMode() {
        return this.C;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.n;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.o;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.l;
    }

    public final b h(int i2) {
        if (i2 < 0 || i2 >= getTabCount()) {
            return null;
        }
        return (b) this.b.get(i2);
    }

    public final b i() {
        b bVar = (b) W.e();
        if (bVar == null) {
            bVar = new b();
            bVar.e = -1;
        }
        bVar.g = this;
        Pools$SimplePool pools$SimplePool = this.V;
        TabView tabView = pools$SimplePool != null ? (TabView) pools$SimplePool.e() : null;
        if (tabView == null) {
            tabView = new TabView(getContext());
        }
        tabView.setTab(bVar);
        tabView.setFocusable(true);
        tabView.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(bVar.d)) {
            tabView.setContentDescription(bVar.c);
        } else {
            tabView.setContentDescription(bVar.d);
        }
        bVar.f1069h = tabView;
        return bVar;
    }

    public final void j() {
        int currentItem;
        k();
        PagerAdapter pagerAdapter = this.P;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i2 = 0; i2 < count; i2++) {
                b bVarI = i();
                CharSequence pageTitle = this.P.getPageTitle(i2);
                if (TextUtils.isEmpty(bVarI.d) && !TextUtils.isEmpty(pageTitle)) {
                    bVarI.f1069h.setContentDescription(pageTitle);
                }
                bVarI.c = pageTitle;
                bVarI.c();
                b(bVarI, false);
            }
            ViewPager viewPager = this.O;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            l(h(currentItem), true);
        }
    }

    public final void k() {
        l6a l6aVar = this.d;
        int childCount = l6aVar.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            TabView tabView = (TabView) l6aVar.getChildAt(childCount);
            l6aVar.removeViewAt(childCount);
            if (tabView != null) {
                tabView.setTab(null);
                tabView.setSelected(false);
                this.V.d(tabView);
            }
            requestLayout();
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            it.remove();
            bVar.g = null;
            bVar.f1069h = null;
            bVar.a = null;
            bVar.b = null;
            bVar.c = null;
            bVar.d = null;
            bVar.e = -1;
            bVar.f = null;
            W.d(bVar);
        }
        this.c = null;
    }

    public final void l(b bVar, boolean z) {
        TabLayout tabLayout;
        b bVar2 = this.c;
        ArrayList arrayList = this.L;
        if (bVar2 == bVar) {
            if (bVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((j6a) arrayList.get(size)).c(bVar);
                }
                d(bVar.e);
                return;
            }
            return;
        }
        int i2 = bVar != null ? bVar.e : -1;
        if (z) {
            if ((bVar2 == null || bVar2.e == -1) && i2 != -1) {
                tabLayout = this;
                tabLayout.n(i2, 0.0f, true, true, true);
            } else {
                tabLayout = this;
                tabLayout.d(i2);
            }
            if (i2 != -1) {
                tabLayout.setSelectedTabView(i2);
            }
        } else {
            tabLayout = this;
        }
        tabLayout.c = bVar;
        if (bVar2 != null && bVar2.g != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((j6a) arrayList.get(size2)).b(bVar2);
            }
        }
        if (bVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((j6a) arrayList.get(size3)).a(bVar);
            }
        }
    }

    public final void m(PagerAdapter pagerAdapter, boolean z) {
        mx1 mx1Var;
        PagerAdapter pagerAdapter2 = this.P;
        if (pagerAdapter2 != null && (mx1Var = this.Q) != null) {
            pagerAdapter2.unregisterDataSetObserver(mx1Var);
        }
        this.P = pagerAdapter;
        if (z && pagerAdapter != null) {
            if (this.Q == null) {
                this.Q = new mx1(this, 2);
            }
            pagerAdapter.registerDataSetObserver(this.Q);
        }
        j();
    }

    public final void n(int i2, float f, boolean z, boolean z2, boolean z3) {
        float f2 = i2 + f;
        int iRound = Math.round(f2);
        if (iRound >= 0) {
            l6a l6aVar = this.d;
            if (iRound >= l6aVar.getChildCount()) {
                return;
            }
            if (z2) {
                l6aVar.b.a = Math.round(f2);
                ValueAnimator valueAnimator = l6aVar.a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    l6aVar.a.cancel();
                }
                l6aVar.c(l6aVar.getChildAt(i2), l6aVar.getChildAt(i2 + 1), f);
            }
            ValueAnimator valueAnimator2 = this.N;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.N.cancel();
            }
            int iF = f(f, i2);
            int scrollX = getScrollX();
            boolean z4 = (i2 < getSelectedTabPosition() && iF >= scrollX) || (i2 > getSelectedTabPosition() && iF <= scrollX) || i2 == getSelectedTabPosition();
            WeakHashMap weakHashMap = d7b.a;
            if (getLayoutDirection() == 1) {
                z4 = (i2 < getSelectedTabPosition() && iF <= scrollX) || (i2 > getSelectedTabPosition() && iF >= scrollX) || i2 == getSelectedTabPosition();
            }
            if (z4 || this.U == 1 || z3) {
                if (i2 < 0) {
                    iF = 0;
                }
                scrollTo(iF, 0);
            }
            if (z) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void o(ViewPager viewPager, boolean z) {
        TabLayout tabLayout;
        ViewPager viewPager2 = this.O;
        if (viewPager2 != null) {
            m6a m6aVar = this.R;
            if (m6aVar != null) {
                viewPager2.removeOnPageChangeListener(m6aVar);
            }
            i6a i6aVar = this.S;
            if (i6aVar != null) {
                this.O.removeOnAdapterChangeListener(i6aVar);
            }
        }
        l46 l46Var = this.M;
        if (l46Var != null) {
            this.L.remove(l46Var);
            this.M = null;
        }
        if (viewPager != null) {
            this.O = viewPager;
            if (this.R == null) {
                this.R = new m6a(this);
            }
            m6a m6aVar2 = this.R;
            m6aVar2.c = 0;
            m6aVar2.b = 0;
            viewPager.addOnPageChangeListener(m6aVar2);
            l46 l46Var2 = new l46(viewPager, 2);
            this.M = l46Var2;
            a(l46Var2);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                m(adapter, true);
            }
            if (this.S == null) {
                this.S = new i6a(this);
            }
            i6a i6aVar2 = this.S;
            i6aVar2.a = true;
            viewPager.addOnAdapterChangeListener(i6aVar2);
            tabLayout = this;
            tabLayout.n(viewPager.getCurrentItem(), 0.0f, true, true, true);
        } else {
            tabLayout = this;
            tabLayout.O = null;
            tabLayout.m(null, false);
        }
        tabLayout.T = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lu0.x0(this);
        if (this.O == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                o((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.T) {
            setupWithViewPager(null);
            this.T = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        TabView tabView;
        Drawable drawable;
        int i2 = 0;
        while (true) {
            l6a l6aVar = this.d;
            if (i2 >= l6aVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = l6aVar.getChildAt(i2);
            if ((childAt instanceof TabView) && (drawable = (tabView = (TabView) childAt).f1068i) != null) {
                drawable.setBounds(tabView.getLeft(), tabView.getTop(), tabView.getRight(), tabView.getBottom());
                tabView.f1068i.draw(canvas);
            }
            i2++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) j4.a(1, getTabCount(), 1, false).a);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int iRound = Math.round(f94.p(getDefaultHeight(), getContext()));
        int mode = View.MeasureSpec.getMode(i3);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i3 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i3) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i2);
        if (View.MeasureSpec.getMode(i2) != 0) {
            int iP = this.w;
            if (iP <= 0) {
                iP = (int) (size - f94.p(56, getContext()));
            }
            this.u = iP;
        }
        super.onMeasure(i2, i3);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i4 = this.C;
            if (i4 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i4 != 1) {
                if (i4 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void p(boolean z) {
        int i2 = 0;
        while (true) {
            l6a l6aVar = this.d;
            if (i2 >= l6aVar.getChildCount()) {
                return;
            }
            View childAt = l6aVar.getChildAt(i2);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.C == 1 && this.z == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z) {
                childAt.requestLayout();
            }
            i2++;
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        lu0.t0(this, f);
    }

    public void setInlineLabel(boolean z) {
        if (this.D == z) {
            return;
        }
        this.D = z;
        int i2 = 0;
        while (true) {
            l6a l6aVar = this.d;
            if (i2 >= l6aVar.getChildCount()) {
                e();
                return;
            }
            View childAt = l6aVar.getChildAt(i2);
            if (childAt instanceof TabView) {
                TabView tabView = (TabView) childAt;
                tabView.setOrientation(!TabLayout.this.D ? 1 : 0);
                TextView textView = tabView.g;
                if (textView == null && tabView.f1067h == null) {
                    tabView.f(tabView.b, tabView.c, true);
                } else {
                    tabView.f(textView, tabView.f1067h, false);
                }
            }
            i2++;
        }
    }

    public void setInlineLabelResource(int i2) {
        setInlineLabel(getResources().getBoolean(i2));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable j6a j6aVar) {
        j6a j6aVar2 = this.K;
        if (j6aVar2 != null) {
            this.L.remove(j6aVar2);
        }
        this.K = j6aVar;
        if (j6aVar != null) {
            a(j6aVar);
        }
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        g();
        this.N.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.o = drawableMutate;
        int i2 = this.p;
        if (i2 != 0) {
            n03.g(drawableMutate, i2);
        } else {
            n03.h(drawableMutate, null);
        }
        int intrinsicHeight = this.F;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.o.getIntrinsicHeight();
        }
        this.d.b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i2) {
        this.p = i2;
        Drawable drawable = this.o;
        if (i2 != 0) {
            n03.g(drawable, i2);
        } else {
            n03.h(drawable, null);
        }
        p(false);
    }

    public void setSelectedTabIndicatorGravity(int i2) {
        if (this.B != i2) {
            this.B = i2;
            WeakHashMap weakHashMap = d7b.a;
            this.d.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i2) {
        this.F = i2;
        this.d.b(i2);
    }

    public void setTabGravity(int i2) {
        if (this.z != i2) {
            this.z = i2;
            e();
        }
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((b) arrayList.get(i2)).c();
            }
        }
    }

    public void setTabIconTintResource(int i2) {
        setTabIconTint(pq1.getColorStateList(getContext(), i2));
    }

    public void setTabIndicatorAnimationMode(int i2) {
        this.G = i2;
        if (i2 == 0) {
            this.I = new a();
            return;
        }
        if (i2 == 1) {
            this.I = new o53(0);
        } else if (i2 == 2) {
            this.I = new o53(1);
        } else {
            zg0.p(dv9.f(i2, " is not a valid TabIndicatorAnimationMode"));
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.E = z;
        int i2 = l6a.c;
        l6a l6aVar = this.d;
        l6aVar.a(l6aVar.b.getSelectedTabPosition());
        WeakHashMap weakHashMap = d7b.a;
        l6aVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i2) {
        if (i2 != this.C) {
            this.C = i2;
            e();
        }
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.n == colorStateList) {
            return;
        }
        this.n = colorStateList;
        int i2 = 0;
        while (true) {
            l6a l6aVar = this.d;
            if (i2 >= l6aVar.getChildCount()) {
                return;
            }
            View childAt = l6aVar.getChildAt(i2);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i3 = TabView.l;
                ((TabView) childAt).d(context);
            }
            i2++;
        }
    }

    public void setTabRippleColorResource(int i2) {
        setTabRippleColor(pq1.getColorStateList(getContext(), i2));
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((b) arrayList.get(i2)).c();
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter pagerAdapter) {
        m(pagerAdapter, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        int i2 = 0;
        while (true) {
            l6a l6aVar = this.d;
            if (i2 >= l6aVar.getChildCount()) {
                return;
            }
            View childAt = l6aVar.getChildAt(i2);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i3 = TabView.l;
                ((TabView) childAt).d(context);
            }
            i2++;
        }
    }

    public void setUnboundedRippleResource(int i2) {
        setUnboundedRipple(getResources().getBoolean(i2));
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        o(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i2) {
        c(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        c(view);
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable k6a k6aVar) {
        setOnTabSelectedListener((j6a) k6aVar);
    }

    public void setSelectedTabIndicator(int i2) {
        if (i2 != 0) {
            setSelectedTabIndicator(jx6.p(getContext(), i2));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.newleaf.app.android.victor.R.attr.tabStyle);
    }

    public TabLayout(Context context) {
        this(context, null);
    }
}
