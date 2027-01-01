package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.newleaf.app.android.victor.view.UnitPointLinearGradientDrawable$RoundType;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class asa extends Drawable {
    public final int[] a;
    public final float[] b;
    public final float c;
    public final float d;
    public final float e;
    public final RectF f;
    public final RectF g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f291h;

    public asa(float[] fArr, int[] iArr) {
        UnitPointLinearGradientDrawable$RoundType.ROUND_ALL.getClass();
        this.a = iArr;
        this.b = fArr;
        this.c = 1.0f;
        this.d = 0.56f;
        this.e = 1.0f;
        this.f = new RectF();
        this.g = new RectF();
        new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f291h = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.f.isEmpty()) {
            return;
        }
        RectF rectF = this.g;
        if (rectF.isEmpty()) {
            return;
        }
        Paint paint = this.f291h;
        if (paint.getShader() == null) {
            return;
        }
        canvas.drawRect(rectF, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Object objH;
        rect.getClass();
        super.onBoundsChange(rect);
        float f = rect.left;
        int i2 = rect.top;
        float f2 = i2;
        float f3 = rect.right;
        float fWidth = rect.width() + i2;
        RectF rectF = this.f;
        rectF.set(f, f2, f3, fWidth);
        RectF rectF2 = this.g;
        rectF2.set(rectF);
        rectF2.bottom = Math.min(rectF.bottom, rect.bottom);
        LinearGradient linearGradient = null;
        linearGradient = null;
        linearGradient = null;
        if (!rectF.isEmpty()) {
            int[] iArr = this.a;
            if (iArr.length >= 2 && iArr.length == this.b.length) {
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl(new LinearGradient((rectF.width() * this.c) + rectF.left, (rectF.height() * 0.0f) + rectF.top, (rectF.width() * this.d) + rectF.left, (rectF.height() * this.e) + rectF.top, this.a, this.b, Shader.TileMode.CLAMP));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                linearGradient = (LinearGradient) (Result.m812isFailureimpl(objH) ? null : objH);
            }
        }
        this.f291h.setShader(linearGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f291h.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f291h.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
