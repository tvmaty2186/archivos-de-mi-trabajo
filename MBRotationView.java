package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class MBRotationView extends FrameLayout {
    private Camera a;
    private Matrix b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1298i;
    private int j;
    private float k;
    private float l;
    private boolean m;
    private boolean n;
    private boolean o;
    Runnable p;

    public MBRotationView(Context context) {
        super(context);
        this.e = 40;
        this.f = 20;
        this.g = 0;
        this.f1297h = 0;
        this.j = 0;
        this.k = 0.5f;
        this.l = 0.9f;
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.this.b();
            }
        };
        a();
    }

    private void a(Canvas canvas, int i2, int i3, int i4) {
        canvas.save();
        this.a.save();
        this.b.reset();
        float f = i2;
        this.a.translate(0.0f, f, 0.0f);
        this.a.rotateX(this.g);
        this.a.translate(0.0f, f, 0.0f);
        if (i2 == 0) {
            boolean z = this.o;
            int i5 = this.c;
            if (z) {
                b(i5, this.e, i4);
            } else {
                b(-i5, -this.e, i4);
            }
        } else if (i2 > 0) {
            b(this.c, this.e, i4);
        } else if (i2 < 0) {
            b(-this.c, -this.e, i4);
        }
        this.a.getMatrix(this.b);
        this.a.restore();
        this.b.preTranslate((-getWidth()) / 2, -i3);
        this.b.postTranslate(getWidth() / 2, i3);
        canvas.concat(this.b);
        View childAt = getChildAt(c(i4));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    private void b(Canvas canvas, int i2, int i3, int i4) {
        canvas.save();
        this.a.save();
        this.b.reset();
        float f = i2;
        this.a.translate(f, 0.0f, 0.0f);
        this.a.rotateY(this.g);
        this.a.translate(f, 0.0f, 0.0f);
        if (i2 == 0) {
            boolean z = this.o;
            int i5 = this.d;
            if (z) {
                a(i5, this.e, i4);
            } else {
                a(-i5, -this.e, i4);
            }
        } else if (i2 > 0) {
            a(this.d, this.e, i4);
        } else if (i2 < 0) {
            a(-this.d, -this.e, i4);
        }
        this.a.getMatrix(this.b);
        this.a.restore();
        this.b.preTranslate(-i3, (-getHeight()) / 2);
        this.b.postTranslate(i3, getHeight() / 2);
        canvas.concat(this.b);
        View childAt = getChildAt(c(i4));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016 A[PHI: r0
      0x0016: PHI (r0v4 int) = (r0v2 int), (r0v5 int) binds: [B:16:0x0020, B:12:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0019 A[PHI: r0
      0x0019: PHI (r0v3 int) = (r0v2 int), (r0v5 int) binds: [B:16:0x0020, B:12:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    private int c(int i2) {
        int i3;
        int i4;
        if (i2 == 0) {
            boolean z = this.o;
            int i5 = this.f1297h;
            i3 = z ? i5 - 2 : i5 + 2;
        } else if (i2 == 1) {
            boolean z2 = this.o;
            i4 = this.f1297h;
            if (z2) {
                i3 = i4 + 1;
            } else {
                i3 = i4 - 1;
            }
        } else if (i2 != 2) {
            i3 = i2 != 3 ? 0 : this.f1297h;
        } else {
            boolean z3 = this.o;
            i4 = this.f1297h;
            if (z3) {
                i3 = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        int childCount = i3 % getChildCount();
        return childCount >= 0 ? childCount : getChildCount() + childCount;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (getChildCount() == 0) {
            return;
        }
        if (this.n) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6 = i4 - i2;
        float f = i6;
        float f2 = this.k;
        int i7 = (int) (((1.0f - f2) * f) / 2.0f);
        int i8 = i5 - i3;
        float f3 = i8;
        float f4 = this.l;
        int i9 = (int) (((1.0f - f4) * f3) / 2.0f);
        this.c = (int) (f3 * f4);
        this.d = (int) (f * f2);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            childAt.layout(i7, i9, i6 - i7, i8 - i9);
            childAt.setClickable(true);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            int i11 = layoutParams.width;
            int i12 = this.d;
            if (i11 != i12) {
                layoutParams.width = i12;
                layoutParams.height = this.c;
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public void setAutoscroll(boolean z) {
        if (z) {
            postDelayed(this.p, 1000 / this.f);
        }
        this.m = z;
    }

    public void setHeightRatio(float f) {
        this.l = f;
    }

    public void setRotateV(boolean z) {
        this.n = z;
        invalidate();
    }

    public void setWidthRatio(float f) {
        this.k = f;
    }

    public MBRotationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 40;
        this.f = 20;
        this.g = 0;
        this.f1297h = 0;
        this.j = 0;
        this.k = 0.5f;
        this.l = 0.9f;
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.this.b();
            }
        };
        a();
    }

    public MBRotationView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.e = 40;
        this.f = 20;
        this.g = 0;
        this.f1297h = 0;
        this.j = 0;
        this.k = 0.5f;
        this.l = 0.9f;
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.this.b();
            }
        };
        a();
    }

    private void a() {
        this.a = new Camera();
        this.b = new Matrix();
        setWillNotDraw(false);
    }

    private void b(int i2, int i3, int i4) {
        float f = (-i2) / 2.0f;
        if (i4 == 0) {
            this.a.translate(0.0f, f, 0.0f);
            float f2 = -i3;
            this.a.rotateX(f2);
            this.a.translate(0.0f, f, 0.0f);
            this.a.translate(0.0f, f, 0.0f);
            this.a.rotateX(f2);
            this.a.translate(0.0f, f, 0.0f);
            return;
        }
        if (i4 == 1) {
            this.a.translate(0.0f, f, 0.0f);
            this.a.rotateX(i3);
            this.a.translate(0.0f, f, 0.0f);
        } else if (i4 != 2) {
            if (i4 != 3) {
                return;
            }
            this.a.rotateX(0.0f);
        } else {
            this.a.translate(0.0f, f, 0.0f);
            this.a.rotateX(-i3);
            this.a.translate(0.0f, f, 0.0f);
        }
    }

    private void a(Canvas canvas) {
        int width = getWidth() / 2;
        int i2 = ((this.g * this.d) / 2) / this.e;
        b(canvas, i2, width, 0);
        b(canvas, i2, width, 1);
        if (Math.abs(this.g) > this.e / 2) {
            b(canvas, i2, width, 3);
            b(canvas, i2, width, 2);
        } else {
            b(canvas, i2, width, 2);
            b(canvas, i2, width, 3);
        }
    }

    private void a(int i2) {
        int i3 = this.e;
        int i4 = this.f1298i - (i2 / i3);
        this.g = i2 % i3;
        b(i4);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (getChildCount() == 0) {
            return;
        }
        int i2 = this.g - 1;
        this.g = i2;
        this.f1298i = this.f1297h;
        a(i2);
        if (this.m) {
            postDelayed(this.p, 1000 / this.f);
        }
    }

    private void a(int i2, int i3, int i4) {
        if (i4 == 0) {
            float f = (-i2) / 2;
            this.a.translate(f, 0.0f, 0.0f);
            float f2 = -i3;
            this.a.rotateY(f2);
            this.a.translate(f, 0.0f, 0.0f);
            this.a.translate(f, 0.0f, 0.0f);
            this.a.rotateY(f2);
            this.a.translate(f, 0.0f, 0.0f);
            return;
        }
        if (i4 == 1) {
            float f3 = i2 / 2;
            this.a.translate(f3, 0.0f, 0.0f);
            this.a.rotateY(i3);
            this.a.translate(f3, 0.0f, 0.0f);
            return;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                return;
            }
            this.a.rotateY(0.0f);
        } else {
            float f4 = (-i2) / 2;
            this.a.translate(f4, 0.0f, 0.0f);
            this.a.rotateY(-i3);
            this.a.translate(f4, 0.0f, 0.0f);
        }
    }

    private void b(Canvas canvas) {
        int height = getHeight() / 2;
        int i2 = ((this.g * this.c) / 2) / this.e;
        a(canvas, i2, height, 0);
        a(canvas, i2, height, 1);
        if (Math.abs(this.g) > this.e / 2) {
            a(canvas, i2, height, 3);
            a(canvas, i2, height, 2);
        } else {
            a(canvas, i2, height, 2);
            a(canvas, i2, height, 3);
        }
    }

    private void b(int i2) {
        int iC;
        this.f1297h = i2;
        if (Math.abs(this.g) > this.e / 2) {
            iC = c(2);
        } else {
            iC = c(3);
        }
        if (this.j != iC) {
            this.j = iC;
        }
    }
}
