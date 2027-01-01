package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ak3 extends Drawable implements Drawable.Callback, pia, oia {
    public pia a;
    public final Drawable[] c;
    public final s03[] d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Drawable[] f73i;
    public final int j;
    public int k;
    public int l;
    public long m;
    public final int[] n;
    public final int[] o;
    public int p;
    public final boolean[] q;
    public int r;
    public boolean s;
    public final boolean t;
    public final bd4 b = new bd4();
    public final Rect e = new Rect();
    public boolean f = false;
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f72h = false;

    public ak3(Drawable[] drawableArr) {
        Drawable[] drawableArr2;
        this.c = drawableArr;
        int i2 = 0;
        while (true) {
            drawableArr2 = this.c;
            if (i2 >= drawableArr2.length) {
                break;
            }
            ofa.T(drawableArr2[i2], this, this);
            i2++;
        }
        this.d = new s03[drawableArr2.length];
        this.t = true;
        if (!(drawableArr.length >= 1)) {
            j2b.h("At least one layer required!");
            throw null;
        }
        this.f73i = drawableArr;
        int[] iArr = new int[drawableArr.length];
        this.n = iArr;
        int[] iArr2 = new int[drawableArr.length];
        this.o = iArr2;
        this.p = 255;
        boolean[] zArr = new boolean[drawableArr.length];
        this.q = zArr;
        this.r = 0;
        this.j = 2;
        this.k = 2;
        Arrays.fill(iArr, 0);
        iArr[0] = 255;
        Arrays.fill(iArr2, 0);
        iArr2[0] = 255;
        Arrays.fill(zArr, false);
        zArr[0] = true;
    }

    public final void a() {
        this.r--;
        invalidateSelf();
    }

    public final void b() {
        this.k = 2;
        for (int i2 = 0; i2 < this.f73i.length; i2++) {
            this.o[i2] = this.q[i2] ? 255 : 0;
        }
        invalidateSelf();
    }

    public final Drawable c(int i2) {
        gf8.h(Boolean.valueOf(i2 >= 0));
        Drawable[] drawableArr = this.c;
        gf8.h(Boolean.valueOf(i2 < drawableArr.length));
        return drawableArr[i2];
    }

    public final Drawable d(Drawable drawable, int i2) {
        gf8.h(Boolean.valueOf(i2 >= 0));
        Drawable[] drawableArr = this.c;
        gf8.h(Boolean.valueOf(i2 < drawableArr.length));
        Drawable drawable2 = drawableArr[i2];
        if (drawable != drawable2) {
            if (drawable != null && this.f72h) {
                drawable.mutate();
            }
            ofa.T(drawableArr[i2], null, null);
            ofa.T(drawable, null, null);
            ofa.U(drawable, this.b);
            ofa.e(drawable, this);
            ofa.T(drawable, this, this);
            this.g = false;
            drawableArr[i2] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean zE;
        int i2;
        int i3 = this.k;
        Drawable[] drawableArr = this.f73i;
        int[] iArr = this.o;
        if (i3 == 0) {
            System.arraycopy(iArr, 0, this.n, 0, drawableArr.length);
            this.m = SystemClock.uptimeMillis();
            zE = e(this.l == 0 ? 1.0f : 0.0f);
            if (!this.s && (i2 = this.j) >= 0) {
                boolean[] zArr = this.q;
                if (i2 < zArr.length && zArr[i2]) {
                    this.s = true;
                }
            }
            this.k = zE ? 2 : 1;
        } else if (i3 != 1) {
            zE = true;
        } else {
            gf8.n(this.l > 0);
            zE = e((SystemClock.uptimeMillis() - this.m) / this.l);
            this.k = zE ? 2 : 1;
        }
        for (int i4 = 0; i4 < drawableArr.length; i4++) {
            Drawable drawable = drawableArr[i4];
            int iCeil = (int) Math.ceil(((double) (iArr[i4] * this.p)) / 255.0d);
            if (drawable != null && iCeil > 0) {
                this.r++;
                if (this.t) {
                    drawable.mutate();
                }
                drawable.setAlpha(iCeil);
                this.r--;
                drawable.draw(canvas);
            }
        }
        if (!zE) {
            invalidateSelf();
        } else if (this.s) {
            this.s = false;
        }
    }

    public final boolean e(float f) {
        boolean z = true;
        for (int i2 = 0; i2 < this.f73i.length; i2++) {
            boolean z2 = this.q[i2];
            int i3 = (int) (((z2 ? 1 : -1) * 255 * f) + this.n[i2]);
            int[] iArr = this.o;
            iArr[i2] = i3;
            if (i3 < 0) {
                iArr[i2] = 0;
            }
            if (iArr[i2] > 255) {
                iArr[i2] = 255;
            }
            if (z2 && iArr[i2] < 255) {
                z = false;
            }
            if (!z2 && iArr[i2] > 0) {
                z = false;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i2 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicHeight());
            }
            i2++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i2 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicWidth());
            }
            i2++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable[] drawableArr = this.c;
        if (drawableArr.length == 0) {
            return -2;
        }
        int iResolveOpacity = -1;
        for (int i2 = 1; i2 < drawableArr.length; i2++) {
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawable.getOpacity());
            }
        }
        return iResolveOpacity;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        int i2 = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                Rect rect2 = this.e;
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i2++;
        }
    }

    @Override // defpackage.pia
    public final void i(RectF rectF) {
        pia piaVar = this.a;
        if (piaVar != null) {
            piaVar.i(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.r == 0) {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (!this.g) {
            this.f = false;
            int i2 = 0;
            while (true) {
                Drawable[] drawableArr = this.c;
                boolean z = true;
                if (i2 >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i2];
                boolean z2 = this.f;
                if (drawable == null || !drawable.isStateful()) {
                    z = false;
                }
                this.f = z2 | z;
                i2++;
            }
            this.g = true;
        }
        return this.f;
    }

    @Override // defpackage.pia
    public final void k(Matrix matrix) {
        pia piaVar = this.a;
        if (piaVar != null) {
            piaVar.k(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        int i2 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                this.f72h = true;
                return this;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                drawable.mutate();
            }
            i2++;
        }
    }

    @Override // defpackage.oia
    public final void n(pia piaVar) {
        this.a = piaVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i2 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i2) {
        int i3 = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null && drawable.setLevel(i2)) {
                z = true;
            }
            i3++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int i2 = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null && drawable.setState(iArr)) {
                z = true;
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        if (this.p != i2) {
            this.p = i2;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        bd4 bd4Var = this.b;
        bd4Var.f = colorFilter;
        int i2 = 0;
        bd4Var.b = colorFilter != null;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        this.b.d = z ? 1 : 0;
        int i2 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                drawable.setDither(z);
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z) {
        this.b.e = z ? 1 : 0;
        int i2 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                drawable.setFilterBitmap(z);
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        int i2 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                drawable.setHotspot(f, f2);
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        int i2 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i2 >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                drawable.setVisible(z, z2);
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
