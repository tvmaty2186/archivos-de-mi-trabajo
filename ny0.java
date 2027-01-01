package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ny0 implements ry2 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ny0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.ry2
    public final void a(pz2 pz2Var, int i2, Map map) {
        switch (this.a) {
            case 0:
                int i3 = pz2Var.b;
                Objects.toString(map);
                if (pz2Var.m) {
                    ((Handler) this.b).post(new ly0(i2, 1, pz2Var, map));
                } else {
                    pz2Var.o.a(pz2Var, i2, map);
                }
                break;
            default:
                for (ry2 ry2Var : (ry2[]) this.b) {
                    ry2Var.a(pz2Var, i2, map);
                }
                break;
        }
    }

    @Override // defpackage.ry2
    public final void c(pz2 pz2Var, EndCause endCause, Exception exc) {
        int i2 = 0;
        switch (this.a) {
            case 0:
                if (endCause == EndCause.ERROR) {
                    int i3 = pz2Var.b;
                    Objects.toString(endCause);
                    Objects.toString(exc);
                }
                fd7.c().getClass();
                if (!pz2Var.m) {
                    pz2Var.o.c(pz2Var, endCause, exc);
                } else {
                    ((Handler) this.b).post(new ky0(pz2Var, i2, endCause, exc));
                }
                break;
            default:
                ry2[] ry2VarArr = (ry2[]) this.b;
                int length = ry2VarArr.length;
                while (i2 < length) {
                    ry2VarArr[i2].c(pz2Var, endCause, exc);
                    i2++;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ry2
    public final void d(pz2 pz2Var, vr0 vr0Var) {
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                int i2 = pz2Var.b;
                fd7.c().getClass();
                if (pz2Var.m) {
                    ((Handler) this.b).post(new s5(pz2Var, 9, vr0Var, objArr == true ? 1 : 0));
                } else {
                    pz2Var.o.d(pz2Var, vr0Var);
                }
                break;
            default:
                for (ry2 ry2Var : (ry2[]) this.b) {
                    ry2Var.d(pz2Var, vr0Var);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ry2
    public final void e(pz2 pz2Var, Map map) {
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                int i2 = pz2Var.b;
                Objects.toString(map);
                if (pz2Var.m) {
                    ((Handler) this.b).post(new s5(pz2Var, 8, map, objArr == true ? 1 : 0));
                } else {
                    pz2Var.o.e(pz2Var, map);
                }
                break;
            default:
                for (ry2 ry2Var : (ry2[]) this.b) {
                    ry2Var.e(pz2Var, map);
                }
                break;
        }
    }

    @Override // defpackage.ry2
    public final void f(pz2 pz2Var, int i2, long j) {
        switch (this.a) {
            case 0:
                int i3 = pz2Var.b;
                if (pz2Var.m) {
                    ((Handler) this.b).post(new jy0(pz2Var, i2, j, 1));
                } else {
                    pz2Var.o.f(pz2Var, i2, j);
                }
                break;
            default:
                for (ry2 ry2Var : (ry2[]) this.b) {
                    ry2Var.f(pz2Var, i2, j);
                }
                break;
        }
    }

    @Override // defpackage.ry2
    public final void g(pz2 pz2Var, vr0 vr0Var, ResumeFailedCause resumeFailedCause) {
        switch (this.a) {
            case 0:
                int i2 = pz2Var.b;
                fd7.c().getClass();
                if (pz2Var.m) {
                    ((Handler) this.b).post(new ky0(pz2Var, 1, vr0Var, resumeFailedCause));
                } else {
                    pz2Var.o.g(pz2Var, vr0Var, resumeFailedCause);
                }
                break;
            default:
                for (ry2 ry2Var : (ry2[]) this.b) {
                    ry2Var.g(pz2Var, vr0Var, resumeFailedCause);
                }
                break;
        }
    }

    @Override // defpackage.ry2
    public final void h(pz2 pz2Var) {
        switch (this.a) {
            case 0:
                int i2 = pz2Var.b;
                fd7.c().getClass();
                if (pz2Var.m) {
                    ((Handler) this.b).post(new c6(pz2Var, 9));
                } else {
                    pz2Var.o.h(pz2Var);
                }
                break;
            default:
                for (ry2 ry2Var : (ry2[]) this.b) {
                    ry2Var.h(pz2Var);
                }
                break;
        }
    }

    @Override // defpackage.ry2
    public final void i(int i2, int i3, pz2 pz2Var, Map map) {
        switch (this.a) {
            case 0:
                int i4 = pz2Var.b;
                Objects.toString(map);
                if (pz2Var.m) {
                    ((Handler) this.b).post(new my0(i2, i3, pz2Var, map));
                } else {
                    pz2Var.o.i(i2, i3, pz2Var, map);
                }
                break;
            default:
                for (ry2 ry2Var : (ry2[]) this.b) {
                    ry2Var.i(i2, i3, pz2Var, map);
                }
                break;
        }
    }

    @Override // defpackage.ry2
    public final void j(pz2 pz2Var, int i2, long j) {
        switch (this.a) {
            case 0:
                int i3 = pz2Var.b;
                if (pz2Var.m) {
                    ((Handler) this.b).post(new jy0(pz2Var, i2, j, 0));
                } else {
                    pz2Var.o.j(pz2Var, i2, j);
                }
                break;
            default:
                for (ry2 ry2Var : (ry2[]) this.b) {
                    ry2Var.j(pz2Var, i2, j);
                }
                break;
        }
    }

    @Override // defpackage.ry2
    public final void k(pz2 pz2Var, int i2, long j) {
        switch (this.a) {
            case 0:
                if (pz2Var.n > 0) {
                    pz2Var.p.set(SystemClock.uptimeMillis());
                }
                if (pz2Var.m) {
                    ((Handler) this.b).post(new jy0(pz2Var, i2, j, 2));
                } else {
                    pz2Var.o.k(pz2Var, i2, j);
                }
                break;
            default:
                for (ry2 ry2Var : (ry2[]) this.b) {
                    ry2Var.k(pz2Var, i2, j);
                }
                break;
        }
    }

    @Override // defpackage.ry2
    public final void l(pz2 pz2Var, int i2, Map map) {
        switch (this.a) {
            case 0:
                int i3 = pz2Var.b;
                Objects.toString(map);
                if (pz2Var.m) {
                    ((Handler) this.b).post(new ly0(i2, 0, pz2Var, map));
                } else {
                    pz2Var.o.l(pz2Var, i2, map);
                }
                break;
            default:
                for (ry2 ry2Var : (ry2[]) this.b) {
                    ry2Var.l(pz2Var, i2, map);
                }
                break;
        }
    }
}
