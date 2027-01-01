package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class u45 implements hv8, d88 {
    public final gv8 a;
    public final gy3 b;
    public final gv8 c;
    public final hv8 d;

    public u45(hy3 hy3Var, gy3 gy3Var) {
        this.a = hy3Var;
        this.b = gy3Var;
        this.c = hy3Var;
        this.d = gy3Var;
    }

    @Override // defpackage.d88
    public final void a(og0 og0Var, String str) {
        og0Var.getClass();
        gv8 gv8Var = this.a;
        if (gv8Var != null) {
            gv8Var.a(og0Var.b, str);
        }
        gy3 gy3Var = this.b;
        if (gy3Var != null) {
            gy3Var.a(og0Var, str);
        }
    }

    @Override // defpackage.d88
    public final void b(og0 og0Var, String str, Throwable th, Map map) {
        og0Var.getClass();
        gv8 gv8Var = this.a;
        if (gv8Var != null) {
            gv8Var.c(og0Var.b, str, th, map);
        }
        gy3 gy3Var = this.b;
        if (gy3Var != null) {
            gy3Var.b(og0Var, str, th, map);
        }
    }

    @Override // defpackage.d88
    public final void c(og0 og0Var, String str, Map map) {
        og0Var.getClass();
        gv8 gv8Var = this.a;
        if (gv8Var != null) {
            gv8Var.i(og0Var.b, str, map);
        }
        gy3 gy3Var = this.b;
        if (gy3Var != null) {
            gy3Var.c(og0Var, str, map);
        }
    }

    @Override // defpackage.d88
    public final void d(og0 og0Var, String str, boolean z) {
        og0Var.getClass();
        gv8 gv8Var = this.a;
        if (gv8Var != null) {
            gv8Var.j(og0Var.b, str, z);
        }
        gy3 gy3Var = this.b;
        if (gy3Var != null) {
            gy3Var.d(og0Var, str, z);
        }
    }

    @Override // defpackage.hv8
    public final void e(og0 og0Var) {
        og0Var.getClass();
        gv8 gv8Var = this.c;
        if (gv8Var != null) {
            gv8Var.k(og0Var.b);
        }
        hv8 hv8Var = this.d;
        if (hv8Var != null) {
            hv8Var.e(og0Var);
        }
    }

    @Override // defpackage.d88
    public final void f(og0 og0Var) {
        og0Var.getClass();
        gv8 gv8Var = this.a;
        if (gv8Var != null) {
            gv8Var.f(og0Var.b);
        }
        gy3 gy3Var = this.b;
        if (gy3Var != null) {
            gy3Var.f(og0Var);
        }
    }

    @Override // defpackage.d88
    public final void g(og0 og0Var, String str) {
        og0Var.getClass();
        gv8 gv8Var = this.a;
        if (gv8Var != null) {
            gv8Var.e(og0Var.b, str);
        }
        gy3 gy3Var = this.b;
        if (gy3Var != null) {
            gy3Var.g(og0Var, str);
        }
    }

    @Override // defpackage.hv8
    public final void h(og0 og0Var, Throwable th) {
        og0Var.getClass();
        gv8 gv8Var = this.c;
        if (gv8Var != null) {
            gv8Var.g(og0Var.a, og0Var.b, th, og0Var.g());
        }
        hv8 hv8Var = this.d;
        if (hv8Var != null) {
            hv8Var.h(og0Var, th);
        }
    }

    @Override // defpackage.d88
    public final boolean i(og0 og0Var, String str) {
        og0Var.getClass();
        gv8 gv8Var = this.a;
        Boolean boolValueOf = gv8Var != null ? Boolean.valueOf(gv8Var.h(og0Var.b)) : null;
        if (!Intrinsics.b(boolValueOf, Boolean.TRUE)) {
            gy3 gy3Var = this.b;
            boolValueOf = gy3Var != null ? Boolean.valueOf(gy3Var.i(og0Var, str)) : null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // defpackage.hv8
    public final void j(eg9 eg9Var) {
        gv8 gv8Var = this.c;
        if (gv8Var != null) {
            gv8Var.b(eg9Var.a, eg9Var.d, eg9Var.b, eg9Var.g());
        }
        hv8 hv8Var = this.d;
        if (hv8Var != null) {
            hv8Var.j(eg9Var);
        }
    }

    @Override // defpackage.hv8
    public final void k(og0 og0Var) {
        og0Var.getClass();
        gv8 gv8Var = this.c;
        if (gv8Var != null) {
            gv8Var.d(og0Var.a, og0Var.b, og0Var.g());
        }
        hv8 hv8Var = this.d;
        if (hv8Var != null) {
            hv8Var.k(og0Var);
        }
    }
}
