package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class g96 extends Drawable implements zh9 {
    public static final Paint x;
    public f96 a;
    public final sh9[] b;
    public final sh9[] c;
    public final BitSet d;
    public boolean e;
    public final Matrix f;
    public final Path g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f2844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f2845i;
    public final RectF j;
    public final Region k;
    public final Region l;
    public bh9 m;
    public final Paint n;
    public final Paint o;
    public final wg9 p;
    public final du4 q;
    public final yf6 r;
    public PorterDuffColorFilter s;
    public PorterDuffColorFilter t;
    public int u;
    public final RectF v;
    public boolean w;

    static {
        Paint paint = new Paint(1);
        x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g96(f96 f96Var) {
        this.b = new sh9[4];
        this.c = new sh9[4];
        this.d = new BitSet(8);
        this.f = new Matrix();
        this.g = new Path();
        this.f2844h = new Path();
        this.f2845i = new RectF();
        this.j = new RectF();
        this.k = new Region();
        this.l = new Region();
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.o = paint2;
        this.p = new wg9();
        this.r = Looper.getMainLooper().getThread() == Thread.currentThread() ? ch9.a : new yf6();
        this.v = new RectF();
        this.w = true;
        this.a = f96Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        v();
        u(getState());
        this.q = new du4(this);
    }

    public void a() {
        invalidateSelf();
    }

    public final void b(RectF rectF, Path path) {
        f96 f96Var = this.a;
        this.r.c(f96Var.a, f96Var.f2750i, rectF, this.q, path);
        if (this.a.f2749h != 1.0f) {
            Matrix matrix = this.f;
            matrix.reset();
            float f = this.a.f2749h;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.v, true);
    }

    public final int c(int i2) {
        f96 f96Var = this.a;
        float f = f96Var.m + 0.0f + f96Var.l;
        v53 v53Var = f96Var.b;
        return v53Var != null ? v53Var.b(f, i2) : i2;
    }

    public final void d(Canvas canvas) {
        this.d.cardinality();
        int i2 = this.a.p;
        Path path = this.g;
        wg9 wg9Var = this.p;
        if (i2 != 0) {
            canvas.drawPath(path, wg9Var.a);
        }
        for (int i3 = 0; i3 < 4; i3++) {
            sh9 sh9Var = this.b[i3];
            int i4 = this.a.o;
            Matrix matrix = sh9.b;
            sh9Var.a(matrix, wg9Var, i4, canvas);
            this.c[i3].a(matrix, wg9Var, this.a.o, canvas);
        }
        if (this.w) {
            int iSin = (int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.a.p));
            int iH = h();
            canvas.translate(-iSin, -iH);
            canvas.drawPath(path, x);
            canvas.translate(iSin, iH);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        PorterDuffColorFilter porterDuffColorFilter = this.s;
        Paint paint = this.n;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i2 = this.a.k;
        paint.setAlpha(((i2 + (i2 >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.t;
        Paint paint2 = this.o;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.a.j);
        int alpha2 = paint2.getAlpha();
        int i3 = this.a.k;
        paint2.setAlpha(((i3 + (i3 >>> 7)) * alpha2) >>> 8);
        boolean z = this.e;
        Path path = this.g;
        if (z) {
            float strokeWidth = j() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            bh9 bh9Var = this.a.a;
            uq3 uq3Var = new uq3();
            uq3Var.a = -strokeWidth;
            bh9 bh9VarH = bh9Var.h(uq3Var);
            this.m = bh9VarH;
            float f = this.a.f2750i;
            RectF rectFG = g();
            RectF rectF = this.j;
            rectF.set(rectFG);
            float strokeWidth2 = j() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth2, strokeWidth2);
            this.r.c(bh9VarH, f, rectF, null, this.f2844h);
            b(g(), path);
            this.e = false;
        }
        f96 f96Var = this.a;
        int i4 = f96Var.n;
        if (i4 != 1 && f96Var.o > 0 && (i4 == 2 || (!l() && !path.isConvex() && Build.VERSION.SDK_INT < 29))) {
            canvas.save();
            canvas.translate((int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.a.p)), h());
            if (this.w) {
                RectF rectF2 = this.v;
                int iWidth = (int) (rectF2.width() - getBounds().width());
                int iHeight = (int) (rectF2.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    j2b.h("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    return;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.a.o * 2) + ((int) rectF2.width()) + iWidth, (this.a.o * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f2 = (getBounds().left - this.a.o) - iWidth;
                float f3 = (getBounds().top - this.a.o) - iHeight;
                canvas2.translate(-f2, -f3);
                d(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f2, f3, (Paint) null);
                bitmapCreateBitmap.recycle();
                canvas.restore();
            } else {
                d(canvas);
                canvas.restore();
            }
        }
        f96 f96Var2 = this.a;
        Paint.Style style = f96Var2.q;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, f96Var2.a, g());
        }
        if (j()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, bh9 bh9Var, RectF rectF) {
        if (!bh9Var.f(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fB = bh9Var.f.b(rectF) * this.a.f2750i;
            canvas.drawRoundRect(rectF, fB, fB, paint);
        }
    }

    public void f(Canvas canvas) {
        bh9 bh9Var = this.m;
        RectF rectFG = g();
        RectF rectF = this.j;
        rectF.set(rectFG);
        boolean zJ = j();
        Paint paint = this.o;
        float strokeWidth = zJ ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        e(canvas, paint, this.f2844h, bh9Var, rectF);
    }

    public final RectF g() {
        Rect bounds = getBounds();
        RectF rectF = this.f2845i;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.a.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.a.n == 2) {
            return;
        }
        if (l()) {
            outline.setRoundRect(getBounds(), i() * this.a.f2750i);
        } else {
            RectF rectFG = g();
            Path path = this.g;
            b(rectFG, path);
            nk.p(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.a.g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.k;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.g;
        b(rectFG, path);
        Region region2 = this.l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final int h() {
        return (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.a.p));
    }

    public final float i() {
        return this.a.a.e.b(g());
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.a.e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.a.getClass();
        ColorStateList colorStateList2 = this.a.d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.a.c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final boolean j() {
        Paint.Style style = this.a.q;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.o.getStrokeWidth() > 0.0f;
    }

    public final void k(Context context) {
        this.a.b = new v53(context);
        w();
    }

    public final boolean l() {
        return this.a.a.f(g());
    }

    public final void m(float f) {
        f96 f96Var = this.a;
        if (f96Var.m != f) {
            f96Var.m = f;
            w();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.a = new f96(this.a);
        return this;
    }

    public final void n(ColorStateList colorStateList) {
        f96 f96Var = this.a;
        if (f96Var.c != colorStateList) {
            f96Var.c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void o(float f) {
        f96 f96Var = this.a;
        if (f96Var.f2750i != f) {
            f96Var.f2750i = f;
            this.e = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z = u(iArr) || v();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final void p() {
        this.a.q = Paint.Style.FILL;
        super.invalidateSelf();
    }

    public final void q() {
        this.p.a(-12303292);
        this.a.getClass();
        super.invalidateSelf();
    }

    public final void r(int i2) {
        f96 f96Var = this.a;
        if (f96Var.n != i2) {
            f96Var.n = i2;
            super.invalidateSelf();
        }
    }

    public final void s(ColorStateList colorStateList) {
        f96 f96Var = this.a;
        if (f96Var.d != colorStateList) {
            f96Var.d = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        f96 f96Var = this.a;
        if (f96Var.k != i2) {
            f96Var.k = i2;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.getClass();
        super.invalidateSelf();
    }

    @Override // defpackage.zh9
    public final void setShapeAppearanceModel(bh9 bh9Var) {
        this.a.a = bh9Var;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i2) {
        setTintList(ColorStateList.valueOf(i2));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.a.e = colorStateList;
        v();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        f96 f96Var = this.a;
        if (f96Var.f != mode) {
            f96Var.f = mode;
            v();
            super.invalidateSelf();
        }
    }

    public final void t(float f) {
        this.a.j = f;
        invalidateSelf();
    }

    public final boolean u(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.a.c == null || color2 == (colorForState2 = this.a.c.getColorForState(iArr, (color2 = (paint2 = this.n).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.a.d == null || color == (colorForState = this.a.d.getColorForState(iArr, (color = (paint = this.o).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean v() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.s;
        PorterDuffColorFilter porterDuffColorFilter3 = this.t;
        f96 f96Var = this.a;
        ColorStateList colorStateList = f96Var.e;
        PorterDuff.Mode mode = f96Var.f;
        if (colorStateList == null || mode == null) {
            int color = this.n.getColor();
            int iC = c(color);
            this.u = iC;
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iC2 = c(colorStateList.getColorForState(getState(), 0));
            this.u = iC2;
            porterDuffColorFilter = new PorterDuffColorFilter(iC2, mode);
        }
        this.s = porterDuffColorFilter;
        this.a.getClass();
        this.t = null;
        this.a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.s) && Objects.equals(porterDuffColorFilter3, this.t)) ? false : true;
    }

    public final void w() {
        f96 f96Var = this.a;
        float f = f96Var.m + 0.0f;
        f96Var.o = (int) Math.ceil(0.75f * f);
        this.a.p = (int) Math.ceil(f * 0.25f);
        v();
        super.invalidateSelf();
    }

    public g96(bh9 bh9Var) {
        this(new f96(bh9Var));
    }

    public g96() {
        this(new bh9());
    }

    public g96(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(bh9.d(context, attributeSet, i2, i3).b());
    }
}
