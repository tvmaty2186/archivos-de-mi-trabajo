package defpackage;

import android.view.animation.Interpolator;
import com.airbnb.lottie.AsyncUpdates;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class re0 {
    public final oe0 c;
    public j72 e;
    public final ArrayList a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    public Object f = null;
    public float g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4037h = -1.0f;

    public re0(List list) {
        oe0 pe0Var;
        if (list.isEmpty()) {
            pe0Var = new mk3(5);
        } else if (list.size() == 1) {
            qe0 qe0Var = new qe0();
            qe0Var.a = -1.0f;
            qe0Var.b = (hm5) list.get(0);
            pe0Var = qe0Var;
        } else {
            pe0Var = new pe0(list);
        }
        this.c = pe0Var;
    }

    public final void a(ne0 ne0Var) {
        this.a.add(ne0Var);
    }

    public final hm5 b() {
        AsyncUpdates asyncUpdates = um5.a;
        return this.c.a();
    }

    public float c() {
        if (this.f4037h == -1.0f) {
            this.f4037h = this.c.g();
        }
        return this.f4037h;
    }

    public final float d() {
        Interpolator interpolator;
        hm5 hm5VarB = b();
        if (hm5VarB == null || hm5VarB.c() || (interpolator = hm5VarB.d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(e());
    }

    public final float e() {
        if (this.b) {
            return 0.0f;
        }
        hm5 hm5VarB = b();
        if (hm5VarB.c()) {
            return 0.0f;
        }
        return (this.d - hm5VarB.b()) / (hm5VarB.a() - hm5VarB.b());
    }

    public Object f() {
        float fE = e();
        if (this.e == null && this.c.e(fE) && !l()) {
            return this.f;
        }
        hm5 hm5VarB = b();
        Interpolator interpolator = hm5VarB.e;
        Interpolator interpolator2 = hm5VarB.f;
        Object objG = (interpolator == null || interpolator2 == null) ? g(hm5VarB, d()) : h(hm5VarB, fE, interpolator.getInterpolation(fE), interpolator2.getInterpolation(fE));
        this.f = objG;
        return objG;
    }

    public abstract Object g(hm5 hm5Var, float f);

    public Object h(hm5 hm5Var, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        AsyncUpdates asyncUpdates = um5.a;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i2 >= arrayList.size()) {
                AsyncUpdates asyncUpdates2 = um5.a;
                return;
            } else {
                ((ne0) arrayList.get(i2)).f();
                i2++;
            }
        }
    }

    public void j(float f) {
        AsyncUpdates asyncUpdates = um5.a;
        oe0 oe0Var = this.c;
        if (oe0Var.isEmpty()) {
            return;
        }
        if (this.g == -1.0f) {
            this.g = oe0Var.b();
        }
        float f2 = this.g;
        if (f < f2) {
            if (f2 == -1.0f) {
                this.g = oe0Var.b();
            }
            f = this.g;
        } else if (f > c()) {
            f = c();
        }
        if (f == this.d) {
            return;
        }
        this.d = f;
        if (oe0Var.f(f)) {
            i();
        }
    }

    public final void k(j72 j72Var) {
        j72 j72Var2 = this.e;
        if (j72Var2 != null) {
            j72Var2.getClass();
        }
        this.e = j72Var;
    }

    public boolean l() {
        return false;
    }
}
