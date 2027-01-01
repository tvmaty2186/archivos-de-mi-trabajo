package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.d7b;
import defpackage.e94;
import defpackage.ei6;
import defpackage.f4;
import defpackage.ho;
import defpackage.k4;
import defpackage.lb0;
import defpackage.n03;
import defpackage.pe8;
import defpackage.pq1;
import defpackage.px6;
import defpackage.qh;
import defpackage.qh6;
import defpackage.qx6;
import defpackage.sy0;
import defpackage.t57;
import defpackage.t6b;
import defpackage.w34;
import defpackage.xb0;
import defpackage.z18;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class NavigationBarItemView extends FrameLayout implements ei6 {
    public static final int[] G = {R.attr.state_checked};
    public static final t57 H;
    public static final qx6 I;
    public boolean A;
    public int B;
    public int C;
    public boolean D;
    public int E;
    public xb0 F;
    public boolean a;
    public ColorStateList b;
    public Drawable c;
    public int d;
    public int e;
    public int f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1041i;
    public int j;
    public boolean k;
    public final FrameLayout l;
    public final View m;
    public final ImageView n;
    public final ViewGroup o;
    public final TextView p;
    public final TextView q;
    public int r;
    public int s;
    public qh6 t;
    public ColorStateList u;
    public Drawable v;
    public Drawable w;
    public ValueAnimator x;
    public t57 y;
    public float z;

    static {
        int i2 = 13;
        H = new t57(i2);
        I = new qx6(i2);
    }

    public NavigationBarItemView(Context context) {
        super(context);
        this.a = false;
        this.r = -1;
        this.s = 0;
        this.y = H;
        this.z = 0.0f;
        this.A = false;
        this.B = 0;
        this.C = 0;
        this.D = false;
        this.E = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.l = (FrameLayout) findViewById(com.newleaf.app.android.victor.R.id.navigation_bar_item_icon_container);
        this.m = findViewById(com.newleaf.app.android.victor.R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(com.newleaf.app.android.victor.R.id.navigation_bar_item_icon_view);
        this.n = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.newleaf.app.android.victor.R.id.navigation_bar_item_labels_group);
        this.o = viewGroup;
        TextView textView = (TextView) findViewById(com.newleaf.app.android.victor.R.id.navigation_bar_item_small_label_view);
        this.p = textView;
        TextView textView2 = (TextView) findViewById(com.newleaf.app.android.victor.R.id.navigation_bar_item_large_label_view);
        this.q = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.e = viewGroup.getPaddingBottom();
        this.f = getResources().getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.m3_navigation_item_active_indicator_label_padding);
        WeakHashMap weakHashMap = d7b.a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new qh(this, 10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public static void f(TextView textView, int i2) {
        int iRound;
        textView.setTextAppearance(i2);
        Context context = textView.getContext();
        if (i2 == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, pe8.f0);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(0, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                int complexUnit = typedValue.getComplexUnit();
                int i3 = typedValue.data;
                iRound = complexUnit == 2 ? Math.round(TypedValue.complexToFloat(i3) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i3, context.getResources().getDisplayMetrics());
            } else {
                iRound = 0;
            }
        }
        if (iRound != 0) {
            textView.setTextSize(0, iRound);
        }
    }

    public static void g(View view, float f, float f2, int i2) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i2);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.l;
        return frameLayout != null ? frameLayout : this.n;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i2 = 0;
        for (int i3 = 0; i3 < iIndexOfChild; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i2++;
            }
        }
        return i2;
    }

    private int getSuggestedIconHeight() {
        return getIconOrContainer().getMeasuredHeight() + ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin;
    }

    private int getSuggestedIconWidth() {
        xb0 xb0Var = this.F;
        int minimumWidth = xb0Var == null ? 0 : xb0Var.getMinimumWidth() - this.F.e.b.horizontalOffsetWithoutText.intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.n.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void h(View view, int i2, int i3) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i2;
        layoutParams.bottomMargin = i2;
        layoutParams.gravity = i3;
        view.setLayoutParams(layoutParams);
    }

    public static void j(int i2, View view) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i2);
    }

    public final void a(float f, float f2) {
        this.g = f - f2;
        this.f1040h = (f2 * 1.0f) / f;
        this.f1041i = (f * 1.0f) / f2;
    }

    public final void b() {
        qh6 qh6Var = this.t;
        if (qh6Var != null) {
            setChecked(qh6Var.isChecked());
        }
    }

    @Override // defpackage.ei6
    public final void c(qh6 qh6Var) {
        this.t = qh6Var;
        setCheckable(qh6Var.isCheckable());
        setChecked(qh6Var.isChecked());
        setEnabled(qh6Var.isEnabled());
        setIcon(qh6Var.getIcon());
        setTitle(qh6Var.e);
        setId(qh6Var.a);
        if (!TextUtils.isEmpty(qh6Var.q)) {
            setContentDescription(qh6Var.q);
        }
        e94.M(this, !TextUtils.isEmpty(qh6Var.r) ? qh6Var.r : qh6Var.e);
        setVisibility(qh6Var.isVisible() ? 0 : 8);
        this.a = true;
    }

    public final void d() {
        Drawable rippleDrawable = this.c;
        ColorStateList colorStateList = this.b;
        FrameLayout frameLayout = this.l;
        RippleDrawable rippleDrawable2 = null;
        boolean z = true;
        if (colorStateList != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.A && getActiveIndicatorDrawable() != null && frameLayout != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(w34.I(this.b), null, activeIndicatorDrawable);
                z = false;
            } else if (rippleDrawable == null) {
                rippleDrawable = new RippleDrawable(w34.p(this.b), null, null);
            }
        }
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            frameLayout.setForeground(rippleDrawable2);
        }
        WeakHashMap weakHashMap = d7b.a;
        setBackground(rippleDrawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.l;
        if (frameLayout != null && this.A) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(float f, float f2) {
        View view = this.m;
        if (view != null) {
            t57 t57Var = this.y;
            t57Var.getClass();
            view.setScaleX(ho.a(0.4f, 1.0f, f));
            view.setScaleY(t57Var.b(f, f2));
            view.setAlpha(ho.b(0.0f, 1.0f, f2 == 0.0f ? 0.8f : 0.0f, f2 == 0.0f ? 1.0f : 0.2f, f));
        }
        this.z = f;
    }

    @Nullable
    public Drawable getActiveIndicatorDrawable() {
        View view = this.m;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    @Nullable
    public xb0 getBadge() {
        return this.F;
    }

    public int getItemBackgroundResId() {
        return com.newleaf.app.android.victor.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // defpackage.ei6
    @Nullable
    public qh6 getItemData() {
        return this.t;
    }

    public int getItemDefaultMarginResId() {
        return com.newleaf.app.android.victor.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.r;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.o;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + (viewGroup.getVisibility() == 0 ? this.f : 0) + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.o;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    public final void i(int i2) {
        View view = this.m;
        if (view == null || i2 <= 0) {
            return;
        }
        int iMin = Math.min(this.B, i2 - (this.E * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.D && this.j == 2) ? iMin : this.C;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i2 + 1);
        qh6 qh6Var = this.t;
        if (qh6Var != null && qh6Var.isCheckable() && this.t.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, G);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xb0 xb0Var = this.F;
        if (xb0Var != null && xb0Var.isVisible()) {
            qh6 qh6Var = this.t;
            CharSequence charSequence = qh6Var.e;
            if (!TextUtils.isEmpty(qh6Var.q)) {
                charSequence = this.t.q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.F.c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) k4.a(0, 1, getItemVisiblePosition(), 1, false, isSelected()).a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) f4.g.a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.newleaf.app.android.victor.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        post(new sy0((Object) this, i2, 3));
    }

    public void setActiveIndicatorDrawable(@Nullable Drawable drawable) {
        View view = this.m;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        d();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.A = z;
        d();
        View view = this.m;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i2) {
        this.C = i2;
        i(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i2) {
        if (this.f != i2) {
            this.f = i2;
            b();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i2) {
        this.E = i2;
        i(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.D = z;
    }

    public void setActiveIndicatorWidth(int i2) {
        this.B = i2;
        i(getWidth());
    }

    public void setBadge(@NonNull xb0 xb0Var) {
        xb0 xb0Var2 = this.F;
        if (xb0Var2 == xb0Var) {
            return;
        }
        ImageView imageView = this.n;
        if (xb0Var2 != null && imageView != null && xb0Var2 != null) {
            setClipChildren(true);
            setClipToPadding(true);
            xb0 xb0Var3 = this.F;
            if (xb0Var3 != null) {
                if (xb0Var3.d() != null) {
                    xb0Var3.d().setForeground(null);
                } else {
                    imageView.getOverlay().remove(xb0Var3);
                }
            }
            this.F = null;
        }
        this.F = xb0Var;
        if (imageView == null || xb0Var == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        xb0 xb0Var4 = this.F;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        xb0Var4.setBounds(rect);
        xb0Var4.i(imageView, null);
        if (xb0Var4.d() != null) {
            xb0Var4.d().setForeground(xb0Var4);
        } else {
            imageView.getOverlay().add(xb0Var4);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0095  */
    public void setChecked(boolean z) {
        TextView textView = this.q;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.p;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        float f = z ? 1.0f : 0.0f;
        if (this.A && this.a) {
            WeakHashMap weakHashMap = d7b.a;
            if (isAttachedToWindow()) {
                ValueAnimator valueAnimator = this.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.x = null;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.z, f);
                this.x = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new px6(this, f));
                this.x.setInterpolator(lb0.U(getContext(), com.newleaf.app.android.victor.R.attr.motionEasingEmphasizedInterpolator, ho.b));
                this.x.setDuration(lb0.T(getContext(), com.newleaf.app.android.victor.R.attr.motionDurationLong2, getResources().getInteger(com.newleaf.app.android.victor.R.integer.material_motion_duration_long_1)));
                this.x.start();
            } else {
                e(f, f);
            }
        } else {
            e(f, f);
        }
        int i2 = this.j;
        ViewGroup viewGroup = this.o;
        if (i2 != -1) {
            if (i2 == 0) {
                if (z) {
                    h(getIconOrContainer(), this.d, 49);
                    j(this.e, viewGroup);
                    textView.setVisibility(0);
                } else {
                    h(getIconOrContainer(), this.d, 17);
                    j(0, viewGroup);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i2 == 1) {
                j(this.e, viewGroup);
                if (z) {
                    h(getIconOrContainer(), (int) (this.d + this.g), 49);
                    g(textView, 1.0f, 1.0f, 0);
                    float f2 = this.f1040h;
                    g(textView2, f2, f2, 4);
                } else {
                    h(getIconOrContainer(), this.d, 49);
                    float f3 = this.f1041i;
                    g(textView, f3, f3, 4);
                    g(textView2, 1.0f, 1.0f, 0);
                }
            } else if (i2 == 2) {
                h(getIconOrContainer(), this.d, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.k) {
            if (z) {
                h(getIconOrContainer(), this.d, 49);
                j(this.e, viewGroup);
                textView.setVisibility(0);
            } else {
                h(getIconOrContainer(), this.d, 17);
                j(0, viewGroup);
                textView.setVisibility(4);
            }
            textView2.setVisibility(4);
        } else {
            j(this.e, viewGroup);
            if (z) {
                h(getIconOrContainer(), (int) (this.d + this.g), 49);
                g(textView, 1.0f, 1.0f, 0);
                float f4 = this.f1040h;
                g(textView2, f4, f4, 4);
            } else {
                h(getIconOrContainer(), this.d, 49);
                float f5 = this.f1041i;
                g(textView, f5, f5, 4);
                g(textView2, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.p.setEnabled(z);
        this.q.setEnabled(z);
        this.n.setEnabled(z);
        if (!z) {
            WeakHashMap weakHashMap = d7b.a;
            t6b.d(this, null);
        } else {
            PointerIcon pointerIconB = z18.b(getContext(), 1002);
            WeakHashMap weakHashMap2 = d7b.a;
            t6b.d(this, pointerIconB);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable == this.v) {
            return;
        }
        this.v = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.w = drawable;
            ColorStateList colorStateList = this.u;
            if (colorStateList != null) {
                n03.h(drawable, colorStateList);
            }
        }
        this.n.setImageDrawable(drawable);
    }

    public void setIconSize(int i2) {
        ImageView imageView = this.n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = i2;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        this.u = colorStateList;
        if (this.t == null || (drawable = this.w) == null) {
            return;
        }
        n03.h(drawable, colorStateList);
        this.w.invalidateSelf();
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.c = drawable;
        d();
    }

    public void setItemPaddingBottom(int i2) {
        if (this.e != i2) {
            this.e = i2;
            b();
        }
    }

    public void setItemPaddingTop(int i2) {
        if (this.d != i2) {
            this.d = i2;
            b();
        }
    }

    public void setItemPosition(int i2) {
        this.r = i2;
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.b = colorStateList;
        d();
    }

    public void setLabelVisibilityMode(int i2) {
        if (this.j != i2) {
            this.j = i2;
            if (this.D && i2 == 2) {
                this.y = I;
            } else {
                this.y = H;
            }
            i(getWidth());
            b();
        }
    }

    public void setShifting(boolean z) {
        if (this.k != z) {
            this.k = z;
            b();
        }
    }

    public void setTextAppearanceActive(int i2) {
        this.s = i2;
        TextView textView = this.q;
        f(textView, i2);
        a(this.p.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z) {
        setTextAppearanceActive(this.s);
        TextView textView = this.q;
        textView.setTypeface(textView.getTypeface(), z ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i2) {
        TextView textView = this.p;
        f(textView, i2);
        a(textView.getTextSize(), this.q.getTextSize());
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.p.setTextColor(colorStateList);
            this.q.setTextColor(colorStateList);
        }
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.p.setText(charSequence);
        this.q.setText(charSequence);
        qh6 qh6Var = this.t;
        if (qh6Var == null || TextUtils.isEmpty(qh6Var.q)) {
            setContentDescription(charSequence);
        }
        qh6 qh6Var2 = this.t;
        if (qh6Var2 != null && !TextUtils.isEmpty(qh6Var2.r)) {
            charSequence = this.t.r;
        }
        e94.M(this, charSequence);
    }

    public void setItemBackground(int i2) {
        setItemBackground(i2 == 0 ? null : pq1.getDrawable(getContext(), i2));
    }
}
