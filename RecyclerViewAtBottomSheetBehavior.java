package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class RecyclerViewAtBottomSheetBehavior extends RecyclerView {
    public int a;
    public int b;
    public final int c;

    public RecyclerViewAtBottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.b = -1;
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getLayoutManager() != null && getLayoutManager().canScrollHorizontally()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            this.b = motionEvent.getPointerId(0);
            motionEvent.getX();
            this.a = (int) (motionEvent.getY() + 0.5f);
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (actionMasked == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.b);
            if (iFindPointerIndex < 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            motionEvent.getX(iFindPointerIndex);
            int y = ((int) (motionEvent.getY(iFindPointerIndex) + 0.5f)) - this.a;
            if (Math.abs(y) > this.c) {
                if (y <= 0 || canScrollVertically(-1)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        } else if (actionMasked == 3) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (actionMasked == 5) {
            this.b = motionEvent.getPointerId(actionIndex);
            motionEvent.getX(actionIndex);
            this.a = (int) (motionEvent.getY(actionIndex) + 0.5f);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public RecyclerViewAtBottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecyclerViewAtBottomSheetBehavior(Context context) {
        this(context, null);
    }
}
