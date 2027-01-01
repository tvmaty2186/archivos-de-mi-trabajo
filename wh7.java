package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wh7 extends zx3 {
    public final Matrix d;
    public final int e;
    public final int f;
    public final Matrix g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f4497h;

    public wh7(BitmapDrawable bitmapDrawable, int i2, int i3) {
        super(bitmapDrawable);
        this.d = new Matrix();
        this.e = i2 - (i2 % 90);
        this.f = (i3 < 0 || i3 > 8) ? 0 : i3;
        this.g = new Matrix();
        this.f4497h = new RectF();
    }

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i2;
        canvas.getClass();
        if (this.e <= 0 && ((i2 = this.f) == 0 || i2 == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.d);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i2 = this.f;
        return (i2 == 5 || i2 == 7 || this.e % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i2 = this.f;
        return (i2 == 5 || i2 == 7 || this.e % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // defpackage.zx3, defpackage.pia
    public final void k(Matrix matrix) {
        matrix.getClass();
        u(matrix);
        Matrix matrix2 = this.d;
        if (matrix2.isIdentity()) {
            return;
        }
        matrix.preConcat(matrix2);
    }

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        Drawable drawable = this.a;
        if (drawable == null) {
            return;
        }
        int i2 = this.f;
        int i3 = this.e;
        if (i3 <= 0 && (i2 == 0 || i2 == 1)) {
            drawable.setBounds(rect);
            return;
        }
        Matrix matrix = this.d;
        if (i2 == 2) {
            matrix.setScale(-1.0f, 1.0f);
        } else if (i2 == 7) {
            matrix.setRotate(270.0f, rect.centerX(), rect.centerY());
            matrix.postScale(-1.0f, 1.0f);
        } else if (i2 == 4) {
            matrix.setScale(1.0f, -1.0f);
        } else if (i2 != 5) {
            matrix.setRotate(i3, rect.centerX(), rect.centerY());
        } else {
            matrix.setRotate(270.0f, rect.centerX(), rect.centerY());
            matrix.postScale(1.0f, -1.0f);
        }
        Matrix matrix2 = this.g;
        matrix2.reset();
        matrix.invert(matrix2);
        RectF rectF = this.f4497h;
        rectF.set(rect);
        matrix2.mapRect(rectF);
        drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
