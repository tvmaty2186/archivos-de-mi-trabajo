package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x3b extends Drawable {
    public final float a;
    public final RectF b = new RectF();
    public final Paint c;
    public List d;

    public x3b(float f) {
        this.a = f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.c = paint;
        this.d = EmptyList.INSTANCE;
    }

    public final LinearGradient a(Rect rect) {
        return new LinearGradient(rect.right, rect.top, rect.left + (rect.width() * this.a), rect.bottom, new int[]{Color.parseColor("#820000"), Color.parseColor("#66540000"), 0}, new float[]{0.0f, 0.36f, 0.6f}, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.d.isEmpty()) {
            Rect bounds = getBounds();
            bounds.getClass();
            this.d = cd1.k(a(bounds));
        }
        RectF rectF = this.b;
        rectF.setEmpty();
        rectF.set(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Iterator it = this.d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Paint paint = this.c;
            if (!zHasNext) {
                paint.setShader(null);
                return;
            }
            LinearGradient linearGradient = (LinearGradient) it.next();
            int iSaveLayer = canvas.saveLayer(rectF, paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(linearGradient);
            canvas.drawRect(rectF, paint);
            canvas.restoreToCount(iSaveLayer);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.d = cd1.k(a(rect));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }
}
