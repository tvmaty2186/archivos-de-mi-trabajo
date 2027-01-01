package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class oh extends Drawable {
    public final /* synthetic */ int a;
    public final Object b;
    public final Paint c;
    public final Object d;

    public oh(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new RectF();
                Paint paint = new Paint(1);
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                this.c = paint;
                this.d = a.b(new jx1(this, 13));
                break;
            case 2:
                this.b = new RectF();
                Paint paint2 = new Paint(1);
                paint2.setStyle(Paint.Style.FILL);
                paint2.setAntiAlias(true);
                this.c = paint2;
                this.d = a.b(new pr9(this, 5));
                break;
            case 3:
                this.b = new RectF();
                Paint paint3 = new Paint(1);
                paint3.setStyle(Paint.Style.FILL);
                paint3.setAntiAlias(true);
                this.c = paint3;
                this.d = a.b(new pr9(this, 10));
                break;
            case 4:
                this.c = new Paint(1);
                this.b = new Path();
                this.d = new Shader[2];
                break;
            default:
                this.b = new RectF();
                Paint paint4 = new Paint(1);
                paint4.setStyle(Paint.Style.FILL);
                paint4.setAntiAlias(true);
                this.c = paint4;
                this.d = a.b(new db(this, 8));
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.b;
        Paint paint = this.c;
        canvas.getClass();
        switch (i2) {
            case 0:
                RectF rectF = (RectF) obj2;
                rectF.setEmpty();
                rectF.set(getBounds().left, getBounds().top, getBounds().right, getBounds().right);
                for (LinearGradient linearGradient : (List) ((Lazy) obj).getValue()) {
                    int iSaveLayer = canvas.saveLayer(rectF, paint);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setShader(linearGradient);
                    canvas.drawRect(rectF, paint);
                    canvas.restoreToCount(iSaveLayer);
                }
                paint.setShader(null);
                break;
            case 1:
                RectF rectF2 = (RectF) obj2;
                rectF2.setEmpty();
                rectF2.set(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
                for (LinearGradient linearGradient2 : (List) ((Lazy) obj).getValue()) {
                    int iSaveLayer2 = canvas.saveLayer(rectF2, paint);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setShader(linearGradient2);
                    canvas.drawRoundRect(rectF2, goa.e(16.0f), goa.e(16.0f), paint);
                    canvas.restoreToCount(iSaveLayer2);
                }
                paint.setShader(null);
                break;
            case 2:
                RectF rectF3 = (RectF) obj2;
                rectF3.setEmpty();
                rectF3.set(getBounds().left, getBounds().top, getBounds().right, getBounds().right);
                for (LinearGradient linearGradient3 : (List) ((Lazy) obj).getValue()) {
                    int iSaveLayer3 = canvas.saveLayer(rectF3, paint);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setShader(linearGradient3);
                    canvas.drawRect(rectF3, paint);
                    canvas.restoreToCount(iSaveLayer3);
                }
                paint.setShader(null);
                break;
            case 3:
                RectF rectF4 = (RectF) obj2;
                rectF4.setEmpty();
                rectF4.set(getBounds().left, getBounds().top, getBounds().right, getBounds().right);
                for (LinearGradient linearGradient4 : (List) ((Lazy) obj).getValue()) {
                    int iSaveLayer4 = canvas.saveLayer(rectF4, paint);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setShader(linearGradient4);
                    canvas.drawRect(rectF4, paint);
                    canvas.restoreToCount(iSaveLayer4);
                }
                paint.setShader(null);
                break;
            default:
                int iSave = canvas.save();
                canvas.clipPath((Path) obj2);
                for (Shader shader : (Shader[]) obj) {
                    paint.setShader(shader);
                    canvas.drawRect(getBounds(), paint);
                }
                canvas.restoreToCount(iSave);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return -2;
            case 1:
                return -2;
            case 2:
                return -2;
            case 3:
                return -2;
            default:
                return -3;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        switch (this.a) {
            case 4:
                Path path = (Path) this.b;
                rect.getClass();
                float fWidth = rect.width() / 60.0f;
                float fHeight = rect.height() / 24.0f;
                float[][] fArr = {new float[]{-2.9948E-15f, 5.0217f, 29.174f, -2.4f, -1.4221E-13f, 24.0f, 0.0f, 0.0f, 1.0f}, new float[]{2.5618f, -3.6145E-8f, 30.096f, -1.5271E-7f, -0.66848f, 24.0f, 0.0f, 0.0f, 1.0f}};
                int[][] iArr = {new int[]{-19968, -29696, -27380, -25064, -20432, -15801, -11169}, new int[]{-2851, -1073748815, -2130717818, 16757294}};
                float[][] fArr2 = {new float[]{0.0f, 0.50015f, 0.56263f, 0.62511f, 0.75007f, 0.87504f, 1.0f}, new float[]{0.0f, 0.25f, 0.5f, 1.0f}};
                for (int i2 = 0; i2 < 2; i2++) {
                    Matrix matrix = new Matrix();
                    matrix.setValues(fArr[i2]);
                    matrix.postScale(fWidth, fHeight);
                    matrix.postTranslate(rect.left, rect.top);
                    Shader[] shaderArr = (Shader[]) this.d;
                    RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 10.0f, iArr[i2], fArr2[i2], Shader.TileMode.CLAMP);
                    radialGradient.setLocalMatrix(matrix);
                    Unit unit = Unit.a;
                    shaderArr[i2] = radialGradient;
                }
                path.reset();
                path.addRoundRect(new RectF(rect), fWidth * 4.0f, fHeight * 4.0f, Path.Direction.CW);
                break;
            default:
                super.onBoundsChange(rect);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        switch (this.a) {
            case 0:
                invalidateSelf();
                break;
            case 1:
                invalidateSelf();
                break;
            case 2:
                invalidateSelf();
                break;
            case 3:
                invalidateSelf();
                break;
            default:
                this.c.setAlpha(i2);
                invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                invalidateSelf();
                break;
            case 1:
                invalidateSelf();
                break;
            case 2:
                invalidateSelf();
                break;
            case 3:
                invalidateSelf();
                break;
            default:
                this.c.setColorFilter(colorFilter);
                invalidateSelf();
                break;
        }
    }
}
