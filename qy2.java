package defpackage;

import android.util.SparseArray;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qy2 implements ry2 {
    public final j72 a;

    public qy2() {
        j72 j72Var = new j72(26);
        this.a = j72Var;
        j72Var.c = this;
    }

    public abstract void b(pz2 pz2Var);

    @Override // defpackage.ry2
    public final void c(pz2 pz2Var, EndCause endCause, Exception exc) {
        hv5 hv5Var;
        j72 j72Var = this.a;
        dq5 dq5Var = (dq5) j72Var.b;
        vr0 vr0VarJ = pz2Var.j();
        dq5Var.getClass();
        int i2 = pz2Var.b;
        synchronized (dq5Var) {
            try {
                if (((hv5) dq5Var.a) == null || ((hv5) dq5Var.a).a != i2) {
                    hv5 hv5Var2 = (hv5) ((SparseArray) dq5Var.b).get(i2);
                    ((SparseArray) dq5Var.b).remove(i2);
                    hv5Var = hv5Var2;
                } else {
                    hv5Var = (hv5) dq5Var.a;
                    dq5Var.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (hv5Var == null) {
            ((j72) dq5Var.c).getClass();
            AtomicLong atomicLong = new AtomicLong();
            if (vr0VarJ != null) {
                vr0VarJ.g.size();
                vr0VarJ.d();
                atomicLong.set(vr0VarJ.e());
                atomicLong.get();
            }
        }
        qy2 qy2Var = (qy2) j72Var.c;
        if (qy2Var != null) {
            switch (py2.a[endCause.ordinal()]) {
                case 1:
                    qy2Var.m(pz2Var);
                    return;
                case 2:
                    qy2Var.b(pz2Var);
                    return;
                case 3:
                case 4:
                    qy2Var.o(pz2Var, exc);
                    return;
                case 5:
                case 6:
                    qy2Var.s(pz2Var);
                    return;
                default:
                    endCause.toString();
                    return;
            }
        }
    }

    @Override // defpackage.ry2
    public final void d(pz2 pz2Var, vr0 vr0Var) {
        hv5 hv5VarA = ((dq5) this.a.b).a(pz2Var);
        if (hv5VarA == null) {
            return;
        }
        hv5VarA.a(vr0Var);
        Boolean bool = Boolean.TRUE;
        hv5VarA.b = bool;
        hv5VarA.c = bool;
        hv5VarA.d = bool;
    }

    @Override // defpackage.ry2
    public final void g(pz2 pz2Var, vr0 vr0Var, ResumeFailedCause resumeFailedCause) {
        qy2 qy2Var;
        j72 j72Var = this.a;
        hv5 hv5VarA = ((dq5) j72Var.b).a(pz2Var);
        if (hv5VarA == null) {
            return;
        }
        hv5VarA.a(vr0Var);
        if (hv5VarA.b.booleanValue() && (qy2Var = (qy2) j72Var.c) != null) {
            qy2Var.q(pz2Var, resumeFailedCause);
        }
        Boolean bool = Boolean.TRUE;
        hv5VarA.b = bool;
        hv5VarA.c = Boolean.FALSE;
        hv5VarA.d = bool;
    }

    @Override // defpackage.ry2
    public final void h(pz2 pz2Var) {
        j72 j72Var = this.a;
        dq5 dq5Var = (dq5) j72Var.b;
        j72 j72Var2 = (j72) dq5Var.c;
        int i2 = pz2Var.b;
        j72Var2.getClass();
        hv5 hv5Var = new hv5(i2);
        synchronized (dq5Var) {
            try {
                if (((hv5) dq5Var.a) == null) {
                    dq5Var.a = hv5Var;
                } else {
                    ((SparseArray) dq5Var.b).put(pz2Var.b, hv5Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        qy2 qy2Var = (qy2) j72Var.c;
        if (qy2Var != null) {
            qy2Var.r(pz2Var);
        }
    }

    @Override // defpackage.ry2
    public final void i(int i2, int i3, pz2 pz2Var, Map map) {
        j72 j72Var = this.a;
        dq5 dq5Var = (dq5) j72Var.b;
        pz2Var.j();
        hv5 hv5VarA = dq5Var.a(pz2Var);
        if (hv5VarA == null) {
            return;
        }
        if (hv5VarA.c.booleanValue() && hv5VarA.d.booleanValue()) {
            hv5VarA.d = Boolean.FALSE;
        }
        qy2 qy2Var = (qy2) j72Var.c;
        if (qy2Var != null) {
            hv5VarA.f.get();
            qy2Var.n(pz2Var);
        }
    }

    @Override // defpackage.ry2
    public final void k(pz2 pz2Var, int i2, long j) {
        j72 j72Var = this.a;
        dq5 dq5Var = (dq5) j72Var.b;
        pz2Var.j();
        hv5 hv5VarA = dq5Var.a(pz2Var);
        if (hv5VarA == null) {
            return;
        }
        AtomicLong atomicLong = hv5VarA.f;
        atomicLong.addAndGet(j);
        qy2 qy2Var = (qy2) j72Var.c;
        if (qy2Var != null) {
            qy2Var.p(pz2Var, atomicLong.get(), hv5VarA.e);
        }
    }

    public abstract void m(pz2 pz2Var);

    public abstract void n(pz2 pz2Var);

    public abstract void o(pz2 pz2Var, Exception exc);

    public abstract void p(pz2 pz2Var, long j, long j2);

    public abstract void q(pz2 pz2Var, ResumeFailedCause resumeFailedCause);

    public abstract void r(pz2 pz2Var);

    public abstract void s(pz2 pz2Var);

    @Override // defpackage.ry2
    public final void e(pz2 pz2Var, Map map) {
    }

    @Override // defpackage.ry2
    public final void a(pz2 pz2Var, int i2, Map map) {
    }

    @Override // defpackage.ry2
    public final void f(pz2 pz2Var, int i2, long j) {
    }

    @Override // defpackage.ry2
    public final void j(pz2 pz2Var, int i2, long j) {
    }

    @Override // defpackage.ry2
    public final void l(pz2 pz2Var, int i2, Map map) {
    }
}
