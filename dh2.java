package defpackage;

import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class dh2 extends c13 {
    public static final ch2 q = new ch2();
    public final r13 l;
    public final xs9 m;
    public final ws9 n;
    public final q13 o;
    public boolean p;

    public dh2(Context context, sg0 sg0Var, r13 r13Var) {
        super(context, sg0Var);
        this.p = false;
        this.l = r13Var;
        this.o = new q13();
        xs9 xs9Var = new xs9();
        this.m = xs9Var;
        xs9Var.b = 1.0d;
        xs9Var.c = false;
        xs9Var.a(50.0f);
        ws9 ws9Var = new ws9(this);
        this.n = ws9Var;
        ws9Var.m = xs9Var;
        if (this.f393h != 1.0f) {
            this.f393h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // defpackage.c13
    public final boolean d(boolean z, boolean z2, boolean z3) {
        boolean zD = super.d(z, z2, z3);
        no noVar = this.c;
        ContentResolver contentResolver = this.a.getContentResolver();
        noVar.getClass();
        float f = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f == 0.0f) {
            this.p = true;
            return zD;
        }
        this.p = false;
        this.m.a(50.0f / f);
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            Rect bounds = getBounds();
            float fB = b();
            ObjectAnimator objectAnimator = this.d;
            boolean z = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.e;
            boolean z2 = objectAnimator2 != null && objectAnimator2.isRunning();
            r13 r13Var = this.l;
            r13Var.a.a();
            r13Var.a(canvas, bounds, fB, z, z2);
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.f394i;
            paint.setStyle(style);
            paint.setAntiAlias(true);
            sg0 sg0Var = this.b;
            int i2 = sg0Var.c[0];
            q13 q13Var = this.o;
            q13Var.c = i2;
            int iN = sg0Var.g;
            r13 r13Var2 = this.l;
            if (iN > 0) {
                if (!(r13Var2 instanceof ts5)) {
                    iN = (int) ((w34.n(q13Var.b, 0.0f, 0.01f) * iN) / 0.01f);
                }
                this.l.d(canvas, paint, q13Var.b, 1.0f, sg0Var.d, this.j, iN);
            } else {
                r13Var2.d(canvas, paint, 0.0f, 1.0f, sg0Var.d, this.j, 0);
            }
            int i3 = this.j;
            r13 r13Var3 = this.l;
            r13Var3.c(canvas, paint, q13Var, i3);
            r13Var3.b(canvas, paint, sg0Var.c[0], this.j);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.l.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.l.f();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.n.c();
        this.o.b = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i2) {
        boolean z = this.p;
        q13 q13Var = this.o;
        ws9 ws9Var = this.n;
        if (z) {
            ws9Var.c();
            q13Var.b = i2 / 10000.0f;
            invalidateSelf();
        } else {
            ws9Var.b = q13Var.b * 10000.0f;
            ws9Var.c = true;
            ws9Var.a(i2);
        }
        return true;
    }
}
