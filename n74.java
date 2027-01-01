package defpackage;

import android.graphics.Matrix;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.alexvasilkov.gestures.Settings$ExitType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n74 implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ o74 a;

    public n74(o74 o74Var) {
        this.a = o74Var;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        p74 p74Var = (p74) this.a;
        og9 og9Var = p74Var.C;
        if (!og9Var.c() || !og9Var.w || motionEvent.getActionMasked() != 1 || p74Var.l) {
            return false;
        }
        bv9 bv9Var = p74Var.F;
        xu9 xu9Var = p74Var.D;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        axb axbVar = bv9Var.b;
        axbVar.a(xu9Var);
        float f = axbVar.d;
        float f2 = bv9Var.a.j;
        if (f2 <= 0.0f) {
            f2 = axbVar.c;
        }
        if (xu9Var.e < (f + f2) * 0.5f) {
            f = f2;
        }
        xu9 xu9Var2 = new xu9();
        xu9Var2.e(xu9Var);
        xu9Var2.h(f, x, y);
        p74Var.a(xu9Var2, true);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        p74 p74Var = (p74) this.a;
        p74Var.j = false;
        p74Var.i();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        p74 p74Var = (p74) this.a;
        xu9 xu9Var = p74Var.D;
        og9 og9Var = p74Var.C;
        if (!og9Var.d() || !og9Var.c() || !og9Var.s || p74Var.b()) {
            return false;
        }
        if (p74Var.G.c()) {
            return true;
        }
        p74Var.i();
        eo6 eo6Var = p74Var.y;
        eo6Var.b(xu9Var);
        float f3 = xu9Var.c;
        float f4 = xu9Var.d;
        float[] fArr = eo6.g;
        fArr[0] = f3;
        fArr[1] = f4;
        float f5 = eo6Var.c;
        if (f5 != 0.0f) {
            Matrix matrix = eo6.f;
            matrix.setRotate(-f5, eo6Var.d, eo6Var.e);
            matrix.mapPoints(fArr);
        }
        eo6Var.b.union(fArr[0], fArr[1]);
        p74Var.w.fling(Math.round(xu9Var.c), Math.round(xu9Var.d), p74Var.c(f * 0.9f), p74Var.c(0.9f * f2), Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        p74Var.e.a();
        p74Var.e();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        o74 o74Var = this.a;
        if (o74Var.C.b()) {
            o74Var.B.performLongClick();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        boolean zC;
        o74 o74Var = this.a;
        og9 og9Var = o74Var.C;
        if (!og9Var.c() || !og9Var.t || o74Var.b()) {
            return false;
        }
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        re3 re3Var = o74Var.G;
        o74 o74Var2 = re3Var.b;
        o74 o74Var3 = re3Var.b;
        og9 og9Var2 = o74Var2.C;
        xu9 xu9Var = o74Var2.D;
        Settings$ExitType settings$ExitType = og9Var2.c() ? og9Var2.x : Settings$ExitType.NONE;
        if ((settings$ExitType == Settings$ExitType.ALL || settings$ExitType == Settings$ExitType.ZOOM) && !re3Var.f) {
            xu9 xu9Var2 = o74Var3.D;
            axb axbVar = o74Var3.F.b;
            axbVar.a(xu9Var2);
            if (xu9.a(xu9Var2.e, axbVar.b) > 0) {
                re3Var.f4038h = true;
            }
        } else {
            re3Var.f4038h = true;
        }
        if (!re3Var.f4038h && !re3Var.c() && re3Var.a() && scaleFactor < 1.0f) {
            float f = re3Var.m * scaleFactor;
            re3Var.m = f;
            if (f < 0.75f) {
                re3Var.j = true;
                re3Var.p = xu9Var.e;
                o74Var3.C.z++;
            }
        }
        if (re3Var.j) {
            float f2 = (xu9Var.e * scaleFactor) / re3Var.p;
            re3Var.d = f2;
            re3Var.d = n96.d(f2, 0.01f, 1.0f);
            Point point = re3.r;
            tb4.a(og9Var2, point);
            if (re3Var.d == 1.0f) {
                xu9Var.h(re3Var.p, point.x, point.y);
            } else {
                float fA = y02.a(scaleFactor, 1.0f, 0.75f, 1.0f);
                xu9Var.a.postScale(fA, fA, point.x, point.y);
                xu9Var.g(true, false);
            }
            re3Var.d();
            if (re3Var.d == 1.0f) {
                re3Var.b();
                zC = true;
            } else {
                zC = re3Var.c();
            }
        } else {
            zC = re3Var.c();
        }
        if (zC) {
            return true;
        }
        o74Var.n = scaleGestureDetector.getFocusX();
        float focusY = scaleGestureDetector.getFocusY();
        o74Var.o = focusY;
        xu9 xu9Var3 = o74Var.D;
        xu9Var3.a.postScale(scaleFactor, scaleFactor, o74Var.n, focusY);
        xu9Var3.g(true, false);
        o74Var.r = true;
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        p74 p74Var = (p74) this.a;
        og9 og9Var = p74Var.C;
        boolean z = og9Var.c() && og9Var.t;
        p74Var.l = z;
        if (z) {
            p74Var.G.e = true;
        }
        return z;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        o74 o74Var = this.a;
        if (o74Var.l) {
            re3 re3Var = o74Var.G;
            re3Var.e = false;
            re3Var.f4038h = false;
            if (re3Var.j) {
                re3Var.b();
            }
        }
        o74Var.l = false;
        o74Var.s = true;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0196, code lost:
    
        if (r3 != false) goto L89;
     */
    @Override // android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onScroll(android.view.MotionEvent r18, android.view.MotionEvent r19, float r20, float r21) {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n74.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        o74 o74Var = this.a;
        og9 og9Var = o74Var.C;
        if (!og9Var.c() || !og9Var.w) {
            return false;
        }
        o74Var.B.performClick();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        o74 o74Var = this.a;
        og9 og9Var = o74Var.C;
        if (og9Var.c() && og9Var.w) {
            return false;
        }
        o74Var.B.performClick();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
