package com.alexvasilkov.gestures.commons.circle;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.alexvasilkov.gestures.views.GestureImageView;
import defpackage.adb;
import defpackage.my5;
import defpackage.u57;
import defpackage.xu9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class CircleGestureImageView extends GestureImageView {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Matrix f485i = new Matrix();
    public final Paint f;
    public final RectF g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f486h;

    public CircleGestureImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f = new Paint(3);
        this.g = new RectF();
        this.f486h = true;
        adb positionAnimator = getPositionAnimator();
        u57 u57Var = new u57(5, this);
        positionAnimator.a.add(u57Var);
        positionAnimator.b.remove(u57Var);
    }

    public final void a() {
        Bitmap bitmap;
        Drawable drawable;
        if (!this.f486h || (drawable = getDrawable()) == null) {
            bitmap = null;
        } else {
            if (!(drawable instanceof BitmapDrawable)) {
                my5.h("For better performance only BitmapDrawables are supported, but you can override getBitmapFromDrawable() and build bitmap on your own");
                return;
            }
            bitmap = ((BitmapDrawable) drawable).getBitmap();
        }
        Paint paint = this.f;
        if (bitmap != null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            b();
        } else {
            paint.setShader(null);
        }
        invalidate();
    }

    public final void b() {
        RectF rectF = this.g;
        if (rectF.isEmpty()) {
            return;
        }
        Paint paint = this.f;
        if (paint.getShader() != null) {
            xu9 xu9Var = getController().D;
            Matrix matrix = f485i;
            xu9Var.c(matrix);
            matrix.postTranslate(getPaddingLeft(), getPaddingTop());
            matrix.postRotate(-0.0f, rectF.centerX(), rectF.centerY());
            paint.getShader().setLocalMatrix(matrix);
        }
    }

    @Override // com.alexvasilkov.gestures.views.GestureImageView, android.view.View
    public final void draw(Canvas canvas) {
        if (0.0f != 1.0f) {
            RectF rectF = this.g;
            if (!rectF.isEmpty()) {
                Paint paint = this.f;
                if (paint.getShader() != null) {
                    float fWidth = (1.0f - 0.0f) * rectF.width() * 0.5f;
                    float fHeight = (1.0f - 0.0f) * rectF.height() * 0.5f;
                    canvas.rotate(0.0f, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, fWidth, fHeight, paint);
                    canvas.rotate(-0.0f, rectF.centerX(), rectF.centerY());
                    return;
                }
            }
        }
        super.draw(canvas);
    }

    public void setCircle(boolean z) {
        this.f486h = z;
        a();
    }

    @Override // com.alexvasilkov.gestures.views.GestureImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        a();
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        b();
    }

    public CircleGestureImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
