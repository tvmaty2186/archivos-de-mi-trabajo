package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yu5 implements View.OnTouchListener {
    public static final int r = ViewConfiguration.getTapTimeout();
    public final g60 a;
    public final AccelerateInterpolator b;
    public final i23 c;
    public c6 d;
    public final float[] e;
    public final float[] f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f4662i;
    public final float[] j;
    public final float[] k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final i23 q;

    public yu5(i23 i23Var) {
        g60 g60Var = new g60();
        g60Var.e = Long.MIN_VALUE;
        g60Var.g = -1L;
        g60Var.f = 0L;
        this.a = g60Var;
        this.b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f4662i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.k = fArr5;
        this.c = i23Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f4661h = r;
        g60Var.a = 500;
        g60Var.b = 500;
        this.q = i23Var;
    }

    public static float b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(int i2, float f, float f2, float f3) {
        float fB;
        float interpolation;
        float fB2 = b(this.e[i2] * f2, 0.0f, this.f[i2]);
        float fC = c(f2 - f, fB2) - c(f, fB2);
        AccelerateInterpolator accelerateInterpolator = this.b;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f4 = this.f4662i[i2];
            float f5 = this.j[i2];
            float f6 = this.k[i2];
            float f7 = f4 * f3;
            return fB > 0.0f ? b(fB * f7, f5, f6) : -b((-fB) * f7, f5, f6);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f8 = this.f4662i[i2];
        float f9 = this.j[i2];
        float f10 = this.k[i2];
        float f11 = f8 * f3;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f, float f2) {
        if (f2 != 0.0f) {
            int i2 = this.g;
            if (i2 == 0 || i2 == 1) {
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.o && i2 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i2 == 2 && f < 0.0f) {
                return f / (-f2);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i2 = 0;
        if (this.m) {
            this.o = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        g60 g60Var = this.a;
        int i3 = (int) (jCurrentAnimationTimeMillis - g60Var.e);
        int i4 = g60Var.b;
        if (i3 > i4) {
            i2 = i4;
        } else if (i3 >= 0) {
            i2 = i3;
        }
        g60Var.f2830i = i2;
        g60Var.f2829h = g60Var.a(jCurrentAnimationTimeMillis);
        g60Var.g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        i23 i23Var;
        int count;
        g60 g60Var = this.a;
        float f = g60Var.d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(g60Var.c);
        if (iAbs != 0 && (count = (i23Var = this.q).getCount()) != 0) {
            int childCount = i23Var.getChildCount();
            int firstVisiblePosition = i23Var.getFirstVisiblePosition();
            int i2 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && i23Var.getChildAt(0).getTop() >= 0)) : !(i2 >= count && i23Var.getChildAt(childCount - 1).getBottom() <= i23Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.p
            r1 = 0
            if (r0 != 0) goto L7
            goto L7d
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7d
        L17:
            r7.d()
            return r1
        L1b:
            r7.n = r2
            r7.l = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            i23 r4 = r7.c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            g60 r9 = r7.a
            r9.c = r0
            r9.d = r8
            boolean r8 = r7.o
            if (r8 != 0) goto L7d
            boolean r8 = r7.e()
            if (r8 == 0) goto L7d
            c6 r8 = r7.d
            if (r8 != 0) goto L61
            c6 r8 = new c6
            r9 = 4
            r8.<init>(r7, r9)
            r7.d = r8
        L61:
            r7.o = r2
            r7.m = r2
            boolean r8 = r7.l
            if (r8 != 0) goto L76
            int r8 = r7.f4661h
            if (r8 <= 0) goto L76
            c6 r9 = r7.d
            long r5 = (long) r8
            java.util.WeakHashMap r8 = defpackage.d7b.a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7b
        L76:
            c6 r8 = r7.d
            r8.run()
        L7b:
            r7.l = r2
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu5.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
