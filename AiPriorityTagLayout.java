package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.re8;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR*\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/AiPriorityTagLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "value", "a", "Z", "getOverflowEnabled", "()Z", "setOverflowEnabled", "(Z)V", "overflowEnabled", "b", "I", "getPriorityViewId", "()I", "setPriorityViewId", "(I)V", "priorityViewId", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AiPriorityTagLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean overflowEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int priorityViewId;
    public boolean c;
    public View d;
    public final LinkedHashMap e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiPriorityTagLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.priorityViewId = -1;
        this.e = new LinkedHashMap();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.b, i2, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            setOverflowEnabled(typedArrayObtainStyledAttributes.getBoolean(0, false));
            setPriorityViewId(typedArrayObtainStyledAttributes.getResourceId(1, -1));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final boolean a(int i2) {
        if (getShowDividers() == 0) {
            return false;
        }
        if (i2 == getChildCount()) {
            return (getShowDividers() & 4) != 0;
        }
        for (int i3 = i2 - 1; -1 < i3; i3--) {
            if (getChildAt(i3).getVisibility() != 8) {
                return (getShowDividers() & 2) != 0;
            }
        }
        return (getShowDividers() & 1) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i2, int i3) {
        arrayList.getClass();
        if (!this.c) {
            super.addFocusables(arrayList, i2, i3);
            return;
        }
        View view = this.d;
        if (view != null) {
            view.addFocusables(arrayList, i2, i3);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (!this.c || view == this.d) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public final boolean getOverflowEnabled() {
        return this.overflowEnabled;
    }

    public final int getPriorityViewId() {
        return this.priorityViewId;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.c) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        AiPriorityTagLayout aiPriorityTagLayout;
        View view = this.d;
        if (!this.c || view == null) {
            aiPriorityTagLayout = this;
            super.onLayout(z, i2, i3, i4, i5);
        } else {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt != view) {
                    childAt.layout(0, 0, 0, 0);
                }
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            int width = getLayoutDirection() == 1 ? ((getWidth() - getPaddingRight()) - layoutParams2.rightMargin) - view.getMeasuredWidth() : getPaddingLeft() + layoutParams2.leftMargin;
            int gravity = layoutParams2.gravity;
            if (gravity < 0) {
                gravity = getGravity();
            }
            int height = ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams2.topMargin) - layoutParams2.bottomMargin) - view.getMeasuredHeight();
            int paddingTop = getPaddingTop() + layoutParams2.topMargin;
            int i7 = gravity & 112;
            if (i7 == 16) {
                height /= 2;
            } else if (i7 != 80) {
                height = 0;
            }
            int i8 = paddingTop + height;
            view.layout(width, i8, view.getMeasuredWidth() + width, view.getMeasuredHeight() + i8);
            aiPriorityTagLayout = this;
        }
        int childCount2 = aiPriorityTagLayout.getChildCount();
        for (int i9 = 0; i9 < childCount2; i9++) {
            View childAt2 = aiPriorityTagLayout.getChildAt(i9);
            boolean z2 = aiPriorityTagLayout.c;
            LinkedHashMap linkedHashMap = aiPriorityTagLayout.e;
            if (!z2 || childAt2 == aiPriorityTagLayout.d || childAt2.getVisibility() == 8) {
                childAt2.getClass();
                Integer num = (Integer) linkedHashMap.remove(childAt2);
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (childAt2.getImportantForAccessibility() == 4) {
                        childAt2.setImportantForAccessibility(iIntValue);
                    }
                }
            } else {
                if (!linkedHashMap.containsKey(childAt2)) {
                    linkedHashMap.put(childAt2, Integer.valueOf(childAt2.getImportantForAccessibility()));
                }
                childAt2.setImportantForAccessibility(4);
                if (childAt2.hasFocus()) {
                    childAt2.clearFocus();
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        this.d = null;
        this.c = false;
        if (this.overflowEnabled && getOrientation() == 0 && this.priorityViewId != -1 && View.MeasureSpec.getMode(i2) != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getId() == this.priorityViewId && childAt.getVisibility() == 0) {
                    this.d = childAt;
                    break;
                }
            }
            if (this.d != null) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                Drawable dividerDrawable = getDividerDrawable();
                if (dividerDrawable != null) {
                    int intrinsicWidth = dividerDrawable.getIntrinsicWidth();
                    if (intrinsicWidth < 0) {
                        intrinsicWidth = 0;
                    }
                    i4 = intrinsicWidth;
                } else {
                    i4 = 0;
                }
                int paddingRight = getPaddingRight() + getPaddingLeft();
                int childCount2 = getChildCount();
                int i6 = paddingRight;
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = getChildAt(i7);
                    if (childAt2.getVisibility() != 8) {
                        measureChildWithMargins(childAt2, iMakeMeasureSpec, 0, i3, 0);
                        ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                        layoutParams.getClass();
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        int measuredWidth = childAt2.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin + i6;
                        if (a(i7)) {
                            measuredWidth += i4;
                        }
                        i6 = measuredWidth;
                    }
                }
                if (a(getChildCount())) {
                    i6 += i4;
                }
                this.c = i6 > View.MeasureSpec.getSize(i2);
            }
        }
        View view = this.d;
        if (!this.c || view == null) {
            super.onMeasure(i2, i3);
            return;
        }
        measureChildWithMargins(view, i2, 0, i3, 0);
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        layoutParams3.getClass();
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getSuggestedMinimumWidth(), view.getMeasuredWidth() + getPaddingRight() + getPaddingLeft() + layoutParams4.leftMargin + layoutParams4.rightMargin), i2, view.getMeasuredState()), View.resolveSizeAndState(Math.max(getSuggestedMinimumHeight(), view.getMeasuredHeight() + getPaddingBottom() + getPaddingTop() + layoutParams4.topMargin + layoutParams4.bottomMargin), i3, view.getMeasuredState() << 16));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        view.getClass();
        Integer num = (Integer) this.e.remove(view);
        if (num != null) {
            int iIntValue = num.intValue();
            if (view.getImportantForAccessibility() == 4) {
                view.setImportantForAccessibility(iIntValue);
            }
        }
        super.onViewRemoved(view);
    }

    public final void setOverflowEnabled(boolean z) {
        if (this.overflowEnabled != z) {
            this.overflowEnabled = z;
            requestLayout();
        }
    }

    public final void setPriorityViewId(int i2) {
        if (this.priorityViewId != i2) {
            this.priorityViewId = i2;
            requestLayout();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiPriorityTagLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiPriorityTagLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ AiPriorityTagLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
