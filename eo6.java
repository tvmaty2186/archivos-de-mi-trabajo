package defpackage;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.alexvasilkov.gestures.Settings$Fit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class eo6 {
    public static final Matrix f = new Matrix();
    public static final float[] g = new float[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Point f2703h = new Point();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Rect f2704i = new Rect();
    public static final RectF j = new RectF();
    public final og9 a;
    public final RectF b = new RectF();
    public float c;
    public float d;
    public float e;

    public eo6(og9 og9Var) {
        this.a = og9Var;
    }

    public final void a(float f2, float f3, float f4, float f5, PointF pointF) {
        float[] fArr = g;
        fArr[0] = f2;
        fArr[1] = f3;
        float f6 = this.c;
        Matrix matrix = f;
        if (f6 != 0.0f) {
            matrix.setRotate(-f6, this.d, this.e);
            matrix.mapPoints(fArr);
        }
        float f7 = fArr[0];
        RectF rectF = this.b;
        fArr[0] = n96.d(f7, rectF.left - f4, rectF.right + f4);
        fArr[1] = n96.d(fArr[1], rectF.top - f5, rectF.bottom + f5);
        float f8 = this.c;
        if (f8 != 0.0f) {
            matrix.setRotate(f8, this.d, this.e);
            matrix.mapPoints(fArr);
        }
        pointF.set(fArr[0], fArr[1]);
    }

    public final void b(xu9 xu9Var) {
        og9 og9Var = this.a;
        Rect rect = f2704i;
        tb4.c(og9Var, rect);
        RectF rectF = j;
        rectF.set(rect);
        Settings$Fit settings$Fit = og9Var.p;
        Settings$Fit settings$Fit2 = Settings$Fit.OUTSIDE;
        Matrix matrix = f;
        if (settings$Fit == settings$Fit2) {
            this.c = xu9Var.f;
            this.d = rectF.centerX();
            this.e = rectF.centerY();
            if (!xu9.b(this.c, 0.0f)) {
                matrix.setRotate(-this.c, this.d, this.e);
                matrix.mapRect(rectF);
            }
        } else {
            this.c = 0.0f;
            this.e = 0.0f;
            this.d = 0.0f;
        }
        xu9Var.c(matrix);
        if (!xu9.b(this.c, 0.0f)) {
            matrix.postRotate(-this.c, this.d, this.e);
        }
        tb4.b(matrix, og9Var, rect);
        int i2 = do6.a[og9Var.q.ordinal()];
        float[] fArr = g;
        RectF rectF2 = this.b;
        if (i2 == 1) {
            if (rectF.width() < rect.width()) {
                rectF2.left = rectF.left - (rect.width() - rectF.width());
                rectF2.right = rectF.left;
            } else {
                float f2 = rect.left;
                rectF2.right = f2;
                rectF2.left = f2;
            }
            if (rectF.height() < rect.height()) {
                rectF2.top = rectF.top - (rect.height() - rectF.height());
                rectF2.bottom = rectF.top;
            } else {
                float f3 = rect.top;
                rectF2.bottom = f3;
                rectF2.top = f3;
            }
        } else if (i2 == 2) {
            float fWidth = rectF.width();
            float fWidth2 = rect.width();
            float f4 = rectF.left;
            if (fWidth < fWidth2) {
                rectF2.left = f4 - (rect.width() - rectF.width());
                rectF2.right = rectF.left;
            } else {
                rectF2.left = f4;
                rectF2.right = rectF.right - rect.width();
            }
            float fHeight = rectF.height();
            float fHeight2 = rect.height();
            float f5 = rectF.top;
            if (fHeight < fHeight2) {
                rectF2.top = f5 - (rect.height() - rectF.height());
                rectF2.bottom = rectF.top;
            } else {
                rectF2.top = f5;
                rectF2.bottom = rectF.bottom - rect.height();
            }
        } else if (i2 == 3) {
            rectF2.left = rectF.left - rect.width();
            rectF2.right = rectF.right;
            rectF2.top = rectF.top - rect.height();
            rectF2.bottom = rectF.bottom;
        } else if (i2 != 4) {
            rectF2.set(-5.368709E8f, -5.368709E8f, 5.368709E8f, 5.368709E8f);
        } else {
            Point point = f2703h;
            tb4.a(og9Var, point);
            fArr[0] = point.x;
            fArr[1] = point.y;
            if (!xu9.b(this.c, 0.0f)) {
                matrix.setRotate(-this.c, this.d, this.e);
                matrix.mapPoints(fArr);
            }
            rectF2.left = fArr[0] - rect.width();
            rectF2.right = fArr[0];
            rectF2.top = fArr[1] - rect.height();
            rectF2.bottom = fArr[1];
        }
        if (og9Var.p != settings$Fit2) {
            matrix.set(xu9Var.a);
            rectF.set(0.0f, 0.0f, og9Var.f, og9Var.g);
            matrix.mapRect(rectF);
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
            matrix.mapPoints(fArr);
            rectF2.offset(fArr[0] - rectF.left, fArr[1] - rectF.top);
        }
    }
}
