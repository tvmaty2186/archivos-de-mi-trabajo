package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nh9 extends sh9 {
    public final ph9 c;

    public nh9(ph9 ph9Var) {
        this.c = ph9Var;
    }

    @Override // defpackage.sh9
    public final void a(Matrix matrix, wg9 wg9Var, int i2, Canvas canvas) {
        ph9 ph9Var = this.c;
        float f = ph9Var.f;
        float f2 = ph9Var.g;
        RectF rectF = new RectF(ph9Var.b, ph9Var.c, ph9Var.d, ph9Var.e);
        Paint paint = wg9Var.b;
        boolean z = f2 < 0.0f;
        Path path = wg9Var.g;
        int[] iArr = wg9.k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = wg9Var.f;
            iArr[2] = wg9Var.e;
            iArr[3] = wg9Var.d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i2;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = wg9Var.d;
            iArr[2] = wg9Var.e;
            iArr[3] = wg9Var.f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i2 / fWidth);
        float[] fArr = wg9.l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, wg9Var.f4494h);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
