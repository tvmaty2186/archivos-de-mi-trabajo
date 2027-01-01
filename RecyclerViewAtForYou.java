package com.newleaf.app.android.victor.hall.foryou.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.m09;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class RecyclerViewAtForYou extends RecyclerView {
    public boolean a;
    public int b;
    public int c;
    public final int d;
    public final m09 e;

    public RecyclerViewAtForYou(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = true;
        this.c = -1;
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        m09 m09Var = new m09();
        this.e = m09Var;
        m09Var.b(context, attributeSet, this);
        m09Var.f(16.0f);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            this.c = motionEvent.getPointerId(0);
            motionEvent.getX();
            this.b = (int) (motionEvent.getY() + 0.5f);
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (actionMasked == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.c);
            if (iFindPointerIndex < 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            motionEvent.getX(iFindPointerIndex);
            int y = ((int) (motionEvent.getY(iFindPointerIndex) + 0.5f)) - this.b;
            boolean zCanScrollVertically = canScrollVertically(-1);
            int i2 = this.d;
            if (zCanScrollVertically) {
                getParent().requestDisallowInterceptTouchEvent(Math.abs(y) > i2);
            } else {
                getParent().requestDisallowInterceptTouchEvent((-y) > i2);
            }
        } else if (actionMasked == 3) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (actionMasked == 5) {
            this.c = motionEvent.getPointerId(actionIndex);
            motionEvent.getX(actionIndex);
            this.b = (int) (motionEvent.getY(actionIndex) + 0.5f);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        m09 m09Var = this.e;
        if (m09Var != null) {
            canvas.saveLayer(m09Var.d, null, 31);
        }
        super.draw(canvas);
        if (m09Var != null) {
            m09Var.a(canvas);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        m09 m09Var = this.e;
        if (m09Var != null) {
            m09Var.c(i2, i3);
        }
    }

    public RecyclerViewAtForYou(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecyclerViewAtForYou(Context context) {
        this(context, null);
    }
}
