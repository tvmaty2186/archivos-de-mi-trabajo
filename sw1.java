package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.widget.OverScroller;
import com.alexvasilkov.gestures.commons.CropAreaView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sw1 implements Runnable {
    public final View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sw1(CropAreaView cropAreaView) {
        this((View) cropAreaView);
        this.b = 0;
        this.c = cropAreaView;
    }

    public final void a() {
        View view = this.a;
        view.removeCallbacks(this);
        view.postOnAnimationDelayed(this, 10L);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i2 = this.b;
        Object obj = this.c;
        boolean z2 = true;
        switch (i2) {
            case 0:
                CropAreaView cropAreaView = (CropAreaView) obj;
                RectF rectF = cropAreaView.a;
                rq3 rq3Var = cropAreaView.j;
                if (!rq3Var.b) {
                    rq3Var.a();
                    float f = rq3Var.e;
                    n96.c(rectF, cropAreaView.d, cropAreaView.e, f);
                    float fA = n96.a(cropAreaView.f, cropAreaView.g, f);
                    rectF.set(rectF);
                    cropAreaView.b = fA;
                    RectF rectF2 = cropAreaView.c;
                    rectF2.set(rectF);
                    float f2 = -(cropAreaView.m * 0.5f);
                    rectF2.inset(f2, f2);
                    cropAreaView.invalidate();
                } else {
                    z2 = false;
                }
                break;
            case 1:
                o74 o74Var = (o74) obj;
                rq3 rq3Var2 = o74Var.x;
                xu9 xu9Var = o74Var.D;
                OverScroller overScroller = o74Var.w;
                if (overScroller.isFinished()) {
                    z = false;
                } else {
                    int currX = overScroller.getCurrX();
                    int currY = overScroller.getCurrY();
                    if (overScroller.computeScrollOffset()) {
                        int currX2 = overScroller.getCurrX() - currX;
                        int currY2 = overScroller.getCurrY() - currY;
                        float f3 = xu9Var.c;
                        float f4 = xu9Var.d;
                        float f5 = f3 + currX2;
                        float f6 = f4 + currY2;
                        if (o74Var.C.z <= 0) {
                            eo6 eo6Var = o74Var.y;
                            PointF pointF = o74.H;
                            eo6Var.a(f5, f6, 0.0f, 0.0f, pointF);
                            f5 = pointF.x;
                            f6 = pointF.y;
                        }
                        xu9Var.f(f5, f6);
                        if (xu9.b(f3, f5) && xu9.b(f4, f6)) {
                            o74Var.i();
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    if (overScroller.isFinished()) {
                        o74Var.a(xu9Var, true);
                        o74Var.e();
                    }
                }
                if (o74Var.b()) {
                    rq3Var2.a();
                    float f7 = rq3Var2.e;
                    if (Float.isNaN(o74Var.n) || Float.isNaN(o74Var.o) || Float.isNaN(o74Var.p) || Float.isNaN(o74Var.q)) {
                        xu9 xu9Var2 = o74Var.D;
                        xu9 xu9Var3 = o74Var.z;
                        xu9 xu9Var4 = o74Var.A;
                        Matrix matrix = n96.a;
                        n96.b(xu9Var2, xu9Var3, xu9Var3.c, xu9Var3.d, xu9Var4, xu9Var4.c, xu9Var4.d, f7);
                    } else {
                        n96.b(o74Var.D, o74Var.z, o74Var.n, o74Var.o, o74Var.A, o74Var.p, o74Var.q, f7);
                    }
                    if (!o74Var.b()) {
                        o74Var.u = false;
                        o74Var.n = Float.NaN;
                        o74Var.o = Float.NaN;
                        o74Var.e();
                    }
                } else {
                    z2 = z;
                }
                if (z2) {
                    o74Var.f();
                }
                break;
            default:
                adb adbVar = (adb) obj;
                rq3 rq3Var3 = adbVar.c;
                if (!rq3Var3.b) {
                    rq3Var3.a();
                    adbVar.g = rq3Var3.e;
                    if (rq3Var3.b) {
                        o74 o74Var2 = adbVar.d;
                        if (adbVar.f55i) {
                            adbVar.f55i = false;
                            og9 og9Var = o74Var2.C;
                            og9Var.z--;
                            og9Var.y--;
                            o74Var2.a(o74Var2.D, true);
                        }
                    }
                } else {
                    z2 = false;
                }
                break;
        }
        if (z2) {
            a();
        }
    }

    public sw1(View view) {
        this.a = view;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sw1(View view, int i2, Object obj) {
        this(view);
        this.b = i2;
        this.c = obj;
    }
}
