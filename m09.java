package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m09 {
    public Context a;
    public ViewGroup b;
    public Paint c;
    public RectF d;
    public RectF e;
    public RectF f;
    public Path g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Path f3611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffXfermode f3612i;
    public float[] j;
    public float[] k;
    public int l;
    public int m;
    public int n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;

    public final void a(Canvas canvas) {
        this.c.reset();
        this.g.reset();
        this.c.setAntiAlias(true);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setXfermode(this.f3612i);
        Path path = this.g;
        RectF rectF = this.d;
        float[] fArr = this.j;
        Path.Direction direction = Path.Direction.CCW;
        path.addRoundRect(rectF, fArr, direction);
        this.f3611h.reset();
        this.f3611h.addRect(this.f, direction);
        this.f3611h.op(this.g, Path.Op.DIFFERENCE);
        canvas.drawPath(this.f3611h, this.c);
        this.c.setXfermode(null);
        canvas.restore();
        this.c.setXfermode(null);
        if (this.o > 0.0f) {
            this.c.setStyle(Paint.Style.STROKE);
            this.c.setStrokeWidth(this.o);
            this.c.setColor(this.n);
            this.g.reset();
            this.g.addRoundRect(this.e, this.k, direction);
            canvas.drawPath(this.g, this.c);
        }
    }

    public final void b(Context context, AttributeSet attributeSet, ViewGroup viewGroup) {
        if (viewGroup.getBackground() == null) {
            viewGroup.setBackgroundColor(Color.parseColor("#00000000"));
        }
        viewGroup.setLayerType(0, null);
        this.a = context;
        this.b = viewGroup;
        this.j = new float[8];
        this.k = new float[8];
        this.c = new Paint();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new RectF();
        this.g = new Path();
        this.f3611h = new Path();
        this.f3612i = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.n = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.j);
        if (typedArrayObtainStyledAttributes == null) {
            return;
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(3, dimension);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, dimension);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(9, dimension);
        float dimension5 = typedArrayObtainStyledAttributes.getDimension(1, dimension);
        this.p = typedArrayObtainStyledAttributes.getDimension(8, dimension4 > 0.0f ? dimension4 : dimension2);
        if (dimension4 <= 0.0f) {
            dimension4 = dimension3;
        }
        this.q = typedArrayObtainStyledAttributes.getDimension(10, dimension4);
        if (dimension5 > 0.0f) {
            dimension2 = dimension5;
        }
        this.r = typedArrayObtainStyledAttributes.getDimension(0, dimension2);
        if (dimension5 > 0.0f) {
            dimension3 = dimension5;
        }
        this.s = typedArrayObtainStyledAttributes.getDimension(2, dimension3);
        this.o = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        this.n = typedArrayObtainStyledAttributes.getColor(6, this.n);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void c(int i2, int i3) {
        this.l = i2;
        this.m = i3;
        float[] fArr = this.j;
        float f = this.p;
        float f2 = this.o;
        float f3 = f - f2;
        fArr[1] = f3;
        fArr[0] = f3;
        float f4 = this.q;
        float f5 = f4 - f2;
        fArr[3] = f5;
        fArr[2] = f5;
        float f6 = this.s;
        float f7 = f6 - f2;
        fArr[5] = f7;
        fArr[4] = f7;
        float f8 = this.r;
        float f9 = f8 - f2;
        fArr[7] = f9;
        fArr[6] = f9;
        float[] fArr2 = this.k;
        float f10 = f2 / 2.0f;
        float f11 = f - f10;
        fArr2[1] = f11;
        fArr2[0] = f11;
        float f12 = f4 - f10;
        fArr2[3] = f12;
        fArr2[2] = f12;
        float f13 = f6 - f10;
        fArr2[5] = f13;
        fArr2[4] = f13;
        float f14 = f8 - f10;
        fArr2[7] = f14;
        fArr2[6] = f14;
        RectF rectF = this.d;
        if (rectF != null) {
            rectF.set(f2, f2, i2 - f2, i3 - f2);
        }
        RectF rectF2 = this.e;
        if (rectF2 != null) {
            float f15 = this.o;
            rectF2.set(f15 / 2.0f, f15 / 2.0f, i2 - (f15 / 2.0f), i3 - (f15 / 2.0f));
        }
        RectF rectF3 = this.f;
        if (rectF3 != null) {
            rectF3.set(0.0f, 0.0f, i2, i3);
        }
    }

    public final void d(float f) {
        Context context = this.a;
        if (context == null) {
            return;
        }
        float fO = lb0.o(context, f);
        this.p = fO;
        this.q = fO;
        this.r = fO;
        this.s = fO;
        if (this.b != null) {
            c(this.l, this.m);
            this.b.invalidate();
        }
    }

    public final void e(float f, float f2, float f3, float f4) {
        Context context = this.a;
        if (context == null) {
            return;
        }
        this.p = lb0.o(context, f);
        this.q = lb0.o(this.a, f2);
        this.r = lb0.o(this.a, f3);
        this.s = lb0.o(this.a, f4);
        if (this.b != null) {
            c(this.l, this.m);
            this.b.invalidate();
        }
    }

    public final void f(float f) {
        Context context = this.a;
        if (context == null) {
            return;
        }
        float fO = lb0.o(context, f);
        this.r = fO;
        this.s = fO;
        if (this.b != null) {
            c(this.l, this.m);
            this.b.invalidate();
        }
    }
}
