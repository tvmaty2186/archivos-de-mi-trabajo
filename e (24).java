package io.bidmachine.rendering.internal.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import defpackage.c3c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends RelativeLayout {
    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        Integer numValueOf;
        int size = (View.MeasureSpec.getSize(i2) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i3) - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams instanceof c3c) {
                c3c c3cVar = (c3c) layoutParams;
                float f = c3cVar.c;
                Integer numValueOf2 = null;
                if (f > 0.0f && f < 1.0f) {
                    int i5 = c3cVar.a;
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (i5 <= 0) {
                        if (i5 == -1) {
                            i5 = size;
                        } else if (i5 == -2) {
                            i5 = measuredWidth;
                        } else {
                            numValueOf = null;
                        }
                        if (i5 == 0) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(Math.round(i5 * f));
                        }
                    } else if (i5 == 0) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(Math.round(i5 * f));
                    }
                    if (numValueOf != null) {
                        ((RelativeLayout.LayoutParams) c3cVar).width = numValueOf.intValue();
                    }
                }
                float f2 = c3cVar.d;
                if (f2 > 0.0f && f2 < 1.0f) {
                    int i6 = c3cVar.b;
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (i6 <= 0) {
                        if (i6 == -1) {
                            i6 = size2;
                        } else if (i6 == -2) {
                            i6 = measuredHeight;
                        }
                        if (i6 != 0) {
                            numValueOf2 = Integer.valueOf(Math.round(i6 * f2));
                        }
                    } else if (i6 != 0) {
                        numValueOf2 = Integer.valueOf(Math.round(i6 * f2));
                    }
                    if (numValueOf2 != null) {
                        ((RelativeLayout.LayoutParams) c3cVar).height = numValueOf2.intValue();
                    }
                }
            }
        }
        super.onMeasure(i2, i3);
    }
}
