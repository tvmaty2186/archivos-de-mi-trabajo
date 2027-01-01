package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xx1 extends Drawable {
    public final List a;
    public final float b;
    public final rx1 c;
    public final float d;
    public final float e;
    public final rx1 f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f4599i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final Lazy m;
    public final Paint n;
    public LinearGradient o;
    public LinearGradient p;
    public List q;

    public xx1(List list, float f, rx1 rx1Var, float f2, float f3, rx1 rx1Var2, float f4, float f5, int i2) {
        f = (i2 & 2) != 0 ? 0.0f : f;
        rx1Var = (i2 & 4) != 0 ? null : rx1Var;
        f2 = (i2 & 8) != 0 ? 0.0f : f2;
        f3 = (i2 & 32) != 0 ? 0.0f : f3;
        rx1Var2 = (i2 & 64) != 0 ? null : rx1Var2;
        f4 = (i2 & 128) != 0 ? 0.0f : f4;
        f5 = (i2 & 256) != 0 ? 0.0f : f5;
        list.getClass();
        this.a = list;
        this.b = f;
        this.c = rx1Var;
        this.d = f2;
        this.e = f3;
        this.f = rx1Var2;
        this.g = f4;
        this.f4598h = f5;
        this.f4599i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = a.b(new ba1(24));
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.n = paint;
        this.q = EmptyList.INSTANCE;
    }

    public final LinearGradient a(rx1 rx1Var) {
        float f;
        float f2;
        float f3;
        int i2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<qx1> list = rx1Var.a;
        for (qx1 qx1Var : list) {
            arrayList.add(Integer.valueOf(qx1Var.a));
            arrayList2.add(Float.valueOf(qx1Var.b));
        }
        if (list.size() == 1) {
            qx1 qx1Var2 = (qx1) CollectionsKt.P(list);
            arrayList.add(Integer.valueOf(qx1Var2.a));
            arrayList2.add(Float.valueOf(qx1Var2.b));
        }
        switch (sx1.$EnumSwitchMapping$0[rx1Var.b.ordinal()]) {
            case 1:
                f = getBounds().left;
                f2 = getBounds().top;
                f3 = getBounds().right;
                i2 = getBounds().top;
                break;
            case 2:
                f = getBounds().left;
                f2 = getBounds().top;
                f3 = getBounds().right;
                i2 = getBounds().bottom;
                break;
            case 3:
                f = getBounds().left;
                f2 = getBounds().top;
                f3 = getBounds().left;
                i2 = getBounds().bottom;
                break;
            case 4:
                f = getBounds().right;
                f2 = getBounds().top;
                f3 = getBounds().left;
                i2 = getBounds().bottom;
                break;
            case 5:
                f = getBounds().left;
                f2 = getBounds().bottom;
                f3 = getBounds().right;
                i2 = getBounds().top;
                break;
            case 6:
                f = getBounds().right;
                f2 = getBounds().bottom;
                f3 = getBounds().left;
                i2 = getBounds().top;
                break;
            case 7:
                f = getBounds().right;
                f2 = getBounds().top;
                f3 = getBounds().left;
                i2 = getBounds().top;
                break;
            case 8:
                f = getBounds().left;
                f2 = getBounds().bottom;
                f3 = getBounds().left;
                i2 = getBounds().top;
                break;
            case 9:
                f = getBounds().right;
                f2 = getBounds().top;
                f3 = getBounds().left;
                i2 = getBounds().right;
                break;
            default:
                l2c.g();
                return null;
        }
        return new LinearGradient(f, f2, f3, i2, CollectionsKt.p0(arrayList), CollectionsKt.n0(arrayList2), Shader.TileMode.CLAMP);
    }

    public final void b() {
        rx1 rx1Var = this.c;
        this.o = rx1Var != null ? a(rx1Var) : null;
        rx1 rx1Var2 = this.f;
        this.p = rx1Var2 != null ? a(rx1Var2) : null;
        List list = this.a;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((rx1) it.next()));
        }
        this.q = arrayList;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f;
        canvas.getClass();
        if (this.q.isEmpty()) {
            b();
        }
        RectF rectF = this.f4599i;
        rectF.setEmpty();
        rectF.set(getBounds());
        Paint paint = this.n;
        int iSaveLayer = canvas.saveLayer(rectF, paint);
        Iterator it = this.q.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            f = this.b;
            if (!zHasNext) {
                break;
            }
            LinearGradient linearGradient = (LinearGradient) it.next();
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(linearGradient);
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        canvas.restoreToCount(iSaveLayer);
        LinearGradient linearGradient2 = this.o;
        Lazy lazy = this.m;
        RectF rectF2 = this.j;
        if (linearGradient2 != null) {
            rectF.set(getBounds());
            float f2 = getBounds().left;
            float f3 = this.d;
            rectF2.set(f2 + f3, getBounds().top + f3, getBounds().right - f3, getBounds().bottom - f3);
            int iSaveLayer2 = canvas.saveLayer(rectF, paint);
            paint.setShader(linearGradient2);
            canvas.drawRoundRect(rectF, f, f, paint);
            paint.setXfermode((PorterDuffXfermode) lazy.getValue());
            canvas.drawRoundRect(rectF2, f, f, paint);
            paint.setXfermode(null);
            canvas.restoreToCount(iSaveLayer2);
        }
        LinearGradient linearGradient3 = this.p;
        if (linearGradient3 != null) {
            float f4 = rectF2.left;
            float f5 = this.f4598h;
            float f6 = f4 + f5;
            float f7 = rectF2.top + f5;
            float f8 = rectF2.right - f5;
            float f9 = rectF2.bottom - f5;
            RectF rectF3 = this.k;
            rectF3.set(f6, f7, f8, f9);
            float f10 = rectF3.left;
            float f11 = this.g;
            float f12 = f10 + f11;
            float f13 = rectF3.top + f11;
            float f14 = rectF3.right - f11;
            float f15 = rectF3.bottom - f11;
            RectF rectF4 = this.l;
            rectF4.set(f12, f13, f14, f15);
            int iSaveLayer3 = canvas.saveLayer(rectF3, paint);
            paint.setShader(linearGradient3);
            float f16 = this.e;
            canvas.drawRoundRect(rectF3, f16, f16, paint);
            paint.setXfermode((PorterDuffXfermode) lazy.getValue());
            canvas.drawRoundRect(rectF4, f16, f16, paint);
            paint.setXfermode(null);
            canvas.restoreToCount(iSaveLayer3);
        }
        paint.setShader(null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        b();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }
}
