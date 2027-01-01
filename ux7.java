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
import kotlin.Lazy;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ux7 extends Drawable {
    public final Lazy a;
    public final Lazy b;

    public ux7() {
        final int i2 = 0;
        this.a = a.b(new Function0(this) { // from class: tx7
            public final /* synthetic */ ux7 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                ux7 ux7Var = this.b;
                switch (i3) {
                    case 0:
                        Paint paint = new Paint(1);
                        paint.setColor(-16776961);
                        paint.setStyle(Paint.Style.FILL);
                        paint.setShader((LinearGradient) ux7Var.b.getValue());
                        return paint;
                    default:
                        return new LinearGradient(0.0f, 0.0f, ux7Var.getBounds().width(), 0.0f, CollectionsKt.p0(cd1.k(0, Integer.valueOf(Color.parseColor("#1AFFFFFF")), Integer.valueOf(Color.parseColor("#4DFFFFFF")))), CollectionsKt.n0(cd1.k(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f))), Shader.TileMode.CLAMP);
                }
            }
        });
        final int i3 = 1;
        this.b = a.b(new Function0(this) { // from class: tx7
            public final /* synthetic */ ux7 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                ux7 ux7Var = this.b;
                switch (i4) {
                    case 0:
                        Paint paint = new Paint(1);
                        paint.setColor(-16776961);
                        paint.setStyle(Paint.Style.FILL);
                        paint.setShader((LinearGradient) ux7Var.b.getValue());
                        return paint;
                    default:
                        return new LinearGradient(0.0f, 0.0f, ux7Var.getBounds().width(), 0.0f, CollectionsKt.p0(cd1.k(0, Integer.valueOf(Color.parseColor("#1AFFFFFF")), Integer.valueOf(Color.parseColor("#4DFFFFFF")))), CollectionsKt.n0(cd1.k(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f))), Shader.TileMode.CLAMP);
                }
            }
        });
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Rect bounds = getBounds();
        bounds.getClass();
        canvas.drawOval(new RectF(bounds), (Paint) this.a.getValue());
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
