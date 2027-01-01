package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import android.view.View;
import com.alexvasilkov.gestures.Settings$ExitType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class re3 {
    public static final RectF q = new RectF();
    public static final Point r = new Point();
    public final float a;
    public final o74 b;
    public final qo c;
    public boolean e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4039i;
    public boolean j;
    public float k;
    public float l;
    public float n;
    public float o;
    public float p;
    public float d = 1.0f;
    public float m = 1.0f;

    /* JADX WARN: Multi-variable type inference failed */
    public re3(View view, o74 o74Var) {
        this.b = o74Var;
        this.c = (qo) view;
        this.a = sa2.V(view.getContext(), 30.0f);
    }

    public final boolean a() {
        qo qoVar;
        og9 og9Var = this.b.C;
        return ((og9Var.c() ? og9Var.x : Settings$ExitType.NONE) == Settings$ExitType.NONE || (qoVar = this.c) == null || qoVar.getPositionAnimator().f54h) ? false : true;
    }

    public final void b() {
        if (c()) {
            o74 o74Var = this.b;
            o74Var.C.z--;
            adb positionAnimator = this.c.getPositionAnimator();
            if (!positionAnimator.f55i && a()) {
                float f = positionAnimator.g;
                if (f < 0.75f) {
                    j2b.h("You should call enter(...) before calling exit(...)");
                    return;
                }
                xu9 xu9Var = o74Var.D;
                float f2 = xu9Var.d;
                float f3 = xu9Var.e;
                if (this.f4039i) {
                    xu9.b(f2, this.o);
                }
                if (this.j) {
                    xu9.b(f3, this.p);
                }
                if (f < 1.0f) {
                    adb.a();
                    throw null;
                }
            }
        }
        this.f4039i = false;
        this.j = false;
        this.g = false;
        this.d = 1.0f;
        this.n = 0.0f;
        this.k = 0.0f;
        this.l = 0.0f;
        this.m = 1.0f;
    }

    public final boolean c() {
        return this.f4039i || this.j;
    }

    public final void d() {
        if (a()) {
            qo qoVar = this.c;
            adb positionAnimator = qoVar.getPositionAnimator();
            xu9 xu9Var = this.b.D;
            float f = this.d;
            positionAnimator.getClass();
            if (f <= 0.0f) {
                zg0.p("'To' position cannot be <= 0");
            } else if (f <= 1.0f) {
                positionAnimator.f.e(xu9Var);
            } else {
                zg0.p("'To' position cannot be > 1");
            }
            qoVar.getPositionAnimator().getClass();
            adb.a();
            throw null;
        }
    }
}
