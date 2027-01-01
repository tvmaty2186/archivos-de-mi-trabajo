package defpackage;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p74 extends o74 {
    static {
        new Matrix();
        new RectF();
    }

    public p74(View view) {
        super(view);
        ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
    }

    /* JADX WARN: Code duplicated, block: B:130:0x025a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0262  */
    /* JADX WARN: Code duplicated, block: B:55:0x0138  */
    @Override // defpackage.o74
    public final boolean g(View view, MotionEvent motionEvent) {
        xu9 xu9Var;
        ViewParent parent;
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(-view.getPaddingLeft(), -view.getPaddingTop());
        boolean zIsLongClickable = view.isLongClickable();
        GestureDetector gestureDetector = this.f;
        gestureDetector.setIsLongpressEnabled(zIsLongClickable);
        boolean zOnTouchEvent = gestureDetector.onTouchEvent(motionEventObtain);
        this.g.onTouchEvent(motionEventObtain);
        k09 k09Var = this.f3781h;
        o74 o74Var = k09Var.a.a;
        int actionMasked = motionEventObtain.getActionMasked();
        if (actionMasked == 0 || actionMasked == 1) {
            k09Var.a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                k09Var.a();
            } else if (actionMasked != 5) {
                if (actionMasked == 6 && motionEventObtain.getPointerCount() == 2) {
                    k09Var.a();
                }
            } else if (motionEventObtain.getPointerCount() == 2) {
                float degrees = (float) Math.toDegrees(Math.atan2(motionEventObtain.getY(1) - motionEventObtain.getY(0), motionEventObtain.getX(1) - motionEventObtain.getX(0)));
                k09Var.e = degrees;
                k09Var.f = degrees;
                k09Var.d = degrees;
            }
        } else if (motionEventObtain.getPointerCount() >= 2 && (!k09Var.g || k09Var.f3450h)) {
            k09Var.e = (float) Math.toDegrees(Math.atan2(motionEventObtain.getY(1) - motionEventObtain.getY(0), motionEventObtain.getX(1) - motionEventObtain.getX(0)));
            k09Var.b = (motionEventObtain.getX(0) + motionEventObtain.getX(1)) * 0.5f;
            k09Var.c = (motionEventObtain.getY(0) + motionEventObtain.getY(1)) * 0.5f;
            boolean z = k09Var.g;
            if (!z && Math.abs(k09Var.d - k09Var.e) >= 5.0f) {
                k09Var.g = true;
                p74 p74Var = (p74) o74Var;
                og9 og9Var = p74Var.C;
                boolean z2 = og9Var.c() && og9Var.u;
                p74Var.m = z2;
                if (z2) {
                    p74Var.G.f = true;
                }
                k09Var.f3450h = z2;
            }
            if (!z) {
                k09Var.f = k09Var.e;
            } else if (k09Var.g && k09Var.f3450h) {
                og9 og9Var2 = o74Var.C;
                if (og9Var2.c() && og9Var2.u && !o74Var.b()) {
                    if (!o74Var.G.c()) {
                        float f = k09Var.b;
                        o74Var.n = f;
                        float f2 = k09Var.c;
                        o74Var.o = f2;
                        xu9 xu9Var2 = o74Var.D;
                        xu9Var2.a.postRotate(k09Var.e - k09Var.f, f, f2);
                        xu9Var2.g(false, true);
                        o74Var.r = true;
                    }
                    k09Var.f = k09Var.e;
                }
            }
        }
        boolean z3 = zOnTouchEvent || this.l || this.m;
        e();
        re3 re3Var = this.G;
        boolean zC = re3Var.c();
        xu9 xu9Var3 = this.E;
        xu9 xu9Var4 = this.D;
        if (zC && !xu9Var4.equals(xu9Var3)) {
            f();
        }
        if (this.r) {
            this.r = false;
            this.F.c(this.D, this.E, this.n, this.o, true, true, false);
            if (!xu9Var4.equals(xu9Var3)) {
                f();
            }
        }
        boolean z4 = this.s;
        bv9 bv9Var = this.F;
        if (z4 || this.t) {
            this.s = false;
            this.t = false;
            if (!re3Var.c()) {
                float f3 = this.n;
                float f4 = this.o;
                bv9Var.getClass();
                xu9 xu9Var5 = bv9.f;
                xu9Var5.e(xu9Var4);
                if (bv9Var.c(xu9Var5, this.E, f3, f4, true, false, true)) {
                    xu9Var = new xu9();
                    xu9Var.e(xu9Var5);
                } else {
                    xu9Var = null;
                }
                a(xu9Var, false);
            }
        }
        if (motionEventObtain.getActionMasked() == 1 || motionEventObtain.getActionMasked() == 3) {
            this.k = false;
            this.l = false;
            this.m = false;
            re3Var.b();
            if (this.w.isFinished() && !this.u) {
                a(xu9Var4, true);
            }
            e();
        }
        if (!this.j) {
            if (re3Var.c()) {
                this.j = true;
                parent = view.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else {
                int actionMasked2 = motionEventObtain.getActionMasked();
                og9 og9Var3 = this.C;
                if (actionMasked2 == 0 || actionMasked2 == 2) {
                    eo6 eo6Var = bv9Var.c;
                    eo6Var.b(xu9Var4);
                    RectF rectF = eo6Var.b;
                    float f5 = eo6Var.c;
                    RectF rectF2 = o74.I;
                    if (f5 == 0.0f) {
                        rectF2.set(rectF);
                    } else {
                        Matrix matrix = eo6.f;
                        matrix.setRotate(f5, eo6Var.d, eo6Var.e);
                        matrix.mapRect(rectF2, rectF);
                    }
                    boolean z5 = xu9.a(rectF2.width(), 0.0f) > 0 || xu9.a(rectF2.height(), 0.0f) > 0;
                    if (og9Var3.d() && (z5 || og9Var3.z > 0)) {
                        this.j = true;
                        parent = view.getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                } else if (actionMasked2 == 5 && ((og9Var3.c() && og9Var3.t) || (og9Var3.c() && og9Var3.u))) {
                    this.j = true;
                    parent = view.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
        }
        motionEventObtain.recycle();
        return z3;
    }
}
