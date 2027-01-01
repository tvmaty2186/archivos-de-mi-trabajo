package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class z59 extends zx3 {
    public d69 d;
    public int e;
    public int f;
    public Matrix g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f4696h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z59(Drawable drawable, d69 d69Var) {
        super(drawable);
        d69Var.getClass();
        this.f4696h = new Matrix();
        this.d = d69Var;
    }

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Drawable drawable = this.a;
        if (drawable != null && (this.e != drawable.getIntrinsicWidth() || this.f != drawable.getIntrinsicHeight())) {
            w();
        }
        if (this.g == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.g);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // defpackage.zx3, defpackage.pia
    public final void k(Matrix matrix) {
        matrix.getClass();
        u(matrix);
        Drawable drawable = this.a;
        if (drawable != null && (this.e != drawable.getIntrinsicWidth() || this.f != drawable.getIntrinsicHeight())) {
            w();
        }
        Matrix matrix2 = this.g;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        w();
    }

    @Override // defpackage.zx3
    public final Drawable v(Drawable drawable) {
        Drawable drawableV = super.v(drawable);
        w();
        return drawableV;
    }

    public final void w() {
        Drawable drawable = this.a;
        if (drawable == null) {
            this.f = 0;
            this.e = 0;
            this.g = null;
            return;
        }
        Rect bounds = getBounds();
        bounds.getClass();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        this.e = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(bounds);
            this.g = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            drawable.setBounds(bounds);
            this.g = null;
        } else {
            if (this.d == b69.C) {
                drawable.setBounds(bounds);
                this.g = null;
                return;
            }
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            Matrix matrix = this.f4696h;
            matrix.reset();
            ((yzb) this.d).w(matrix, bounds, intrinsicWidth, intrinsicHeight, 0.5f, 0.5f);
            this.g = matrix;
        }
    }
}
