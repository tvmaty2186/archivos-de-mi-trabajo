package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wx1 extends Drawable {
    public final List a;
    public final float b;
    public final CustomBackgroundLinearDrawable2$RoundType c;
    public final ux1 d;
    public final float e;
    public final RectF f;
    public final RectF g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f4523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f4524i;
    public LinearGradient j;
    public List k;

    public wx1(List list, float f, CustomBackgroundLinearDrawable2$RoundType customBackgroundLinearDrawable2$RoundType, ux1 ux1Var, float f2, int i2) {
        f = (i2 & 2) != 0 ? 0.0f : f;
        customBackgroundLinearDrawable2$RoundType = (i2 & 4) != 0 ? CustomBackgroundLinearDrawable2$RoundType.ROUND_ALL : customBackgroundLinearDrawable2$RoundType;
        ux1Var = (i2 & 8) != 0 ? null : ux1Var;
        f2 = (i2 & 16) != 0 ? 0.0f : f2;
        list.getClass();
        this.a = list;
        this.b = f;
        this.c = customBackgroundLinearDrawable2$RoundType;
        this.d = ux1Var;
        this.e = f2;
        this.f = new RectF();
        this.g = new RectF();
        this.f4523h = a.b(new ba1(25));
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.f4524i = paint;
        this.k = EmptyList.INSTANCE;
    }

    public final LinearGradient a(ux1 ux1Var) {
        float f;
        float f2;
        float f3;
        int i2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<tx1> list = ux1Var.a;
        for (tx1 tx1Var : list) {
            arrayList.add(Integer.valueOf(tx1Var.a));
            arrayList2.add(Float.valueOf(tx1Var.b));
        }
        if (list.size() == 1) {
            tx1 tx1Var2 = (tx1) CollectionsKt.P(list);
            arrayList.add(Integer.valueOf(tx1Var2.a));
            arrayList2.add(Float.valueOf(tx1Var2.b));
        }
        switch (vx1.$EnumSwitchMapping$0[ux1Var.b.ordinal()]) {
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

    public final Path b(RectF rectF) {
        float[] fArr;
        Path path = new Path();
        CustomBackgroundLinearDrawable2$RoundType customBackgroundLinearDrawable2$RoundType = this.c;
        int i2 = customBackgroundLinearDrawable2$RoundType == null ? -1 : vx1.$EnumSwitchMapping$1[customBackgroundLinearDrawable2$RoundType.ordinal()];
        float f = this.b;
        switch (i2) {
            case 1:
                fArr = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
                break;
            case 2:
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
                break;
            case 3:
                fArr = new float[]{f, f, 0.0f, 0.0f, f, f, 0.0f, 0.0f};
                break;
            case 4:
                fArr = new float[]{0.0f, 0.0f, f, f, 0.0f, 0.0f, f, f};
                break;
            case 5:
                fArr = new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                break;
            case 6:
                fArr = new float[]{0.0f, 0.0f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
                break;
            case 7:
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, 0.0f, 0.0f};
                break;
            case 8:
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
                break;
            case 9:
                fArr = new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
                break;
            case 10:
                fArr = new float[]{0.0f, 0.0f, f, f, f, f, 0.0f, 0.0f};
                break;
            default:
                fArr = new float[]{f, f, f, f, f, f, f, f};
                break;
        }
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        return path;
    }

    public final void c() {
        ux1 ux1Var = this.d;
        this.j = ux1Var != null ? a(ux1Var) : null;
        List list = this.a;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((ux1) it.next()));
        }
        this.k = arrayList;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.k.isEmpty()) {
            c();
        }
        RectF rectF = this.f;
        rectF.setEmpty();
        rectF.set(getBounds());
        Paint paint = this.f4524i;
        int iSaveLayer = canvas.saveLayer(rectF, paint);
        for (LinearGradient linearGradient : this.k) {
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(linearGradient);
            canvas.drawPath(b(rectF), paint);
        }
        canvas.restoreToCount(iSaveLayer);
        LinearGradient linearGradient2 = this.j;
        if (linearGradient2 != null) {
            rectF.set(getBounds());
            float f = getBounds().left;
            float f2 = this.e;
            float f3 = f + f2;
            float f4 = getBounds().top + f2;
            float f5 = getBounds().right - f2;
            float f6 = getBounds().bottom - f2;
            RectF rectF2 = this.g;
            rectF2.set(f3, f4, f5, f6);
            int iSaveLayer2 = canvas.saveLayer(rectF, paint);
            paint.setShader(linearGradient2);
            canvas.drawPath(b(rectF), paint);
            paint.setXfermode((PorterDuffXfermode) this.f4523h.getValue());
            canvas.drawPath(b(rectF2), paint);
            paint.setXfermode(null);
            canvas.restoreToCount(iSaveLayer2);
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
        c();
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
