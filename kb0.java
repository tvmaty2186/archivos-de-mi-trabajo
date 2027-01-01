package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kb0 extends Drawable {
    public final Context a;
    public qq0 b;
    public gz6 c;
    public final float d;
    public RectF e;
    public fm1 f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f3471i;
    public Path j;
    public final Paint k;

    public kb0(Context context, qq0 qq0Var, gz6 gz6Var) {
        context.getClass();
        this.a = context;
        this.b = qq0Var;
        this.c = gz6Var;
        this.d = 0.8f;
        this.g = true;
        this.f3471i = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.f3470h);
        this.k = paint;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        qq0 qq0Var;
        boolean z;
        fm1 fm1Var;
        Path path;
        qq0 qq0Var2;
        fm1 fm1Var2;
        canvas.getClass();
        boolean z2 = this.g;
        RectF rectF = this.f3471i;
        if (z2) {
            this.g = false;
            rectF.set(getBounds());
            gz6 gz6Var = this.c;
            Context context = this.a;
            RectF rectFQ = gz6Var != null ? gz6Var.Q(getLayoutDirection(), context) : null;
            this.e = new RectF(rectFQ != null ? jr0.U(rectFQ.left) : 0.0f, rectFQ != null ? jr0.U(rectFQ.top) : 0.0f, rectFQ != null ? jr0.U(rectFQ.right) : 0.0f, rectFQ != null ? jr0.U(rectFQ.bottom) : 0.0f);
            qq0 qq0Var3 = this.b;
            this.f = qq0Var3 != null ? qq0Var3.c(getLayoutDirection(), context, jr0.S(getBounds().width()), jr0.S(getBounds().height())) : null;
            RectF rectF2 = this.e;
            if (Intrinsics.a(0.0f, rectF2 != null ? Float.valueOf(rectF2.left) : null)) {
                RectF rectF3 = this.e;
                if (Intrinsics.a(0.0f, rectF3 != null ? Float.valueOf(rectF3.top) : null)) {
                    RectF rectF4 = this.e;
                    if (Intrinsics.a(0.0f, rectF4 != null ? Float.valueOf(rectF4.right) : null)) {
                        RectF rectF5 = this.e;
                        if (Intrinsics.a(0.0f, rectF5 != null ? Float.valueOf(rectF5.bottom) : null)) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                } else {
                    z = true;
                }
            } else {
                z = true;
            }
            fm1 fm1Var3 = this.f;
            if (fm1Var3 != null && fm1Var3.a() && (fm1Var2 = this.f) != null && !fm1Var2.b()) {
                Path path2 = this.j;
                if (path2 == null) {
                    path2 = new Path();
                }
                this.j = path2;
                path2.reset();
            }
            if (z && (qq0Var2 = this.b) != null && qq0Var2.b()) {
                float f = rectF.left;
                float f2 = this.d;
                rectF.left = f + f2;
                rectF.top += f2;
                rectF.right -= f2;
                rectF.bottom -= f2;
            }
            qq0 qq0Var4 = this.b;
            if (qq0Var4 != null && qq0Var4.b() && (((fm1Var = this.f) == null || !fm1Var.b()) && (path = this.j) != null)) {
                fm1 fm1Var4 = this.f;
                float fU = fm1Var4 != null ? jr0.U(fm1Var4.a.a) : 0.0f;
                fm1 fm1Var5 = this.f;
                float fU2 = fm1Var5 != null ? jr0.U(fm1Var5.a.b) : 0.0f;
                fm1 fm1Var6 = this.f;
                float fU3 = fm1Var6 != null ? jr0.U(fm1Var6.b.a) : 0.0f;
                fm1 fm1Var7 = this.f;
                float fU4 = fm1Var7 != null ? jr0.U(fm1Var7.b.b) : 0.0f;
                fm1 fm1Var8 = this.f;
                float fU5 = fm1Var8 != null ? jr0.U(fm1Var8.d.a) : 0.0f;
                fm1 fm1Var9 = this.f;
                float fU6 = fm1Var9 != null ? jr0.U(fm1Var9.d.b) : 0.0f;
                fm1 fm1Var10 = this.f;
                float fU7 = fm1Var10 != null ? jr0.U(fm1Var10.c.a) : 0.0f;
                fm1 fm1Var11 = this.f;
                path.addRoundRect(rectF, new float[]{fU, fU2, fU3, fU4, fU5, fU6, fU7, fm1Var11 != null ? jr0.U(fm1Var11.c.b) : 0.0f}, Path.Direction.CW);
            }
        }
        canvas.save();
        Paint paint = this.k;
        if (paint.getAlpha() != 0) {
            fm1 fm1Var12 = this.f;
            if (fm1Var12 == null || !fm1Var12.b() || (qq0Var = this.b) == null || !qq0Var.b()) {
                qq0 qq0Var5 = this.b;
                if (qq0Var5 == null || !qq0Var5.b()) {
                    canvas.drawRect(rectF, paint);
                } else {
                    Path path3 = this.j;
                    if (path3 == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    canvas.drawPath(path3, paint);
                }
            } else {
                fm1 fm1Var13 = this.f;
                float fU8 = fm1Var13 != null ? jr0.U(fm1Var13.a.a) : 0.0f;
                fm1 fm1Var14 = this.f;
                canvas.drawRoundRect(rectF, fU8, fm1Var14 != null ? jr0.U(fm1Var14.a.b) : 0.0f, paint);
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.k.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.g = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.k.setAlpha(m96.c((Color.alpha(this.f3470h) / 255.0f) * (i2 / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
