package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lg4 extends Drawable {
    public final RectF a = new RectF();
    public final Paint b;
    public final Lazy c;

    public lg4() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.b = paint;
        this.c = a.b(new jx1(this, 24));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        RectF rectF = this.a;
        rectF.setEmpty();
        rectF.set(getBounds().left, getBounds().top, getBounds().right, getBounds().right);
        Iterator it = ((List) this.c.getValue()).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Paint paint = this.b;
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
    public final void setAlpha(int i2) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }
}
