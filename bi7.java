package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.style.OutlineStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bi7 extends Drawable {
    public final Context a;
    public qq0 b;
    public final float c;
    public float d;
    public OutlineStyle e;
    public int f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public fm1 f356i;
    public final RectF j;
    public final Path k;

    public bi7(Context context, qq0 qq0Var, OutlineStyle outlineStyle) {
        context.getClass();
        outlineStyle.getClass();
        this.a = context;
        this.b = qq0Var;
        this.c = 0.8f;
        this.d = 0.0f;
        this.e = outlineStyle;
        this.f = -16777216;
        this.g = 0.0f;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16777216);
        paint.setStrokeWidth(0.0f);
        paint.setPathEffect(b(outlineStyle, 0.0f));
        this.f355h = paint;
        this.j = new RectF();
        this.k = new Path();
    }

    public static float a(float f, float f2, float f3) {
        if (f == 0.0f) {
            return 0.0f;
        }
        return (f2 * 0.5f) + f + f3;
    }

    public static DashPathEffect b(OutlineStyle outlineStyle, float f) {
        int i2 = ai7.$EnumSwitchMapping$0[outlineStyle.ordinal()];
        if (i2 == 1) {
            return null;
        }
        if (i2 == 2) {
            float f2 = f * 3.0f;
            return new DashPathEffect(new float[]{f2, f2, f2, f2}, 0.0f);
        }
        if (i2 == 3) {
            return new DashPathEffect(new float[]{f, f, f, f}, 0.0f);
        }
        l2c.g();
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.g == 0.0f) {
            return;
        }
        Path path = this.k;
        path.reset();
        qq0 qq0Var = this.b;
        this.f356i = qq0Var != null ? qq0Var.c(getLayoutDirection(), this.a, jr0.S(getBounds().width()), jr0.S(getBounds().height())) : null;
        Rect bounds = getBounds();
        RectF rectF = this.j;
        rectF.set(bounds);
        float f = rectF.top;
        float f2 = ((this.g * 0.5f) + this.d) - this.c;
        rectF.top = f - f2;
        rectF.bottom += f2;
        rectF.left -= f2;
        rectF.right = f2 + rectF.right;
        fm1 fm1Var = this.f356i;
        Paint paint = this.f355h;
        if (fm1Var == null || !fm1Var.a()) {
            path.addRect(rectF, Path.Direction.CW);
            canvas.drawPath(path, paint);
            return;
        }
        fm1 fm1Var2 = this.f356i;
        fs1 fs1VarA = fm1Var2 != null ? fm1Var2.a.a() : new fs1(0.0f, 0.0f);
        fm1 fm1Var3 = this.f356i;
        fs1 fs1VarA2 = fm1Var3 != null ? fm1Var3.b.a() : new fs1(0.0f, 0.0f);
        fm1 fm1Var4 = this.f356i;
        fs1 fs1VarA3 = fm1Var4 != null ? fm1Var4.c.a() : new fs1(0.0f, 0.0f);
        fm1 fm1Var5 = this.f356i;
        fs1 fs1VarA4 = fm1Var5 != null ? fm1Var5.d.a() : new fs1(0.0f, 0.0f);
        path.addRoundRect(rectF, new float[]{a(fs1VarA.a, this.g, this.d), a(fs1VarA.b, this.g, this.d), a(fs1VarA2.a, this.g, this.d), a(fs1VarA2.b, this.g, this.d), a(fs1VarA4.a, this.g, this.d), a(fs1VarA4.b, this.g, this.d), a(fs1VarA3.a, this.g, this.d), a(fs1VarA3.b, this.g, this.d)}, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.f355h.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f355h.setAlpha(m96.c((Color.alpha(this.f) / 255.0f) * (i2 / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f355h.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
