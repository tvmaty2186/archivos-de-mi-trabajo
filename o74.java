package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import com.alexvasilkov.gestures.GestureController$StateSource;
import com.alexvasilkov.gestures.Settings$Bounds;
import com.alexvasilkov.gestures.Settings$ExitType;
import com.alexvasilkov.gestures.Settings$Fit;
import com.alexvasilkov.gestures.views.GestureFrameLayout;
import com.alexvasilkov.gestures.views.GestureImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o74 implements View.OnTouchListener {
    public static final PointF H = new PointF();
    public static final RectF I = new RectF();
    public static final float[] J = new float[2];
    public final View B;
    public final og9 C;
    public final bv9 F;
    public final re3 G;
    public final int a;
    public final int b;
    public final int c;
    public final sw1 e;
    public final GestureDetector f;
    public final x59 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k09 f3781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3782i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public final OverScroller w;
    public final rq3 x;
    public final eo6 y;
    public final ArrayList d = new ArrayList();
    public float n = Float.NaN;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public GestureController$StateSource v = GestureController$StateSource.NONE;
    public final xu9 z = new xu9();
    public final xu9 A = new xu9();
    public final xu9 D = new xu9();
    public final xu9 E = new xu9();

    public o74(View view) {
        Context context = view.getContext();
        this.B = view;
        og9 og9Var = new og9();
        og9Var.f3807h = 0.0f;
        og9Var.f3808i = 2.0f;
        og9Var.j = -1.0f;
        og9Var.k = 2.0f;
        og9Var.n = false;
        og9Var.o = 17;
        og9Var.p = Settings$Fit.INSIDE;
        og9Var.q = Settings$Bounds.NORMAL;
        og9Var.r = true;
        og9Var.s = true;
        og9Var.t = true;
        og9Var.u = false;
        og9Var.v = false;
        og9Var.w = true;
        og9Var.x = Settings$ExitType.ALL;
        og9Var.A = 300L;
        this.C = og9Var;
        this.F = new bv9(og9Var);
        this.e = new sw1(view, 1, this);
        n74 n74Var = new n74(this);
        this.f = new GestureDetector(context, n74Var);
        x59 x59Var = new x59(context, n74Var);
        long jCurrentTimeMillis = System.currentTimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 3, 0.0f, 0.0f, 0);
        x59Var.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        this.g = x59Var;
        this.f3781h = new k09(n74Var);
        this.G = new re3(view, this);
        this.w = new OverScroller(context);
        this.x = new rq3();
        this.y = new eo6(og9Var);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.a = viewConfiguration.getScaledTouchSlop();
        this.b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.c = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public final boolean a(xu9 xu9Var, boolean z) {
        if (xu9Var != null) {
            xu9 xu9Var2 = null;
            if (z) {
                float f = this.n;
                float f2 = this.o;
                bv9 bv9Var = this.F;
                bv9Var.getClass();
                xu9 xu9Var3 = bv9.f;
                xu9Var3.e(xu9Var);
                if (bv9Var.c(xu9Var3, this.E, f, f2, false, false, true)) {
                    xu9Var2 = new xu9();
                    xu9Var2.e(xu9Var3);
                }
            }
            if (xu9Var2 != null) {
                xu9Var = xu9Var2;
            }
            xu9 xu9Var4 = this.D;
            if (!xu9Var.equals(xu9Var4)) {
                boolean zB = b();
                rq3 rq3Var = this.x;
                if (zB) {
                    rq3Var.b = true;
                    this.u = false;
                    this.n = Float.NaN;
                    this.o = Float.NaN;
                    e();
                }
                i();
                this.u = z;
                xu9 xu9Var5 = this.z;
                xu9Var5.e(xu9Var4);
                xu9 xu9Var6 = this.A;
                xu9Var6.e(xu9Var);
                if (!Float.isNaN(this.n) && !Float.isNaN(this.o)) {
                    float f3 = this.n;
                    float[] fArr = J;
                    fArr[0] = f3;
                    fArr[1] = this.o;
                    Matrix matrix = n96.a;
                    xu9Var5.c(matrix);
                    Matrix matrix2 = n96.b;
                    matrix.invert(matrix2);
                    matrix2.mapPoints(fArr);
                    matrix.set(xu9Var6.a);
                    matrix.mapPoints(fArr);
                    this.p = fArr[0];
                    this.q = fArr[1];
                }
                rq3Var.g = this.C.A;
                rq3Var.b = false;
                rq3Var.f = SystemClock.elapsedRealtime();
                rq3Var.c = 0.0f;
                rq3Var.d = 1.0f;
                rq3Var.e = 0.0f;
                this.e.a();
                e();
                return true;
            }
        }
        return false;
    }

    public final boolean b() {
        return !this.x.b;
    }

    public final int c(float f) {
        if (Math.abs(f) < this.b) {
            return 0;
        }
        float fAbs = Math.abs(f);
        int i2 = this.c;
        return fAbs >= ((float) i2) ? ((int) Math.signum(f)) * i2 : Math.round(f);
    }

    public final void d() {
        re3 re3Var = this.G;
        if (re3Var.c()) {
            re3Var.d = 1.0f;
            re3Var.d();
            re3Var.b();
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            q74 q74Var = (q74) obj;
            int i3 = q74Var.a;
            xu9 xu9Var = this.D;
            switch (i3) {
                case 0:
                    GestureFrameLayout gestureFrameLayout = (GestureFrameLayout) q74Var.b;
                    Matrix matrix = gestureFrameLayout.c;
                    xu9Var.c(matrix);
                    matrix.invert(gestureFrameLayout.d);
                    gestureFrameLayout.invalidate();
                    break;
                case 1:
                    GestureImageView gestureImageView = (GestureImageView) q74Var.b;
                    Matrix matrix2 = gestureImageView.d;
                    xu9Var.c(matrix2);
                    gestureImageView.setImageMatrix(matrix2);
                    break;
            }
        }
        f();
    }

    public final void e() {
        GestureController$StateSource gestureController$StateSource = GestureController$StateSource.NONE;
        if (b() || !this.w.isFinished()) {
            gestureController$StateSource = GestureController$StateSource.ANIMATION;
        } else if (this.k || this.l || this.m) {
            gestureController$StateSource = GestureController$StateSource.USER;
        }
        if (this.v != gestureController$StateSource) {
            this.v = gestureController$StateSource;
        }
    }

    public final void f() {
        xu9 xu9Var = this.E;
        xu9 xu9Var2 = this.D;
        xu9Var.e(xu9Var2);
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            q74 q74Var = (q74) obj;
            switch (q74Var.a) {
                case 0:
                    GestureFrameLayout gestureFrameLayout = (GestureFrameLayout) q74Var.b;
                    Matrix matrix = gestureFrameLayout.c;
                    xu9Var2.c(matrix);
                    matrix.invert(gestureFrameLayout.d);
                    gestureFrameLayout.invalidate();
                    break;
                case 1:
                    GestureImageView gestureImageView = (GestureImageView) q74Var.b;
                    Matrix matrix2 = gestureImageView.d;
                    xu9Var2.c(matrix2);
                    gestureImageView.setImageMatrix(matrix2);
                    break;
                default:
                    adb adbVar = (adb) q74Var.b;
                    o74 o74Var = adbVar.d;
                    o74Var.F.b(adbVar.e);
                    o74Var.F.b(adbVar.f);
                    break;
            }
        }
    }

    public abstract boolean g(View view, MotionEvent motionEvent);

    public final void h() {
        if (b()) {
            this.x.b = true;
            this.u = false;
            this.n = Float.NaN;
            this.o = Float.NaN;
            e();
        }
        i();
        bv9 bv9Var = this.F;
        bv9Var.d = true;
        if (bv9Var.d(this.D)) {
            d();
        } else {
            f();
        }
    }

    public final void i() {
        OverScroller overScroller = this.w;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.forceFinished(true);
        e();
    }

    public final void j() {
        bv9 bv9Var = this.F;
        xu9 xu9Var = this.D;
        bv9Var.b(xu9Var);
        bv9Var.b(this.E);
        bv9Var.b(this.z);
        bv9Var.b(this.A);
        re3 re3Var = this.G;
        bv9 bv9Var2 = re3Var.b.F;
        float f = re3Var.p;
        float f2 = bv9Var2.e;
        if (f2 > 0.0f) {
            f *= f2;
        }
        re3Var.p = f;
        if (bv9Var.d(xu9Var)) {
            d();
        } else {
            f();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f3782i) {
            g(view, motionEvent);
        }
        this.f3782i = false;
        return this.C.b();
    }
}
