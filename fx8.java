package defpackage;

import java.io.Closeable;
import java.util.List;
import kotlin.collections.EmptyList;
import okhttp3.Protocol;
import okhttp3.d;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http.HttpHeaders;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class fx8 implements Closeable {
    public final ou8 a;
    public final Protocol b;
    public final String c;
    public final int d;
    public final d e;
    public final zh4 f;
    public final kx8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final fx8 f2806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final fx8 f2807i;
    public final fx8 j;
    public final long k;
    public final long l;
    public final Exchange m;
    public lx0 n;

    public fx8(ou8 ou8Var, Protocol protocol, String str, int i2, d dVar, zh4 zh4Var, kx8 kx8Var, fx8 fx8Var, fx8 fx8Var2, fx8 fx8Var3, long j, long j2, Exchange exchange) {
        ou8Var.getClass();
        protocol.getClass();
        str.getClass();
        this.a = ou8Var;
        this.b = protocol;
        this.c = str;
        this.d = i2;
        this.e = dVar;
        this.f = zh4Var;
        this.g = kx8Var;
        this.f2806h = fx8Var;
        this.f2807i = fx8Var2;
        this.j = fx8Var3;
        this.k = j;
        this.l = j2;
        this.m = exchange;
    }

    public static String p(fx8 fx8Var, String str) {
        String strC = fx8Var.f.c(str);
        if (strC == null) {
            return null;
        }
        return strC;
    }

    public final String U() {
        return this.c;
    }

    public final ex8 Y() {
        ex8 ex8Var = new ex8();
        ex8Var.a = this.a;
        ex8Var.b = this.b;
        ex8Var.c = this.d;
        ex8Var.d = this.c;
        ex8Var.e = this.e;
        ex8Var.f = this.f.i();
        ex8Var.g = this.g;
        ex8Var.f2722h = this.f2806h;
        ex8Var.f2723i = this.f2807i;
        ex8Var.j = this.j;
        ex8Var.k = this.k;
        ex8Var.l = this.l;
        ex8Var.m = this.m;
        return ex8Var;
    }

    public final fx8 Z() {
        return this.j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        kx8 kx8Var = this.g;
        if (kx8Var != null) {
            kx8Var.close();
        } else {
            j2b.h("response is not eligible for a body and must not be closed");
        }
    }

    public final kx8 d() {
        return this.g;
    }

    public final long d0() {
        return this.l;
    }

    public final ou8 g0() {
        return this.a;
    }

    public final lx0 h() {
        lx0 lx0Var = this.n;
        if (lx0Var != null) {
            return lx0Var;
        }
        lx0 lx0Var2 = lx0.n;
        lx0 lx0VarH = xz8.H(this.f);
        this.n = lx0VarH;
        return lx0VarH;
    }

    public final long h0() {
        return this.k;
    }

    public final List k() {
        String str;
        int i2 = this.d;
        if (i2 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i2 != 407) {
                return EmptyList.INSTANCE;
            }
            str = "Proxy-Authenticate";
        }
        return HttpHeaders.parseChallenges(this.f, str);
    }

    public final int m() {
        return this.d;
    }

    public final d n() {
        return this.e;
    }

    public final zh4 r() {
        return this.f;
    }

    public final boolean s() {
        int i2 = this.d;
        return 200 <= i2 && i2 < 300;
    }

    public final String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.d + ", message=" + this.c + ", url=" + this.a.a + '}';
    }
}
