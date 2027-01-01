package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class MBridgeImageView extends ImageView {
    private Xfermode a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1302i;
    private int j;
    private float[] k;
    private float[] l;
    private RectF m;
    private RectF n;
    private boolean o;
    private boolean p;
    private Path q;
    private Paint r;

    public MBridgeImageView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.q = new Path();
        this.r = new Paint();
        this.k = new float[8];
        this.l = new float[8];
        this.n = new RectF();
        this.m = new RectF();
        this.a = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    private void a() {
        if (this.k == null || this.l == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            try {
                float[] fArr = this.k;
                if (i2 >= fArr.length) {
                    return;
                }
                float f = this.d;
                fArr[i2] = f;
                this.l[i2] = f - (this.f1302i / 2.0f);
                i2++;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    private void b() {
        int i2;
        int i3;
        int i4;
        try {
            if (this.k == null || this.l == null) {
                return;
            }
            int i5 = 0;
            while (true) {
                i2 = 2;
                if (i5 >= 2) {
                    break;
                }
                float[] fArr = this.k;
                float f = this.e;
                fArr[i5] = f;
                this.l[i5] = f - (this.f1302i / 2.0f);
                i5++;
            }
            while (true) {
                i3 = 4;
                if (i2 >= 4) {
                    break;
                }
                float[] fArr2 = this.k;
                float f2 = this.f;
                fArr2[i2] = f2;
                this.l[i2] = f2 - (this.f1302i / 2.0f);
                i2++;
            }
            while (true) {
                if (i3 >= 6) {
                    break;
                }
                float[] fArr3 = this.k;
                float f3 = this.g;
                fArr3[i3] = f3;
                this.l[i3] = f3 - (this.f1302i / 2.0f);
                i3++;
            }
            for (i4 = 6; i4 < 8; i4++) {
                float[] fArr4 = this.k;
                float f4 = this.f1301h;
                fArr4[i4] = f4;
                this.l[i4] = f4 - (this.f1302i / 2.0f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void c() {
        RectF rectF = this.n;
        if (rectF != null) {
            float f = this.f1302i / 2.0f;
            rectF.set(f, f, this.b - f, this.c - f);
        }
    }

    private void d() {
        RectF rectF = this.m;
        if (rectF != null) {
            rectF.set(0.0f, 0.0f, this.b, this.c);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        try {
            canvas.saveLayer(this.m, null, 31);
            int i2 = this.b;
            int i3 = this.f1302i * 2;
            float f = (i2 - i3) * 1.0f;
            float f2 = i2;
            int i4 = this.c;
            float f3 = i4;
            canvas.scale(f / f2, ((i4 - i3) * 1.0f) / f3, f2 / 2.0f, f3 / 2.0f);
            super.onDraw(canvas);
            Paint paint = this.r;
            if (paint != null) {
                paint.reset();
                this.r.setAntiAlias(true);
                this.r.setStyle(Paint.Style.FILL);
                this.r.setXfermode(this.a);
            }
            Path path = this.q;
            if (path != null) {
                path.reset();
                this.q.addRoundRect(this.m, this.l, Path.Direction.CCW);
            }
            canvas.drawPath(this.q, this.r);
            Paint paint2 = this.r;
            if (paint2 != null) {
                paint2.setXfermode(null);
            }
            canvas.restore();
            if (this.o) {
                a(canvas);
            }
        } catch (Exception e) {
            q0.a("MBridgeImageView", e.getMessage());
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.b = i2;
        this.c = i3;
        if (this.p) {
            b();
        } else {
            a();
        }
        c();
        d();
    }

    public void setBorder(int i2, int i3, int i4) {
        this.o = true;
        this.f1302i = i3;
        this.j = i4;
        this.d = i2;
    }

    public void setCornerRadius(int i2) {
        this.d = i2;
    }

    public void setCustomBorder(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.o = true;
        this.p = true;
        this.f1302i = i6;
        this.j = i7;
        this.e = i2;
        this.g = i4;
        this.f = i3;
        this.f1301h = i5;
    }

    private void a(Canvas canvas, int i2, int i3, RectF rectF, float[] fArr) {
        try {
            a(i2, i3);
            Path path = this.q;
            if (path != null) {
                path.addRoundRect(rectF, fArr, Path.Direction.CCW);
            }
            if (canvas != null) {
                canvas.drawPath(this.q, this.r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(int i2, int i3) {
        Path path = this.q;
        if (path != null) {
            path.reset();
        }
        Paint paint = this.r;
        if (paint != null) {
            paint.setStrokeWidth(i2);
            this.r.setColor(i3);
            this.r.setStyle(Paint.Style.STROKE);
        }
    }

    private void a(Canvas canvas) {
        a(canvas, this.f1302i, this.j, this.n, this.k);
    }

    public MBridgeImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBridgeImageView(Context context) {
        this(context, null);
    }
}
