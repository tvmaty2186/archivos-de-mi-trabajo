package defpackage;

import okhttp3.Protocol;
import okhttp3.d;
import okhttp3.internal.connection.Exchange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ex8 {
    public ou8 a;
    public Protocol b;
    public String d;
    public d e;
    public kx8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public fx8 f2722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public fx8 f2723i;
    public fx8 j;
    public long k;
    public long l;
    public Exchange m;
    public int c = -1;
    public yh4 f = new yh4();

    public static void e(fx8 fx8Var, String str) {
        if (fx8Var != null) {
            if (fx8Var.g != null) {
                gha.i(str.concat(".body != null"));
                return;
            }
            if (fx8Var.f2806h != null) {
                gha.i(str.concat(".networkResponse != null"));
            } else if (fx8Var.f2807i != null) {
                gha.i(str.concat(".cacheResponse != null"));
            } else {
                if (fx8Var.j == null) {
                    return;
                }
                gha.i(str.concat(".priorResponse != null"));
            }
        }
    }

    public final void a(String str) {
        this.f.a("Warning", str);
    }

    public final void b(kx8 kx8Var) {
        this.g = kx8Var;
    }

    public final fx8 c() {
        int i2 = this.c;
        if (i2 < 0) {
            l57.k(this.c, "code < 0: ");
            return null;
        }
        ou8 ou8Var = this.a;
        if (ou8Var == null) {
            j2b.h("request == null");
            return null;
        }
        Protocol protocol = this.b;
        if (protocol == null) {
            j2b.h("protocol == null");
            return null;
        }
        String str = this.d;
        if (str != null) {
            return new fx8(ou8Var, protocol, str, i2, this.e, this.f.e(), this.g, this.f2722h, this.f2723i, this.j, this.k, this.l, this.m);
        }
        j2b.h("message == null");
        return null;
    }

    public final void d(fx8 fx8Var) {
        e(fx8Var, "cacheResponse");
        this.f2723i = fx8Var;
    }

    public final void f(int i2) {
        this.c = i2;
    }

    public final void g(d dVar) {
        this.e = dVar;
    }

    public final void h() {
        yh4 yh4Var = this.f;
        yh4Var.getClass();
        abc.p("Proxy-Authenticate");
        abc.s("OkHttp-Preemptive", "Proxy-Authenticate");
        yh4Var.g("Proxy-Authenticate");
        yh4Var.c("Proxy-Authenticate", "OkHttp-Preemptive");
    }

    public final void i(zh4 zh4Var) {
        zh4Var.getClass();
        this.f = zh4Var.i();
    }

    public final void j(String str) {
        this.d = str;
    }

    public final void k(fx8 fx8Var) {
        e(fx8Var, "networkResponse");
        this.f2722h = fx8Var;
    }

    public final void l(fx8 fx8Var) {
        if (fx8Var.g == null) {
            this.j = fx8Var;
        } else {
            zg0.p("priorResponse.body != null");
        }
    }

    public final void m(Protocol protocol) {
        protocol.getClass();
        this.b = protocol;
    }

    public final void n(long j) {
        this.l = j;
    }

    public final void o(String str) {
        this.f.g(str);
    }

    public final void p(ou8 ou8Var) {
        ou8Var.getClass();
        this.a = ou8Var;
    }

    public final void q(long j) {
        this.k = j;
    }
}
