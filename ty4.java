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
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ty4 extends Drawable {
    public final Context a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public gz6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public qq0 f4241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f4242i;

    public ty4(Context context, int i2, float f, float f2, float f3, float f4, gz6 gz6Var, qq0 qq0Var) {
        context.getClass();
        this.a = context;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = gz6Var;
        this.f4241h = qq0Var;
        Paint paint = new Paint();
        paint.setColor(i2);
        float fU = jr0.U(f3 * 0.5f);
        float f5 = fU > 0.5f ? (fU - 0.5f) / 0.57735f : 0.0f;
        if (f5 > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(f5, BlurMaskFilter.Blur.NORMAL));
        }
        this.f4242i = paint;
    }

    public static float a(float f, Float f2) {
        float fFloatValue = f - (f2 != null ? f2.floatValue() : 0.0f);
        if (fFloatValue < 0.0f) {
            return 0.0f;
        }
        return fFloatValue;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x008e  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        fm1 fm1Var;
        RectF rectF;
        float[] fArr;
        Canvas canvas2;
        float[] fArr2 = d94.b;
        canvas.getClass();
        qq0 qq0Var = this.f4241h;
        Context context = this.a;
        fm1 fm1VarC = qq0Var != null ? qq0Var.c(getLayoutDirection(), context, jr0.S(getBounds().width()), jr0.S(getBounds().height())) : null;
        if (fm1VarC != null) {
            fs1 fs1Var = fm1VarC.a;
            if (fm1VarC.a()) {
                fs1 fs1Var2 = fm1VarC.d;
                fs1 fs1Var3 = fm1VarC.c;
                fs1 fs1Var4 = fm1VarC.b;
                fm1Var = new fm1(new fs1(jr0.U(fs1Var.a), jr0.U(fs1Var.b)), new fs1(jr0.U(fs1Var4.a), jr0.U(fs1Var4.b)), new fs1(jr0.U(fs1Var3.a), jr0.U(fs1Var3.b)), new fs1(jr0.U(fs1Var2.a), jr0.U(fs1Var2.b)));
            } else {
                fm1Var = null;
            }
        } else {
            fm1Var = null;
        }
        gz6 gz6Var = this.g;
        if (gz6Var != null) {
            RectF rectFQ = gz6Var.Q(getLayoutDirection(), context);
            rectF = new RectF(jr0.U(rectFQ.left), jr0.U(rectFQ.top), jr0.U(rectFQ.right), jr0.U(rectFQ.bottom));
        } else {
            rectF = null;
        }
        RectF rectF2 = new RectF(getBounds().left + (rectF != null ? rectF.left : 0.0f), getBounds().top + (rectF != null ? rectF.top : 0.0f), getBounds().right - (rectF != null ? rectF.right : 0.0f), getBounds().bottom - (rectF != null ? rectF.bottom : 0.0f));
        if (fm1Var != null) {
            fs1 fs1Var5 = fm1Var.c;
            fs1 fs1Var6 = fm1Var.d;
            fs1 fs1Var7 = fm1Var.b;
            fs1 fs1Var8 = fm1Var.a;
            fArr = new float[]{a(fs1Var8.a, rectF != null ? Float.valueOf(rectF.left) : null), a(fs1Var8.b, rectF != null ? Float.valueOf(rectF.top) : null), a(fs1Var7.a, rectF != null ? Float.valueOf(rectF.right) : null), a(fs1Var7.b, rectF != null ? Float.valueOf(rectF.top) : null), a(fs1Var6.a, rectF != null ? Float.valueOf(rectF.right) : null), a(fs1Var6.b, rectF != null ? Float.valueOf(rectF.bottom) : null), a(fs1Var5.a, rectF != null ? Float.valueOf(rectF.left) : null), a(fs1Var5.b, rectF != null ? Float.valueOf(rectF.bottom) : null)};
        } else {
            fArr = null;
        }
        float fU = jr0.U(this.c);
        float fU2 = jr0.U(this.d);
        float fU3 = jr0.U(this.f);
        RectF rectF3 = new RectF(rectF2);
        if (2.0f * fU3 > rectF2.width()) {
            rectF3.setEmpty();
        } else {
            rectF3.inset(fU3, fU3);
        }
        rectF3.offset(fU, fU2);
        float fU4 = jr0.U(this.e);
        float f = fU4 > 0.5f ? (fU4 - 0.5f) / 0.57735f : 0.0f;
        RectF rectF4 = new RectF(rectF3);
        rectF4.set(rectF2);
        float f2 = -f;
        rectF4.inset(f2, f2);
        rectF4.union(new RectF(rectF3));
        int iSave = canvas.save();
        Paint paint = this.f4242i;
        if (fArr != null) {
            Path path = new Path();
            path.addRoundRect(rectF2, fArr, Path.Direction.CW);
            canvas.clipPath(path);
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f3 : fArr) {
                arrayList.add(Float.valueOf(in7.h(f3, -fU3)));
            }
            canvas2 = canvas;
            canvas2.drawDoubleRoundRect(rectF4, fArr2, rectF3, CollectionsKt.n0(arrayList), paint);
        } else {
            canvas2 = canvas;
            canvas2.clipRect(rectF2);
            canvas2.drawDoubleRoundRect(rectF4, fArr2, rectF3, fArr2, paint);
        }
        canvas2.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.f4242i.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f4242i.setAlpha(m96.c((Color.alpha(this.b) / 255.0f) * (i2 / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f4242i.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
