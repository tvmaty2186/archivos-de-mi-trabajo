package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2617sa extends ViewGroup {
    public static final int A01 = (int) (AbstractC2454px.A02 * 8.0f);
    public int A00;

    public C2617sa(C1027Hi c1027Hi) {
        super(c1027Hi);
        setMotionEventSplittingEnabled(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int childHeight = getPaddingTop();
        for (int childWidth = 0; childWidth < width; childWidth++) {
            View child = getChildAt(childWidth);
            int i7 = child.getMeasuredWidth();
            int yPos = child.getMeasuredHeight();
            int width = paddingLeft + i7;
            if (width > i6) {
                paddingLeft = getPaddingLeft();
                int width2 = this.A00;
                childHeight += width2;
            }
            int xPos = paddingLeft + i7;
            int width3 = childHeight + yPos;
            child.layout(paddingLeft, childHeight, xPos, width3);
            int width4 = A01;
            paddingLeft += width4 + i7;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int lines = (View.MeasureSpec.getSize(i2) - getPaddingLeft()) - getPaddingRight();
        int size = View.MeasureSpec.getSize(i3);
        int width = getPaddingTop();
        int i4 = size - width;
        int width2 = getPaddingBottom();
        int height = i4 - width2;
        int childWidth = getPaddingLeft();
        int iMax = 0;
        int childHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(height, Integer.MIN_VALUE);
        int width3 = getChildCount();
        int i5 = width3 > 0 ? 1 : 0;
        for (int lineHeight = 0; lineHeight < width; lineHeight++) {
            View childAt = getChildAt(lineHeight);
            int width4 = View.MeasureSpec.makeMeasureSpec(lines, Integer.MIN_VALUE);
            childAt.measure(width4, childHeightMeasureSpec);
            int xPos = childAt.getMeasuredWidth();
            int height2 = childAt.getMeasuredHeight();
            int width5 = A01;
            iMax = Math.max(iMax, height2 + width5);
            int width6 = childWidth + xPos;
            if (width6 > lines) {
                i5++;
                childWidth = getPaddingLeft();
            }
            int width7 = A01;
            childWidth += width7 + xPos;
        }
        this.A00 = iMax;
        int height3 = this.A00;
        int width8 = A01;
        setMeasuredDimension(lines, (height3 * i5) + width8);
    }
}
