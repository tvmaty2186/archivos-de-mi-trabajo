package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g95 extends Drawable {
    public final float a;
    public final Lazy d;
    public final Lazy f;
    public final RectF b = new RectF();
    public final Paint c = new Paint(1);
    public final Path e = new Path();

    public g95(float f) {
        this.a = f;
        final int i2 = 1;
        final int i3 = 0;
        this.d = a.b(new Function0(this) { // from class: f95
            public final /* synthetic */ g95 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                g95 g95Var = this.b;
                switch (i4) {
                    case 0:
                        float f2 = g95Var.a;
                        return new float[]{0.0f, 0.0f, 0.0f, 0.0f, f2, f2, f2, f2};
                    default:
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        return cd1.k(new LinearGradient(g95Var.getBounds().left, g95Var.getBounds().top, g95Var.getBounds().right, g95Var.getBounds().bottom, new int[]{Color.parseColor("#B2990F19"), Color.parseColor("#B2E52E2E")}, new float[]{0.0f, 1.0f}, tileMode), new LinearGradient((g95Var.getBounds().width() / 2.0f) + g95Var.getBounds().left, g95Var.getBounds().bottom, g95Var.getBounds().right, g95Var.getBounds().top, new int[]{0, Color.parseColor("#EF746C")}, new float[]{0.0f, 1.0f}, tileMode));
                }
            }
        });
        this.f = a.b(new Function0(this) { // from class: f95
            public final /* synthetic */ g95 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                g95 g95Var = this.b;
                switch (i4) {
                    case 0:
                        float f2 = g95Var.a;
                        return new float[]{0.0f, 0.0f, 0.0f, 0.0f, f2, f2, f2, f2};
                    default:
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        return cd1.k(new LinearGradient(g95Var.getBounds().left, g95Var.getBounds().top, g95Var.getBounds().right, g95Var.getBounds().bottom, new int[]{Color.parseColor("#B2990F19"), Color.parseColor("#B2E52E2E")}, new float[]{0.0f, 1.0f}, tileMode), new LinearGradient((g95Var.getBounds().width() / 2.0f) + g95Var.getBounds().left, g95Var.getBounds().bottom, g95Var.getBounds().right, g95Var.getBounds().top, new int[]{0, Color.parseColor("#EF746C")}, new float[]{0.0f, 1.0f}, tileMode));
                }
            }
        });
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Path path = this.e;
        path.reset();
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds);
        path.addRoundRect(rectF, (float[]) this.d.getValue(), Path.Direction.CW);
        for (LinearGradient linearGradient : (List) this.f.getValue()) {
            Paint paint = this.c;
            paint.setShader(linearGradient);
            canvas.drawPath(path, paint);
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
