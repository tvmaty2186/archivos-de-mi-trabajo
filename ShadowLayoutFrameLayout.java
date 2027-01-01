package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.qe8;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR*\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/view/ShadowLayoutFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", TtmlNode.ATTR_TTS_COLOR, "", "setShadowColor", "(I)V", "", "value", "g", "Z", "isEnable", "()Z", "setEnable", "(Z)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShadowLayoutFrameLayout extends FrameLayout {
    public final RectF a;
    public final Paint b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isEnable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowLayoutFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = new RectF();
        Paint paint = new Paint(1);
        this.b = paint;
        this.isEnable = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.m, i2, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            try {
                setEnable(typedArrayObtainStyledAttributes.getBoolean(1, true));
                float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
                this.c = dimension;
                float dimension2 = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
                this.e = dimension2;
                float dimension3 = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
                this.f = dimension3;
                this.d = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
                paint.setShadowLayer(dimension, dimension2, dimension3, typedArrayObtainStyledAttributes.getColor(5, Color.parseColor("#33000000")));
            } catch (Exception e) {
                e.fillInStackTrace();
            }
            typedArrayObtainStyledAttributes.recycle();
            setClipChildren(false);
            setWillNotDraw(false);
            this.b.setStyle(Paint.Style.FILL);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.isEnable) {
            canvas.save();
            float f = this.d;
            canvas.drawRoundRect(this.a, f, f, this.b);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        RectF rectF = this.a;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getMeasuredWidth();
        rectF.bottom = getMeasuredHeight();
    }

    public final void setEnable(boolean z) {
        this.isEnable = z;
        postInvalidate();
    }

    public final void setShadowColor(int color) {
        this.b.setShadowLayer(this.c, this.e, this.f, color);
        postInvalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShadowLayoutFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }
}
