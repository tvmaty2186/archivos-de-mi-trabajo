package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ws7 extends Drawable {
    public final /* synthetic */ int a;
    public final RectF b;
    public final Paint c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f4516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f4517i;

    public ws7() {
        final int i2 = 1;
        this.a = 1;
        this.b = new RectF();
        this.d = new RectF();
        this.e = a.b(new ue9(11));
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.c = paint;
        this.f = a.b(new ue9(12));
        this.g = a.b(new ue9(13));
        final int i3 = 0;
        this.f4516h = a.b(new Function0(this) { // from class: vm9
            public final /* synthetic */ ws7 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                ws7 ws7Var = this.b;
                switch (i4) {
                    case 0:
                        return new LinearGradient(ws7Var.getBounds().left, ws7Var.getBounds().bottom, z69.b(142.0f) + ws7Var.getBounds().left, ws7Var.getBounds().top, new int[]{Color.parseColor("#FFE8B9"), Color.parseColor("#002E291F")}, new float[]{0.0f, 0.25f}, Shader.TileMode.CLAMP);
                    default:
                        return new LinearGradient(ws7Var.getBounds().right, ws7Var.getBounds().top, ws7Var.getBounds().left, ws7Var.getBounds().bottom, new int[]{Color.parseColor("#AA825A"), Color.parseColor("#54371A"), Color.parseColor("#140A01")}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                }
            }
        });
        this.f4517i = a.b(new Function0(this) { // from class: vm9
            public final /* synthetic */ ws7 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                ws7 ws7Var = this.b;
                switch (i4) {
                    case 0:
                        return new LinearGradient(ws7Var.getBounds().left, ws7Var.getBounds().bottom, z69.b(142.0f) + ws7Var.getBounds().left, ws7Var.getBounds().top, new int[]{Color.parseColor("#FFE8B9"), Color.parseColor("#002E291F")}, new float[]{0.0f, 0.25f}, Shader.TileMode.CLAMP);
                    default:
                        return new LinearGradient(ws7Var.getBounds().right, ws7Var.getBounds().top, ws7Var.getBounds().left, ws7Var.getBounds().bottom, new int[]{Color.parseColor("#AA825A"), Color.parseColor("#54371A"), Color.parseColor("#140A01")}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                }
            }
        });
    }

    public float a() {
        return ((Number) ((Lazy) this.f).getValue()).floatValue();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i2 = this.a;
        Object obj = this.e;
        Object obj2 = this.f4516h;
        Object obj3 = this.f4517i;
        Paint paint = this.c;
        switch (i2) {
            case 0:
                canvas.getClass();
                canvas.drawPath((Path) obj2, paint);
                canvas.drawPath((Path) obj3, (Paint) obj);
                break;
            default:
                Lazy lazy = (Lazy) this.g;
                RectF rectF = (RectF) this.d;
                canvas.getClass();
                if (ji1.x()) {
                    canvas.translate(getBounds().width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                RectF rectF2 = this.b;
                rectF2.setEmpty();
                rectF2.set(getBounds());
                int iSaveLayer = canvas.saveLayer(rectF2, paint);
                paint.setStyle(Paint.Style.FILL);
                paint.setShader((LinearGradient) ((Lazy) obj3).getValue());
                canvas.drawRoundRect(rectF2, a(), a(), paint);
                canvas.restoreToCount(iSaveLayer);
                LinearGradient linearGradient = (LinearGradient) ((Lazy) obj2).getValue();
                if (linearGradient != null) {
                    rectF2.set(getBounds());
                    rectF.set(((Number) lazy.getValue()).floatValue() + getBounds().left, ((Number) lazy.getValue()).floatValue() + getBounds().top, getBounds().right - ((Number) lazy.getValue()).floatValue(), getBounds().bottom - ((Number) lazy.getValue()).floatValue());
                    int iSaveLayer2 = canvas.saveLayer(rectF2, paint);
                    paint.setShader(linearGradient);
                    canvas.drawRoundRect(rectF2, a(), a(), paint);
                    paint.setXfermode((PorterDuffXfermode) ((Lazy) obj).getValue());
                    canvas.drawRoundRect(rectF, a(), a(), paint);
                    paint.setXfermode(null);
                    canvas.restoreToCount(iSaveLayer2);
                }
                paint.setShader(null);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        switch (this.a) {
            case 0:
                return ((BitmapDrawable) this.d).getIntrinsicHeight();
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return ((BitmapDrawable) this.d).getIntrinsicWidth();
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return -3;
            default:
                return -2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        switch (this.a) {
            case 0:
                Matrix matrix = (Matrix) this.g;
                rect.getClass();
                Path path = (Path) this.f4516h;
                path.reset();
                Path path2 = (Path) this.f4517i;
                path2.reset();
                if (!rect.isEmpty()) {
                    matrix.setRectToRect(this.b, new RectF(rect), Matrix.ScaleToFit.FILL);
                    ((BitmapShader) this.f).setLocalMatrix(matrix);
                    float fHeight = rect.height() / 2.0f;
                    float fHeight2 = (rect.height() * 2.0f) / 32.0f;
                    Path.Direction direction = Path.Direction.CW;
                    path.addRoundRect(new RectF(rect), new float[]{fHeight, fHeight, 0.0f, 0.0f, 0.0f, 0.0f, fHeight, fHeight}, direction);
                    path2.addPath(path);
                    float f = fHeight - fHeight2;
                    if (f < 0.0f) {
                        f = 0.0f;
                    }
                    path2.addRoundRect(new RectF(rect.left + fHeight2, rect.top + fHeight2, rect.right, rect.bottom - fHeight2), new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f}, direction);
                    path2.setFillType(Path.FillType.EVEN_ODD);
                    break;
                }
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
                this.c.setAlpha((i2 * 77) / 255);
                ((Paint) this.e).setAlpha(i2);
                invalidateSelf();
                break;
            default:
                invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                this.c.setColorFilter(colorFilter);
                ((Paint) this.e).setColorFilter(colorFilter);
                invalidateSelf();
                break;
            default:
                invalidateSelf();
                break;
        }
    }

    public ws7(BitmapDrawable bitmapDrawable) {
        this.a = 0;
        this.d = bitmapDrawable;
        Paint paint = new Paint(1);
        paint.setColor(1291845632);
        this.c = paint;
        Bitmap bitmap = bitmapDrawable.getBitmap();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.f = bitmapShader;
        Paint paint2 = new Paint(3);
        paint2.setShader(bitmapShader);
        this.e = paint2;
        this.b = new RectF(0.0f, 0.0f, bitmapDrawable.getBitmap().getWidth(), bitmapDrawable.getBitmap().getHeight());
        this.g = new Matrix();
        this.f4516h = new Path();
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f4517i = path;
    }
}
