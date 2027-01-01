package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ea1 extends Drawable {
    public final int a;
    public Drawable b;
    public final RectF c;
    public final Lazy d;
    public final Path e;
    public final Lazy f;

    public ea1(Context context, int i2, final float f, final float f2, final float f3, final float f4) {
        context.getClass();
        this.a = i2;
        this.c = new RectF();
        this.d = a.b(new Function0() { // from class: da1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f5 = f;
                float f6 = f2;
                float f7 = f3;
                float f8 = f4;
                return new float[]{f5, f5, f6, f6, f7, f7, f8, f8};
            }
        });
        this.e = new Path();
        this.f = a.b(new c0(23, this, context));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Path path = this.e;
        path.reset();
        Rect bounds = getBounds();
        RectF rectF = this.c;
        rectF.set(bounds);
        path.addRoundRect(rectF, (float[]) this.d.getValue(), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path);
        Lazy lazy = this.f;
        Drawable drawable = (Drawable) lazy.getValue();
        if (drawable != null) {
            drawable.setBounds(getBounds());
        }
        Drawable drawable2 = (Drawable) lazy.getValue();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        canvas.restore();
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
