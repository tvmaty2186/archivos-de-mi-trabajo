package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class t09 extends e19 {
    public static final /* synthetic */ int D = 0;
    public final Bitmap A;
    public WeakReference B;
    public RectF C;
    public final Paint y;
    public final Paint z;

    public t09(Resources resources, Bitmap bitmap, Paint paint) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.y = paint2;
        Paint paint3 = new Paint(1);
        this.z = paint3;
        this.C = null;
        this.A = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
    }

    @Override // defpackage.e19
    public final void d() {
        super.d();
        if (this.C == null) {
            this.C = new RectF();
        }
        this.t.mapRect(this.C, this.m);
    }

    @Override // defpackage.e19, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Shader shader;
        w34.y();
        boolean z = this.b;
        Bitmap bitmap = this.A;
        if (!((z || this.c || this.d > 0.0f) && bitmap != null)) {
            super.draw(canvas);
            w34.y();
            return;
        }
        d();
        b();
        WeakReference weakReference = this.B;
        Paint paint = this.y;
        if (weakReference == null || weakReference.get() != bitmap) {
            this.B = new WeakReference(bitmap);
            if (bitmap != null) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                this.f = true;
            }
        }
        if (this.f && (shader = paint.getShader()) != null) {
            shader.setLocalMatrix(this.t);
            this.f = false;
        }
        paint.setFilterBitmap(this.v);
        int iSave = canvas.save();
        canvas.concat(this.s);
        RectF rectF = this.C;
        Path path = this.e;
        if (rectF != null) {
            int iSave2 = canvas.save();
            canvas.clipRect(this.C);
            canvas.drawPath(path, paint);
            canvas.restoreToCount(iSave2);
        } else {
            canvas.drawPath(path, paint);
        }
        float f = this.d;
        if (f > 0.0f) {
            Paint paint2 = this.z;
            paint2.setStrokeWidth(f);
            paint2.setColor(ofa.D(this.g, paint.getAlpha()));
            canvas.drawPath(this.f2656h, paint2);
        }
        canvas.restoreToCount(iSave);
        w34.y();
    }

    @Override // defpackage.e19, android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        super.setAlpha(i2);
        Paint paint = this.y;
        if (i2 != paint.getAlpha()) {
            paint.setAlpha(i2);
            super.setAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // defpackage.e19, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.y.setColorFilter(colorFilter);
    }

    @Override // defpackage.e19, defpackage.r09
    public final void h() {
    }
}
