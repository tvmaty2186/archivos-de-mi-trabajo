package com.newleaf.app.android.victor.hall.foryou.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ForYouPlayListRecyclerView extends RecyclerView {
    public int a;
    public int b;
    public int c;
    public final int d;
    public final float e;
    public final Paint f;

    public ForYouPlayListRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.c = -1;
        Paint paint = new Paint(1);
        this.f = paint;
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.e = TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics());
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.dispatchDraw(canvas);
        Paint paint = this.f;
        if (paint.getShader() != null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            this.c = motionEvent.getPointerId(0);
            this.a = Math.round(motionEvent.getX());
            this.b = Math.round(motionEvent.getY());
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (actionMasked == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.c = -1;
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.c);
            if (iFindPointerIndex >= 0) {
                int iRound = Math.round(motionEvent.getX(iFindPointerIndex)) - this.a;
                int iRound2 = Math.round(motionEvent.getY(iFindPointerIndex)) - this.b;
                int iAbs = Math.abs(iRound);
                int i2 = this.d;
                if (iAbs > i2 || Math.abs(iRound2) > i2) {
                    getParent().requestDisallowInterceptTouchEvent(Math.abs(iRound) >= Math.abs(iRound2));
                }
            }
        } else if (actionMasked == 3) {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.c = -1;
        } else if (actionMasked == 5) {
            this.c = motionEvent.getPointerId(actionIndex);
            this.a = Math.round(motionEvent.getX(actionIndex));
            this.b = Math.round(motionEvent.getY(actionIndex));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        Paint paint = this.f;
        if (i2 <= 0) {
            paint.setShader(null);
            return;
        }
        float f = i2;
        float fMin = Math.min(this.e, f / 2.0f) / f;
        paint.setShader(new LinearGradient(0.0f, 0.0f, f, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, fMin, 1.0f - fMin, 1.0f}, Shader.TileMode.CLAMP));
    }

    public ForYouPlayListRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ForYouPlayListRecyclerView(Context context) {
        this(context, null);
    }
}
