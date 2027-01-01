package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class n32 extends Drawable {
    public String a;
    public int b;
    public int c;
    public int d;
    public d69 e;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3696h;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public long s;
    public HashMap f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3697i = 80;
    public final Paint j = new Paint(1);
    public final Matrix k = new Matrix();
    public final Rect l = new Rect();
    public final RectF m = new RectF();

    public n32() {
        b();
    }

    public final void a(Canvas canvas, String str, String str2, int i2) {
        String strI = do3.i(str, ": ");
        Paint paint = this.j;
        float fMeasureText = paint.measureText(strI);
        float fMeasureText2 = paint.measureText(str2);
        paint.setColor(1711276032);
        int i3 = this.q;
        int i4 = this.r;
        canvas.drawRect(i3 - 4, i4 + 8, i3 + fMeasureText + fMeasureText2 + 4.0f, i4 + this.p + 8, paint);
        paint.setColor(-1);
        canvas.drawText(strI, this.q, this.r, paint);
        paint.setColor(i2);
        canvas.drawText(str2, this.q + fMeasureText, this.r, paint);
        this.r += this.p;
    }

    public final void b() {
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.f = new HashMap();
        this.g = -1;
        this.f3696h = -1;
        this.a = "none";
        invalidateSelf();
        this.s = -1L;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.j;
        paint.setStyle(style);
        paint.setStrokeWidth(2.0f);
        paint.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, paint);
        Paint.Style style2 = Paint.Style.FILL;
        paint.setStyle(style2);
        paint.setColor(0);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, paint);
        paint.setStyle(style2);
        paint.setStrokeWidth(0.0f);
        paint.setColor(-1);
        this.q = this.n;
        this.r = this.o;
        a(canvas, "ID", this.a, -1);
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        Locale locale = Locale.US;
        a(canvas, "D", iWidth + "x" + iHeight, -1);
        if (bounds.height() > 0) {
            a(canvas, "DAR", String.valueOf(Float.valueOf(bounds.width() / bounds.height())), -1);
        }
        int i2 = this.b;
        int i3 = this.c;
        d69 d69Var = this.e;
        int iWidth2 = getBounds().width();
        int iHeight2 = getBounds().height();
        int i4 = -65536;
        if (iWidth2 > 0 && iHeight2 > 0 && i2 > 0 && i3 > 0) {
            if (d69Var != null) {
                Rect rect = this.l;
                rect.top = 0;
                rect.left = 0;
                rect.right = iWidth2;
                rect.bottom = iHeight2;
                Matrix matrix = this.k;
                matrix.reset();
                ((yzb) d69Var).w(matrix, this.l, i2, i3, 0.0f, 0.0f);
                RectF rectF = this.m;
                rectF.top = 0.0f;
                rectF.left = 0.0f;
                rectF.right = i2;
                rectF.bottom = i3;
                matrix.mapRect(rectF);
                int iWidth3 = (int) rectF.width();
                int iHeight3 = (int) rectF.height();
                iWidth2 = Math.min(iWidth2, iWidth3);
                iHeight2 = Math.min(iHeight2, iHeight3);
            }
            float f = iWidth2;
            float f2 = f * 0.1f;
            float f3 = f * 0.5f;
            float f4 = iHeight2;
            float f5 = 0.1f * f4;
            float f6 = f4 * 0.5f;
            int iAbs = Math.abs(i2 - iWidth2);
            int iAbs2 = Math.abs(i3 - iHeight2);
            float f7 = iAbs;
            if (f7 < f2 && iAbs2 < f5) {
                i4 = -16711936;
            } else if (f7 < f3 && iAbs2 < f6) {
                i4 = -256;
            }
        }
        a(canvas, "I", this.b + "x" + this.c, i4);
        int i5 = this.c;
        if (i5 > 0) {
            a(canvas, "IAR", String.valueOf(Float.valueOf(this.b / i5)), -1);
        }
        a(canvas, "I", dv9.f(this.d / 1024, " KiB"), -1);
        int i6 = this.g;
        if (i6 > 0) {
            a(canvas, "anim", jl5.e(i6, this.f3696h, "f ", ", l "), -1);
        }
        d69 d69Var2 = this.e;
        if (d69Var2 != null) {
            a(canvas, "scale", String.valueOf(d69Var2), -1);
        }
        long j = this.s;
        if (j >= 0) {
            a(canvas, "t", j + " ms", -1);
        }
        for (Map.Entry entry : this.f.entrySet()) {
            a(canvas, (String) entry.getKey(), (String) entry.getValue(), -1);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / 8, rect.height() / 9)));
        this.j.setTextSize(iMin);
        int i2 = iMin + 8;
        this.p = i2;
        int i3 = this.f3697i;
        if (i3 == 80) {
            this.p = i2 * (-1);
        }
        this.n = rect.left + 10;
        this.o = i3 == 80 ? rect.bottom - 10 : rect.top + 20;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
