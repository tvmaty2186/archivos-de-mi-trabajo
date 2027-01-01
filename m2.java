package defpackage;

import com.facebook.common.util.TriState;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class m2 extends jd0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m2(Object obj, int i2) {
        this.b = i2;
        this.c = obj;
    }

    @Override // defpackage.jd0
    public final void d() {
        switch (this.b) {
            case 0:
                cb1 cb1Var = (cb1) this.c;
                synchronized (cb1Var) {
                    gf8.n(cb1Var.e());
                }
                return;
            default:
                try {
                    w34.y();
                    vq6 vq6Var = (vq6) this.c;
                    synchronized (vq6Var) {
                        try {
                            if (vq6Var.g == this) {
                                vq6Var.g = null;
                                vq6Var.f = null;
                                vq6.b(vq6Var.c);
                                vq6Var.c = null;
                                vq6Var.i(TriState.UNSET);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    w34.y();
                    return;
                } catch (Throwable th2) {
                    w34.y();
                    throw th2;
                }
        }
    }

    @Override // defpackage.jd0
    public final void f(Throwable th) {
        int i2 = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                th.getClass();
                cb1 cb1Var = (cb1) obj;
                eg9 eg9Var = cb1Var.f422h;
                eg9Var.getClass();
                if (cb1Var.h(th, eg9Var.f)) {
                    cb1Var.f423i.h(eg9Var, th);
                    return;
                }
                return;
            default:
                try {
                    w34.y();
                    ((vq6) obj).f(this, th);
                    return;
                } finally {
                    w34.y();
                }
        }
    }

    @Override // defpackage.jd0
    public final void h(int i2, Object obj) {
        int i3 = this.b;
        Object obj2 = this.c;
        switch (i3) {
            case 0:
                cb1 cb1Var = (cb1) obj2;
                eg9 eg9Var = cb1Var.f422h;
                switch (cb1Var.j) {
                    case 0:
                        cb1Var.m(u62.n((u62) obj), i2, eg9Var);
                        return;
                    default:
                        cb1Var.m(obj, i2, eg9Var);
                        return;
                }
            default:
                Closeable closeable = (Closeable) obj;
                try {
                    w34.y();
                    ((vq6) obj2).g(this, closeable, i2);
                    return;
                } finally {
                    w34.y();
                }
        }
    }

    @Override // defpackage.jd0
    public final void j(float f) {
        int i2 = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                ((cb1) obj).i(f);
                return;
            default:
                try {
                    w34.y();
                    ((vq6) obj).h(this, f);
                    return;
                } finally {
                    w34.y();
                }
        }
    }
}
