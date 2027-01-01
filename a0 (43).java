package com.mbridge.msdk.thrid.okhttp;

import defpackage.cp;
import defpackage.do3;
import defpackage.j2b;
import defpackage.zg0;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a0 implements Closeable {
    final y a;
    final w b;
    final int c;
    final String d;
    final q e;
    final r f;
    final b0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final a0 f1487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final a0 f1488i;
    final a0 j;
    final long k;
    final long l;
    private volatile c m;

    public a0(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f.a();
        this.g = aVar.g;
        this.f1487h = aVar.f1489h;
        this.f1488i = aVar.f1490i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
    }

    public String a(String str, String str2) {
        String strB = this.f.b(str);
        return strB != null ? strB : str2;
    }

    public String b(String str) {
        return a(str, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b0 b0Var = this.g;
        if (b0Var != null) {
            b0Var.close();
        } else {
            j2b.h("response is not eligible for a body and must not be closed");
        }
    }

    public b0 d() {
        return this.g;
    }

    public c h() {
        c cVar = this.m;
        if (cVar != null) {
            return cVar;
        }
        c cVarA = c.a(this.f);
        this.m = cVarA;
        return cVarA;
    }

    public int k() {
        return this.c;
    }

    public q l() {
        return this.e;
    }

    public r m() {
        return this.f;
    }

    public boolean n() {
        int i2 = this.c;
        return i2 >= 200 && i2 < 300;
    }

    public String o() {
        return this.d;
    }

    public a p() {
        return new a(this);
    }

    public a0 q() {
        return this.j;
    }

    public long r() {
        return this.l;
    }

    public y s() {
        return this.a;
    }

    public long t() {
        return this.k;
    }

    public String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.c + ", message=" + this.d + ", url=" + this.a.g() + '}';
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class a {
        y a;
        w b;
        int c;
        String d;
        q e;
        r.a f;
        b0 g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        a0 f1489h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        a0 f1490i;
        a0 j;
        long k;
        long l;

        public a(a0 a0Var) {
            this.c = -1;
            this.a = a0Var.a;
            this.b = a0Var.b;
            this.c = a0Var.c;
            this.d = a0Var.d;
            this.e = a0Var.e;
            this.f = a0Var.f.a();
            this.g = a0Var.g;
            this.f1489h = a0Var.f1487h;
            this.f1490i = a0Var.f1488i;
            this.j = a0Var.j;
            this.k = a0Var.k;
            this.l = a0Var.l;
        }

        private void a(String str, a0 a0Var) {
            if (a0Var.g != null) {
                zg0.p(do3.i(str, ".body != null"));
                return;
            }
            if (a0Var.f1487h != null) {
                zg0.p(do3.i(str, ".networkResponse != null"));
            } else if (a0Var.f1488i != null) {
                zg0.p(do3.i(str, ".cacheResponse != null"));
            } else {
                if (a0Var.j == null) {
                    return;
                }
                zg0.p(do3.i(str, ".priorResponse != null"));
            }
        }

        private void b(a0 a0Var) {
            if (a0Var.g == null) {
                return;
            }
            zg0.p("priorResponse.body != null");
        }

        public a c(a0 a0Var) {
            if (a0Var != null) {
                a("networkResponse", a0Var);
            }
            this.f1489h = a0Var;
            return this;
        }

        public a d(a0 a0Var) {
            if (a0Var != null) {
                b(a0Var);
            }
            this.j = a0Var;
            return this;
        }

        public a b(String str, String str2) {
            this.f.c(str, str2);
            return this;
        }

        public a b(long j) {
            this.k = j;
            return this;
        }

        public a a(w wVar) {
            this.b = wVar;
            return this;
        }

        public a a(int i2) {
            this.c = i2;
            return this;
        }

        public a() {
            this.c = -1;
            this.f = new r.a();
        }

        public a a(String str) {
            this.d = str;
            return this;
        }

        public a a(q qVar) {
            this.e = qVar;
            return this;
        }

        public a a(String str, String str2) {
            this.f.a(str, str2);
            return this;
        }

        public a a(r rVar) {
            this.f = rVar.a();
            return this;
        }

        public a a(b0 b0Var) {
            this.g = b0Var;
            return this;
        }

        public a a(a0 a0Var) {
            if (a0Var != null) {
                a("cacheResponse", a0Var);
            }
            this.f1490i = a0Var;
            return this;
        }

        public a a(y yVar) {
            this.a = yVar;
            return this;
        }

        public a a(long j) {
            this.l = j;
            return this;
        }

        public a0 a() {
            if (this.a != null) {
                if (this.b != null) {
                    if (this.c >= 0) {
                        if (this.d != null) {
                            return new a0(this);
                        }
                        j2b.h("message == null");
                        return null;
                    }
                    cp.h(this.c, "code < 0: ");
                    return null;
                }
                j2b.h("protocol == null");
                return null;
            }
            j2b.h("request == null");
            return null;
        }
    }
}
