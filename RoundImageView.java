package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.n09;
import defpackage.qe8;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/view/RoundImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "ctx", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "radius", "", "setRoundRadius", "(F)V", "b", "F", "getRadius", "()F", "setRadius", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RoundImageView extends AppCompatImageView {
    public n09 a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public float radius;
    public float c;
    public int d;
    public Paint e;
    public final RectF f;
    public final Path g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2381h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.radius = -1.0f;
        this.f = new RectF();
        this.g = new Path();
        c(attributeSet);
    }

    public final void c(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = null;
            try {
                typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, qe8.k, 0, 0);
                this.radius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, -1);
                this.c = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
                this.d = typedArrayObtainStyledAttributes.getColor(0, -1);
                typedArrayObtainStyledAttributes.recycle();
                float f = this.radius;
                if (f > -1.0f) {
                    setRoundRadius(f);
                }
                if (this.c > 0.0f) {
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(this.c);
                    paint.setColor(this.d);
                    this.e = paint;
                    d();
                }
            } catch (Throwable th) {
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
                throw th;
            }
        }
    }

    public final void d() {
        this.f2381h = false;
        Path path = this.g;
        path.reset();
        if (this.e == null || this.c <= 0.0f || this.radius < 0.0f || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float paddingStart = getPaddingStart() + this.c;
        float paddingTop = getPaddingTop() + this.c;
        float width = (getWidth() - getPaddingEnd()) - this.c;
        float height = (getHeight() - getPaddingBottom()) - this.c;
        RectF rectF = this.f;
        rectF.set(paddingStart, paddingTop, width, height);
        if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
            return;
        }
        float f = this.radius;
        path.addRoundRect(rectF, f, f, Path.Direction.CCW);
        this.f2381h = true;
    }

    public final float getRadius() {
        return this.radius;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        canvas.getClass();
        Drawable drawable = getDrawable();
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().isRecycled()) {
                return;
            }
        }
        try {
            super.onDraw(canvas);
            int iSave = canvas.save();
            try {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                if (this.f2381h && (paint = this.e) != null) {
                    canvas.drawPath(this.g, paint);
                }
            } catch (Exception unused) {
            } finally {
                canvas.restoreToCount(iSave);
            }
        } catch (RuntimeException unused2) {
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        d();
    }

    public final void setRadius(float f) {
        this.radius = f;
    }

    public final void setRoundRadius(float radius) {
        if (radius >= 0.0f) {
            this.radius = radius;
            this.a = new n09(radius, 0);
            d();
        }
        setOutlineProvider(this.a);
        setClipToOutline(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundImageView(Context context) {
        super(context);
        context.getClass();
        this.radius = -1.0f;
        this.f = new RectF();
        this.g = new Path();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.radius = -1.0f;
        this.f = new RectF();
        this.g = new Path();
        c(attributeSet);
    }
}
