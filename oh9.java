package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class oh9 extends sh9 {
    public final qh9 c;
    public final float d;
    public final float e;

    public oh9(qh9 qh9Var, float f, float f2) {
        this.c = qh9Var;
        this.d = f;
        this.e = f2;
    }

    @Override // defpackage.sh9
    public final void a(Matrix matrix, wg9 wg9Var, int i2, Canvas canvas) {
        qh9 qh9Var = this.c;
        float f = qh9Var.c;
        float f2 = this.e;
        float f3 = qh9Var.b;
        float f4 = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(b());
        wg9Var.getClass();
        rectF.bottom += i2;
        rectF.offset(0.0f, -i2);
        int i3 = wg9Var.f;
        int[] iArr = wg9.f4493i;
        iArr[0] = i3;
        iArr[1] = wg9Var.e;
        iArr[2] = wg9Var.d;
        Paint paint = wg9Var.c;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, wg9.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        qh9 qh9Var = this.c;
        return (float) Math.toDegrees(Math.atan((qh9Var.c - this.e) / (qh9Var.b - this.d)));
    }
}
