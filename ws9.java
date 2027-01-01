package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import androidx.transition.TransitionSet;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ws9 {
    public static final b43 p = new b43(1);
    public static final b43 q = new b43(2);
    public static final b43 r = new b43(3);
    public static final b43 s = new b43(4);
    public static final b43 t = new b43(5);
    public static final b43 u = new b43(0);
    public float a;
    public float b;
    public boolean c;
    public final dh2 d;
    public final hya e;
    public boolean f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4519i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public xs9 m;
    public float n;
    public boolean o;

    public ws9(dh2 dh2Var) {
        ch2 ch2Var = dh2.q;
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.f4518h = -3.4028235E38f;
        this.f4519i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = dh2Var;
        this.e = ch2Var;
        if (ch2Var == r || ch2Var == s || ch2Var == t) {
            this.j = 0.1f;
        } else if (ch2Var == u || ch2Var == p || ch2Var == q) {
            this.j = 0.00390625f;
        } else {
            this.j = 1.0f;
        }
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.o = false;
    }

    public final void a(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        if (this.m == null) {
            this.m = new xs9(f);
        }
        xs9 xs9Var = this.m;
        double d = f;
        xs9Var.f4584i = d;
        double d2 = (float) d;
        if (d2 > this.g) {
            zg0.v("Final position of the spring cannot be greater than the max value.");
            return;
        }
        if (d2 < this.f4518h) {
            zg0.v("Final position of the spring cannot be less than the min value.");
            return;
        }
        double dAbs = Math.abs(this.j * 0.75f);
        xs9Var.d = dAbs;
        xs9Var.e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z = this.f;
        if (z || z) {
            return;
        }
        this.f = true;
        if (!this.c) {
            this.b = this.e.J(this.d);
        }
        float f2 = this.b;
        if (f2 > this.g || f2 < this.f4518h) {
            zg0.p("Starting value need to be in between min value and max value");
            return;
        }
        ThreadLocal threadLocal = yn.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new yn());
        }
        yn ynVar = (yn) threadLocal.get();
        ArrayList arrayList = ynVar.b;
        if (arrayList.size() == 0) {
            if (ynVar.d == null) {
                ynVar.d = new mna(ynVar.c);
            }
            mna mnaVar = ynVar.d;
            ((Choreographer) mnaVar.b).postFrameCallback((xn) mnaVar.d);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public final void b(float f) {
        ArrayList arrayList;
        this.e.p0(this.d, f);
        int i2 = 0;
        while (true) {
            arrayList = this.l;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) != null) {
                ija ijaVar = (ija) arrayList.get(i2);
                float f2 = this.b;
                TransitionSet transitionSet = ijaVar.g;
                long jMax = Math.max(-1L, Math.min(transitionSet.y + 1, Math.round(f2)));
                transitionSet.E(jMax, ijaVar.a);
                ijaVar.a = jMax;
            }
            i2++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void c() {
        if (this.m.b <= 0.0d) {
            zg0.v("Spring animations can only come to an end when there is damping");
        } else {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new AndroidRuntimeException("Animations may only be started on the main thread");
            }
            if (this.f) {
                this.o = true;
            }
        }
    }

    public ws9(uq3 uq3Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.f4518h = -3.4028235E38f;
        this.f4519i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = null;
        this.e = new c43(uq3Var);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.o = false;
    }
}
