package com.newleaf.app.android.victor.hall;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.tabs.TabLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.a46;
import defpackage.l2c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/hall/MainBottomTabView;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainBottomTabView extends TabLayout {
    public boolean a0;

    public /* synthetic */ MainBottomTabView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.tabStyle : i2);
    }

    public static int r(RewardTabStyle rewardTabStyle) {
        rewardTabStyle.getClass();
        int i2 = a46.$EnumSwitchMapping$0[rewardTabStyle.ordinal()];
        if (i2 == 1) {
            return R.drawable.main_select_main_earnreward_vip;
        }
        if (i2 == 2) {
            return R.drawable.icon_tab_earn_reward_night_split;
        }
        if (i2 == 3) {
            return R.drawable.main_select_main_earnreward_night;
        }
        l2c.g();
        return 0;
    }

    @Override // com.google.android.material.tabs.TabLayout, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        try {
            if (this.a0 && q()) {
                super.onMeasure(i2, i3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean q() {
        boolean z;
        View childAt = getChildAt(0);
        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup == null) {
            return false;
        }
        int childCount = viewGroup.getChildCount();
        int measuredWidth = (getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
        if (childCount <= 0 || measuredWidth <= 0) {
            return false;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_tab_overlap);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_selected_expansion);
        int i2 = childCount - 1;
        int i3 = (dimensionPixelSize * i2) + measuredWidth;
        int i4 = i3 / childCount;
        int i5 = i3 % childCount;
        int i6 = 0;
        boolean z2 = false;
        while (i6 < childCount) {
            View childAt2 = viewGroup.getChildAt(i6);
            ViewGroup viewGroup2 = childAt2 instanceof ViewGroup ? (ViewGroup) childAt2 : null;
            if (viewGroup2 != null) {
                int i7 = (i6 < i5 ? 1 : 0) + i4;
                ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    int i8 = i6 < i2 ? -dimensionPixelSize : 0;
                    if (layoutParams2.width != i7 || layoutParams2.weight != 0.0f || layoutParams2.getMarginEnd() != i8) {
                        layoutParams2.width = i7;
                        layoutParams2.weight = 0.0f;
                        layoutParams2.setMarginEnd(i8);
                        viewGroup2.setLayoutParams(layoutParams2);
                        z2 = true;
                    }
                }
                View viewFindViewById = viewGroup2.findViewById(R.id.v_selected_background);
                if (viewFindViewById != null) {
                    ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
                    ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
                    if (layoutParams4 != null) {
                        int i9 = (dimensionPixelSize2 * 2) + i7;
                        if (((ViewGroup.MarginLayoutParams) layoutParams4).width == i9 && ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin == 0 && ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin == 0 && ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin == 0 && ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin == 0) {
                            z = z2;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams4).width = i9;
                            layoutParams4.setMargins(0, 0, 0, 0);
                            viewFindViewById.setLayoutParams(layoutParams4);
                            z = true;
                        }
                        z2 = z;
                    }
                }
            }
            i6++;
        }
        return z2;
    }

    public final void s() {
        setClipToPadding(!this.a0);
        View childAt = getChildAt(0);
        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup == null) {
            return;
        }
        int dimensionPixelSize = this.a0 ? getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_horizontal_padding) : 0;
        int dimensionPixelSize2 = this.a0 ? getResources().getDimensionPixelSize(R.dimen.main_bottom_navigation_floating_vertical_padding) : 0;
        viewGroup.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        viewGroup.setClipChildren(!this.a0);
        viewGroup.setClipToPadding(!this.a0);
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = viewGroup.getChildAt(i2);
            ViewGroup viewGroup2 = childAt2 instanceof ViewGroup ? (ViewGroup) childAt2 : null;
            if (viewGroup2 != null) {
                viewGroup2.setClipChildren(!this.a0);
                viewGroup2.setClipToPadding(!this.a0);
                if (this.a0) {
                    viewGroup2.setPadding(0, viewGroup2.getPaddingTop(), 0, viewGroup2.getPaddingBottom());
                }
            }
        }
        if (this.a0) {
            requestLayout();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainBottomTabView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainBottomTabView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainBottomTabView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
