package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cia extends Drawable {
    public final int[] a;
    public final Paint b = new Paint(1);

    public cia(int[] iArr) {
        this.a = iArr;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Rect bounds = getBounds();
        bounds.getClass();
        int i2 = bounds.right;
        int i3 = bounds.left;
        LinearGradient linearGradient = new LinearGradient((i2 - i3) / 2.0f, 0.0f, (i2 - i3) / 2.0f, bounds.bottom, this.a, (float[]) null, Shader.TileMode.MIRROR);
        Paint paint = this.b;
        paint.setShader(linearGradient);
        float fA = z69.a(6.0f);
        canvas.drawRoundRect(new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom), fA, fA, paint);
        canvas.drawRect(0.0f, 0.0f, fA, fA, paint);
        canvas.drawRect(bounds.width() - fA, 0.0f, bounds.width(), fA, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
