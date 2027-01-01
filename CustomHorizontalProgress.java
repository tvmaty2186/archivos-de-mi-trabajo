package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.jg8;
import defpackage.re8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\b\u0001\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/view/CustomHorizontalProgress;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "value", "", "setProgress", "(F)V", "", TtmlNode.ATTR_TTS_COLOR, "setProgressBackgroundColor", "(I)V", "setProgressColor", "radius", "setProgressRadius", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomHorizontalProgress extends View {
    public final Paint a;
    public final RectF b;
    public final RectF c;
    public final Path d;
    public int e;
    public int f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f2351i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomHorizontalProgress(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.a = paint;
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Path();
        this.e = -7829368;
        this.f = -65536;
        this.f2351i = new float[8];
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.f);
        try {
            this.e = typedArrayObtainStyledAttributes.getColor(0, -7829368);
            this.f = typedArrayObtainStyledAttributes.getColor(1, -65536);
            this.g = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void a(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        float fC = jg8.c(this.g, 0.0f, i2 / 2.0f);
        this.f2351i = getLayoutDirection() == 1 ? new float[]{fC, fC, 0.0f, 0.0f, 0.0f, 0.0f, fC, fC} : new float[]{0.0f, 0.0f, fC, fC, fC, fC, 0.0f, 0.0f};
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        int i2 = this.e;
        Paint paint = this.a;
        paint.setColor(i2);
        canvas.drawRect(this.b, paint);
        if (this.f2350h <= 0.0f) {
            return;
        }
        float width = getWidth() * this.f2350h;
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.c;
        if (layoutDirection == 1) {
            rectF.set(getWidth() - width, 0.0f, getWidth(), getHeight());
        } else {
            rectF.set(0.0f, 0.0f, width, getHeight());
        }
        paint.setColor(this.f);
        if (this.g <= 0.0f) {
            canvas.drawRect(rectF, paint);
            return;
        }
        Path path = this.d;
        path.rewind();
        path.addRoundRect(rectF, this.f2351i, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        a(getHeight());
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.b.set(0.0f, 0.0f, i2, i3);
        a(i3);
    }

    public final void setProgress(float value) {
        float fC = Float.isNaN(value) ? 0.0f : jg8.c(value, 0.0f, 1.0f);
        if (this.f2350h == fC) {
            return;
        }
        this.f2350h = fC;
        invalidate();
    }

    public final void setProgressBackgroundColor(int color) {
        if (this.e == color) {
            return;
        }
        this.e = color;
        invalidate();
    }

    public final void setProgressColor(int color) {
        if (this.f == color) {
            return;
        }
        this.f = color;
        invalidate();
    }

    public final void setProgressRadius(float radius) {
        float f = 0.0f;
        if (!Float.isNaN(radius)) {
            if (radius < 0.0f) {
                radius = 0.0f;
            }
            f = radius;
        }
        if (this.g == f) {
            return;
        }
        this.g = f;
        a(getHeight());
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CustomHorizontalProgress(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CustomHorizontalProgress(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
