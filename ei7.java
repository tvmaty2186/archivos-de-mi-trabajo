package defpackage;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ei7 extends Drawable {
    public final Context a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public qq0 f;
    public final Paint g;

    public ei7(Context context, int i2, float f, float f2, float f3, float f4, qq0 qq0Var) {
        context.getClass();
        this.a = context;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = f4;
        this.f = qq0Var;
        Paint paint = new Paint();
        paint.setColor(i2);
        float fU = jr0.U(f3 * 0.5f);
        float f5 = fU > 0.5f ? (fU - 0.5f) / 0.57735f : 0.0f;
        if (f5 > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(f5, BlurMaskFilter.Blur.NORMAL));
        }
        this.g = paint;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0166  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        fm1 fm1Var;
        canvas.getClass();
        float fS = jr0.S(getBounds().width());
        float fS2 = jr0.S(getBounds().height());
        qq0 qq0Var = this.f;
        if (qq0Var != null) {
            fm1 fm1VarC = qq0Var.c(getLayoutDirection(), this.a, fS, fS2);
            fs1 fs1Var = fm1VarC.d;
            fs1 fs1Var2 = fm1VarC.c;
            fs1 fs1Var3 = fm1VarC.b;
            fs1 fs1Var4 = fm1VarC.a;
            fm1Var = new fm1(new fs1(jr0.U(fs1Var4.a), jr0.U(fs1Var4.b)), new fs1(jr0.U(fs1Var3.a), jr0.U(fs1Var3.b)), new fs1(jr0.U(fs1Var2.a), jr0.U(fs1Var2.b)), new fs1(jr0.U(fs1Var.a), jr0.U(fs1Var.b)));
        } else {
            fm1Var = null;
        }
        float fU = jr0.U(this.e);
        RectF rectF = new RectF(getBounds());
        float f = -fU;
        rectF.inset(f, f);
        rectF.offset(jr0.U(this.c), jr0.U(this.d));
        int iSave = canvas.save();
        Paint paint = this.g;
        if (fm1Var != null) {
            fs1 fs1Var5 = fm1Var.a;
            if (fm1Var.a()) {
                RectF rectF2 = new RectF(getBounds());
                rectF2.inset(0.4f, 0.4f);
                Path path = new Path();
                float f2 = fs1Var5.a;
                float f3 = fs1Var5.b;
                fs1 fs1Var6 = fm1Var.b;
                float f4 = fs1Var6.a;
                float f5 = fs1Var6.b;
                fs1 fs1Var7 = fm1Var.d;
                float f6 = fs1Var7.a;
                float f7 = fs1Var7.b;
                fs1 fs1Var8 = fm1Var.c;
                float[] fArr = {f2, f3, f4, f5, f6, f7, fs1Var8.a, fs1Var8.b};
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr, direction);
                canvas.clipOutPath(path);
                Path path2 = new Path();
                path2.addRoundRect(rectF, new float[]{in7.h(fs1Var5.a, fU), in7.h(fs1Var5.b, fU), in7.h(fs1Var6.a, fU), in7.h(fs1Var6.b, fU), in7.h(fs1Var7.a, fU), in7.h(fs1Var7.b, fU), in7.h(fs1Var8.a, fU), in7.h(fs1Var8.b, fU)}, direction);
                canvas.drawPath(path2, paint);
            } else {
                canvas.clipOutRect(getBounds());
                canvas.drawRect(rectF, paint);
            }
        } else {
            canvas.clipOutRect(getBounds());
            canvas.drawRect(rectF, paint);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.g.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.g.setAlpha(m96.c((Color.alpha(this.b) / 255.0f) * (i2 / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.g.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
