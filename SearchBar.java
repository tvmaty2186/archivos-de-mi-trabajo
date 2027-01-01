package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.newleaf.app.android.victor.R;
import defpackage.bh9;
import defpackage.d7b;
import defpackage.da8;
import defpackage.g96;
import defpackage.hh6;
import defpackage.jna;
import defpackage.jx6;
import defpackage.lb0;
import defpackage.lu0;
import defpackage.n03;
import defpackage.pe8;
import defpackage.r6b;
import defpackage.yk7;
import defpackage.yy5;
import defpackage.yzb;
import defpackage.zg0;
import defpackage.zk;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class SearchBar extends Toolbar {
    public static final /* synthetic */ int m0 = 0;
    public final TextView U;
    public final boolean V;
    public final boolean W;
    public final yy5 a0;
    public final Drawable b0;
    public final boolean c0;
    public final boolean d0;
    public View e0;
    public final Integer f0;
    public Drawable g0;
    public int h0;
    public boolean i0;
    public final g96 j0;
    public final AccessibilityManager k0;
    public final da8 l0;

    public SearchBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, R.style.Widget_Material3_SearchBar), attributeSet, i2);
        this.h0 = -1;
        this.l0 = new da8(this, 15);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") != null) {
                zg0.v("SearchBar does not support title. Use hint or text instead.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
                zg0.v("SearchBar does not support subtitle. Use hint or text instead.");
                throw null;
            }
        }
        Drawable drawableP = jx6.p(context2, getDefaultNavigationIconResource());
        this.b0 = drawableP;
        yy5 yy5Var = new yy5(16);
        new LinkedHashSet();
        new LinkedHashSet();
        new LinkedHashSet();
        this.a0 = yy5Var;
        TypedArray typedArrayL = jna.L(context2, attributeSet, pe8.V, i2, R.style.Widget_Material3_SearchBar, new int[0]);
        bh9 bh9VarB = bh9.d(context2, attributeSet, i2, R.style.Widget_Material3_SearchBar).b();
        int color = typedArrayL.getColor(3, 0);
        float dimension = typedArrayL.getDimension(6, 0.0f);
        this.W = typedArrayL.getBoolean(4, true);
        this.i0 = typedArrayL.getBoolean(5, true);
        boolean z = typedArrayL.getBoolean(8, false);
        this.d0 = typedArrayL.getBoolean(7, false);
        this.c0 = typedArrayL.getBoolean(12, true);
        if (typedArrayL.hasValue(9)) {
            this.f0 = Integer.valueOf(typedArrayL.getColor(9, -1));
        }
        int resourceId = typedArrayL.getResourceId(0, -1);
        String string = typedArrayL.getString(1);
        String string2 = typedArrayL.getString(2);
        float dimension2 = typedArrayL.getDimension(11, -1.0f);
        int color2 = typedArrayL.getColor(10, 0);
        typedArrayL.recycle();
        if (!z) {
            setNavigationIcon(getNavigationIcon() != null ? getNavigationIcon() : drawableP);
            setNavigationIconDecorative(true);
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_bar, this);
        this.V = true;
        TextView textView = (TextView) findViewById(R.id.open_search_bar_text_view);
        this.U = textView;
        WeakHashMap weakHashMap = d7b.a;
        r6b.s(this, dimension);
        if (resourceId != -1) {
            textView.setTextAppearance(resourceId);
        }
        setText(string);
        setHint(string2);
        if (getNavigationIcon() == null) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).setMarginStart(getResources().getDimensionPixelSize(R.dimen.m3_searchbar_text_margin_start_no_navigation_icon));
        }
        g96 g96Var = new g96(bh9VarB);
        this.j0 = g96Var;
        g96Var.k(getContext());
        this.j0.m(dimension);
        if (dimension2 >= 0.0f) {
            g96 g96Var2 = this.j0;
            g96Var2.t(dimension2);
            g96Var2.s(ColorStateList.valueOf(color2));
        }
        int iY = lb0.y(R.attr.colorControlHighlight, this);
        this.j0.n(ColorStateList.valueOf(color));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iY);
        g96 g96Var3 = this.j0;
        setBackground(new RippleDrawable(colorStateListValueOf, g96Var3, g96Var3));
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.k0 = accessibilityManager;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new zk(this, 7));
        }
    }

    private void setNavigationIconDecorative(boolean z) {
        ImageButton imageButtonT = yzb.t(this);
        if (imageButtonT == null) {
            return;
        }
        imageButtonT.setClickable(!z);
        imageButtonT.setFocusable(!z);
        Drawable background = imageButtonT.getBackground();
        if (background != null) {
            this.g0 = background;
        }
        imageButtonT.setBackgroundDrawable(z ? null : this.g0);
        x();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (this.V && this.e0 == null && !(view instanceof ActionMenuView)) {
            this.e0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i2, layoutParams);
    }

    @Nullable
    public View getCenterView() {
        return this.e0;
    }

    public float getCompatElevation() {
        g96 g96Var = this.j0;
        if (g96Var != null) {
            return g96Var.a.m;
        }
        WeakHashMap weakHashMap = d7b.a;
        return r6b.i(this);
    }

    public float getCornerSize() {
        return this.j0.i();
    }

    public int getDefaultMarginVerticalResource() {
        return R.dimen.m3_searchbar_margin_vertical;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_search_black_24;
    }

    @Nullable
    public CharSequence getHint() {
        return this.U.getHint();
    }

    public int getMenuResId() {
        return this.h0;
    }

    public int getStrokeColor() {
        return this.j0.a.d.getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.j0.a.j;
    }

    @NonNull
    public CharSequence getText() {
        return this.U.getText();
    }

    @NonNull
    public TextView getTextView() {
        return this.U;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int i2) {
        Menu menu = getMenu();
        boolean z = menu instanceof hh6;
        if (z) {
            ((hh6) menu).B();
        }
        super.m(i2);
        this.h0 = i2;
        if (z) {
            ((hh6) menu).A();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lu0.w0(this, this.j0);
        if (this.W && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i2 = marginLayoutParams.leftMargin;
            if (i2 == 0) {
                i2 = dimensionPixelSize;
            }
            marginLayoutParams.leftMargin = i2;
            int i3 = marginLayoutParams.topMargin;
            if (i3 == 0) {
                i3 = dimensionPixelSize2;
            }
            marginLayoutParams.topMargin = i3;
            int i4 = marginLayoutParams.rightMargin;
            if (i4 != 0) {
                dimensionPixelSize = i4;
            }
            marginLayoutParams.rightMargin = dimensionPixelSize;
            int i5 = marginLayoutParams.bottomMargin;
            if (i5 != 0) {
                dimensionPixelSize2 = i5;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize2;
        }
        y();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        View view = this.e0;
        if (view != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
            int i6 = measuredWidth + measuredWidth2;
            int measuredHeight = this.e0.getMeasuredHeight();
            int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
            int i7 = measuredHeight + measuredHeight2;
            View view2 = this.e0;
            WeakHashMap weakHashMap = d7b.a;
            if (getLayoutDirection() == 1) {
                view2.layout(getMeasuredWidth() - i6, measuredHeight2, getMeasuredWidth() - measuredWidth2, i7);
            } else {
                view2.layout(measuredWidth2, measuredHeight2, i6, i7);
            }
        }
        x();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        View view = this.e0;
        if (view != null) {
            view.measure(i2, i3);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setText(savedState.a);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.a = text == null ? null : text.toString();
        return savedState;
    }

    public void setCenterView(@Nullable View view) {
        View view2 = this.e0;
        if (view2 != null) {
            removeView(view2);
            this.e0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z) {
        this.i0 = z;
        y();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        g96 g96Var = this.j0;
        if (g96Var != null) {
            g96Var.m(f);
        }
    }

    public void setHint(@Nullable CharSequence charSequence) {
        this.U.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        int iY;
        if (this.c0 && drawable != null) {
            Integer num = this.f0;
            if (num != null) {
                iY = num.intValue();
            } else {
                iY = lb0.y(drawable == this.b0 ? R.attr.colorOnSurfaceVariant : R.attr.colorOnSurface, this);
            }
            drawable = drawable.mutate();
            n03.g(drawable, iY);
        }
        super.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.d0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z) {
        this.a0.getClass();
    }

    public void setStrokeColor(int i2) {
        if (getStrokeColor() != i2) {
            this.j0.s(ColorStateList.valueOf(i2));
        }
    }

    public void setStrokeWidth(float f) {
        if (getStrokeWidth() != f) {
            this.j0.t(f);
        }
    }

    public void setText(@Nullable CharSequence charSequence) {
        this.U.setText(charSequence);
    }

    public final void x() {
        int width;
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        int right = 0;
        boolean z = getLayoutDirection() == 1;
        ImageButton imageButtonT = yzb.t(this);
        if (imageButtonT == null || !imageButtonT.isClickable()) {
            width = 0;
        } else {
            width = z ? getWidth() - imageButtonT.getLeft() : imageButtonT.getRight();
        }
        ActionMenuView actionMenuViewS = yzb.s(this);
        if (actionMenuViewS != null) {
            right = z ? actionMenuViewS.getRight() : getWidth() - actionMenuViewS.getLeft();
        }
        float f = -(z ? right : width);
        if (!z) {
            width = right;
        }
        setHandwritingBoundsOffsets(f, 0.0f, -width, 0.0f);
    }

    public final void y() {
        if (getLayoutParams() instanceof AppBarLayout.LayoutParams) {
            AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) getLayoutParams();
            if (this.i0) {
                if (layoutParams.a == 0) {
                    layoutParams.a = 53;
                }
            } else if (layoutParams.a == 53) {
                layoutParams.a = 0;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {
        public boolean g;

        public ScrollingViewBehavior() {
            this.g = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            super.h(coordinatorLayout, view, view2);
            if (!this.g && (view2 instanceof AppBarLayout)) {
                this.g = true;
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setTargetElevation(0.0f);
            }
            return false;
        }

        public ScrollingViewBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.g = false;
        }
    }

    public void setHint(int i2) {
        this.U.setHint(i2);
    }

    public void setText(int i2) {
        this.U.setText(i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public String a;

        public SavedState(Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readString();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeString(this.a);
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public SearchBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchBarStyle);
    }
}
