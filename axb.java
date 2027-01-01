package defpackage;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.alexvasilkov.gestures.Settings$Fit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class axb {
    public static final Matrix e = new Matrix();
    public static final RectF f = new RectF();
    public final og9 a;
    public float b;
    public float c;
    public float d;

    public axb(og9 og9Var) {
        this.a = og9Var;
    }

    public final void a(xu9 xu9Var) {
        og9 og9Var = this.a;
        float fWidth = og9Var.f;
        float fHeight = og9Var.g;
        boolean z = og9Var.e;
        float fWidth2 = z ? og9Var.c : og9Var.a;
        float fHeight2 = z ? og9Var.d : og9Var.b;
        if (fWidth == 0.0f || fHeight == 0.0f || fWidth2 == 0.0f || fHeight2 == 0.0f) {
            this.d = 1.0f;
            this.c = 1.0f;
            this.b = 1.0f;
            return;
        }
        this.b = og9Var.f3807h;
        this.c = og9Var.f3808i;
        float f2 = xu9Var.f;
        if (!xu9.b(f2, 0.0f)) {
            Settings$Fit settings$Fit = og9Var.p;
            Settings$Fit settings$Fit2 = Settings$Fit.OUTSIDE;
            RectF rectF = f;
            Matrix matrix = e;
            if (settings$Fit == settings$Fit2) {
                matrix.setRotate(-f2);
                rectF.set(0.0f, 0.0f, fWidth2, fHeight2);
                matrix.mapRect(rectF);
                fWidth2 = rectF.width();
                fHeight2 = rectF.height();
            } else {
                matrix.setRotate(f2);
                rectF.set(0.0f, 0.0f, fWidth, fHeight);
                matrix.mapRect(rectF);
                fWidth = rectF.width();
                fHeight = rectF.height();
            }
        }
        int i2 = zwb.a[og9Var.p.ordinal()];
        if (i2 == 1) {
            this.d = fWidth2 / fWidth;
        } else if (i2 == 2) {
            this.d = fHeight2 / fHeight;
        } else if (i2 == 3) {
            this.d = Math.min(fWidth2 / fWidth, fHeight2 / fHeight);
        } else if (i2 != 4) {
            float f3 = this.b;
            this.d = f3 > 0.0f ? f3 : 1.0f;
        } else {
            this.d = Math.max(fWidth2 / fWidth, fHeight2 / fHeight);
        }
        if (this.b <= 0.0f) {
            this.b = this.d;
        }
        if (this.c <= 0.0f) {
            this.c = this.d;
        }
        float f4 = this.d;
        float f5 = this.c;
        if (f4 > f5) {
            if (og9Var.n) {
                this.c = f4;
            } else {
                this.d = f5;
            }
        }
        float f6 = this.b;
        float f7 = this.c;
        if (f6 > f7) {
            this.b = f7;
        }
        float f8 = this.d;
        float f9 = this.b;
        if (f8 < f9) {
            if (og9Var.n) {
                this.b = f8;
            } else {
                this.d = f9;
            }
        }
    }
}
