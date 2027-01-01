package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cc4 extends Drawable {
    public final int a;
    public final int b;
    public final int c;
    public final Paint d = new Paint(1);

    public cc4(int i2, int i3, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Rect bounds = getBounds();
        bounds.getClass();
        if (bounds.isEmpty()) {
            return;
        }
        LinearGradient linearGradient = new LinearGradient(bounds.right, bounds.top, (bounds.width() * 0.56f) + bounds.left, bounds.width() + bounds.top, new int[]{this.a, this.b, this.c}, new float[]{0.0f, 0.2f, 0.6f}, Shader.TileMode.CLAMP);
        Paint paint = this.d;
        paint.setShader(linearGradient);
        canvas.drawRect(bounds, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.d.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }
}
